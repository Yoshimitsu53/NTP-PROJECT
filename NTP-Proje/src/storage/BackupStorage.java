package storage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

/** Uygulamanın üç veri dosyasını sürümlü ve SHA-256 ile doğrulanan yedekler hâlinde yönetir. */
public class BackupStorage {

    private final Path veriKlasoru;
    private final Path yedekKlasoru;
    private static final String MANIFEST = "yedek.sha256";
    private static final String ANA_VERI_MANIFEST = ".veri.sha256";
    private static final int AZAMI_YEDEK_SAYISI = 10;
    private static final DateTimeFormatter YEDEK_ADI_FORMATI =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS");
    private static final String[] DOSYALAR = {
            "abonelikler.txt", "odemeler.txt", "ayarlar.txt"
    };

    public BackupStorage(String veriKlasoru, String yedekKlasoru) {
        this.veriKlasoru = Path.of(veriKlasoru);
        this.yedekKlasoru = Path.of(yedekKlasoru);
    }

    /** İlk çalıştırmada hiç dosya bulunmaması normaldir; kısmi dosya seti normal değildir. */
    public boolean veriDosyalariKontrolEt() {
        int mevcutDosya = 0;
        for (String dosyaAdi : DOSYALAR) {
            Path dosya = veriKlasoru.resolve(dosyaAdi);
            if (Files.exists(dosya)) {
                mevcutDosya++;
                if (!Files.isRegularFile(dosya) || !Files.isReadable(dosya)) return false;
            }
        }
        return mevcutDosya == 0 || mevcutDosya == DOSYALAR.length;
    }

    /** Ana veri dosyalarının üçünün de bulunmadığını belirtir. */
    public boolean veriDosyalariTamamenYok() {
        for (String dosyaAdi : DOSYALAR) {
            if (Files.exists(veriKlasoru.resolve(dosyaAdi))) return false;
        }
        return true;
    }

    /** En az bir geçerli yedek seti bulunup bulunmadığını belirtir. */
    public boolean yedekMevcut() {
        return yedekKontrolEt();
    }

    /** Ana dosyalar yokken bunun ilk kurulum değil, daha önce veri tutulmuş bir kurulum olduğunu belirler. */
    public boolean oncekiVeriKaydiVarMi() {
        if (Files.exists(veriKlasoru.resolve(ANA_VERI_MANIFEST))) return true;
        if (!Files.isDirectory(yedekKlasoru)) return false;
        if (Files.exists(yedekKlasoru.resolve(MANIFEST))) return true;
        try (Stream<Path> yollar = Files.list(yedekKlasoru)) {
            return yollar.anyMatch(yol -> Files.isDirectory(yol)
                    && yol.getFileName().toString().startsWith("yedek-"));
        } catch (IOException | SecurityException e) {
            // Yedek klasörü okunamıyorsa bunu ilk kurulum gibi kabul etme.
            return true;
        }
    }

    /**
     * Ana veri dosyalarının son başarılı kayıt sırasında oluşturulan SHA-256 özetiyle
     * aynı olup olmadığını kontrol eder. Manifesti olmayan eski projeler geriye dönük
     * uyumluluk için kabul edilir.
     */
    public boolean anaVeriSetiDogrula() {
        Path manifest = veriKlasoru.resolve(ANA_VERI_MANIFEST);
        if (!Files.exists(manifest)) return true;
        return manifestDogrula(veriKlasoru, ANA_VERI_MANIFEST);
    }

    /** Tam veri setini yeni, ayrı bir yedek klasörüne kaydeder; eski yedekleri ezmez. */
    public void yedekOlustur() throws StorageException {
        Path geciciKlasor = null;
        try {
            if (!veriDosyalariKontrolEt() || veriDosyalariTamamenYok()) {
                throw new IOException("Yedeklenecek üç ana veri dosyasının tamamı bulunmalıdır.");
            }

            Files.createDirectories(yedekKlasoru);
            geciciKlasor = Files.createTempDirectory(yedekKlasoru, "yedek-gecici-");
            List<String> checksumSatirlari = new ArrayList<>();

            for (String dosyaAdi : DOSYALAR) {
                Path kaynak = veriKlasoru.resolve(dosyaAdi);
                if (!Files.isRegularFile(kaynak) || !Files.isReadable(kaynak)) {
                    throw new IOException(dosyaAdi + " dosyası eksik veya okunamıyor.");
                }
                Path hedef = geciciKlasor.resolve(dosyaAdi);
                Files.copy(kaynak, hedef, StandardCopyOption.REPLACE_EXISTING);
                checksumSatirlari.add(dosyaAdi + " " + sha256(hedef));
            }

            Files.write(geciciKlasor.resolve(MANIFEST), checksumSatirlari, StandardCharsets.UTF_8);
            if (!yedekKlasoruDogrula(geciciKlasor)) {
                throw new IOException("Oluşturulan yedek doğrulanamadı.");
            }

            String klasorAdi = "yedek-" + LocalDateTime.now().format(YEDEK_ADI_FORMATI)
                    + "-" + UUID.randomUUID().toString().substring(0, 8);
            Path hedefKlasor = yedekKlasoru.resolve(klasorAdi);
            Files.move(geciciKlasor, hedefKlasor);
            geciciKlasor = null;
            anaVeriManifestOlustur();
            eskiYedekleriTemizle();
        } catch (IOException | SecurityException e) {
            throw new StorageException("Yedek oluşturulamadı: " + e.getMessage());
        } finally {
            silKlasorIcerigi(geciciKlasor);
        }
    }

    /** En az bir sağlam yedek varsa true döner; bozuk/yamuk klasörleri geçersiz sayar. */
    public boolean yedekKontrolEt() {
        try {
            for (Path aday : yedekAdaylariniBul()) {
                if (yedekKlasoruDogrula(aday)) return true;
            }
            return false;
        } catch (IOException | SecurityException e) {
            return false;
        }
    }

    /** En yeni geçerli yedeği geri yükler. Eski tek-klasörlü yedek biçimi de desteklenir. */
    public void yedektenGeriYukle() throws StorageException {
        Path kullanilacakYedek = null;
        Path geciciKlasor = null;
        try {
            for (Path aday : yedekAdaylariniBul()) {
                if (yedekKlasoruDogrula(aday)) {
                    kullanilacakYedek = aday;
                    break;
                }
            }
            if (kullanilacakYedek == null) {
                throw new IOException("Kullanılabilir, doğrulanmış bir yedek bulunamadı.");
            }

            Files.createDirectories(veriKlasoru);
            geciciKlasor = Files.createTempDirectory(veriKlasoru, "geri-yukleme-");
            for (String dosyaAdi : DOSYALAR) {
                Files.copy(kullanilacakYedek.resolve(dosyaAdi), geciciKlasor.resolve(dosyaAdi));
            }
            // Önce bütün dosyalar geçici alana kopyalanır; bundan sonra ana dosyalar değiştirilir.
            for (String dosyaAdi : DOSYALAR) {
                Files.move(geciciKlasor.resolve(dosyaAdi), veriKlasoru.resolve(dosyaAdi),
                        StandardCopyOption.REPLACE_EXISTING);
            }
            anaVeriManifestOlustur();
        } catch (IOException | SecurityException e) {
            throw new StorageException("Veriler geri yüklenemedi: " + e.getMessage());
        } finally {
            silKlasorIcerigi(geciciKlasor);
        }
    }

    private List<Path> yedekAdaylariniBul() throws IOException {
        List<Path> adaylar = new ArrayList<>();
        if (!Files.isDirectory(yedekKlasoru)) return adaylar;

        // Önce yeni sürümlü yedek klasörleri: adları tarih içerdiği için ters alfabetik sıralama yeniyi verir.
        try (Stream<Path> yollar = Files.list(yedekKlasoru)) {
            yollar.filter(Files::isDirectory)
                    .filter(yol -> yol.getFileName().toString().startsWith("yedek-"))
                    .sorted(Comparator.comparing((Path yol) -> yol.getFileName().toString()).reversed())
                    .forEach(adaylar::add);
        }
        // Önceki sürümlerin yedeği doğrudan yedekler/ içine tutuluyordu.
        if (Files.isRegularFile(yedekKlasoru.resolve(MANIFEST))) {
            adaylar.add(yedekKlasoru);
        }
        return adaylar;
    }

    private boolean yedekKlasoruDogrula(Path klasor) {
        return manifestDogrula(klasor, MANIFEST);
    }

    private boolean manifestDogrula(Path klasor, String manifestAdi) {
        try {
            Path manifest = klasor.resolve(manifestAdi);
            if (!Files.isRegularFile(manifest) || !Files.isReadable(manifest)) return false;
            List<String> satirlar = Files.readAllLines(manifest, StandardCharsets.UTF_8);
            if (satirlar.size() != DOSYALAR.length) return false;

            for (String dosyaAdi : DOSYALAR) {
                Path dosya = klasor.resolve(dosyaAdi);
                if (!Files.isRegularFile(dosya) || !Files.isReadable(dosya)) return false;

                String beklenen = null;
                for (String satir : satirlar) {
                    String[] parcalar = satir.trim().split("\\s+");
                    if (parcalar.length == 2 && parcalar[0].equals(dosyaAdi)) {
                        if (beklenen != null) return false;
                        beklenen = parcalar[1];
                    }
                }
                if (beklenen == null || !beklenen.equals(sha256(dosya))) return false;
            }
            return true;
        } catch (IOException | SecurityException e) {
            return false;
        }
    }

    private void anaVeriManifestOlustur() throws IOException {
        List<String> checksumSatirlari = new ArrayList<>();
        for (String dosyaAdi : DOSYALAR) {
            Path dosya = veriKlasoru.resolve(dosyaAdi);
            if (!Files.isRegularFile(dosya) || !Files.isReadable(dosya)) {
                throw new IOException(dosyaAdi + " dosyası ana veri özeti oluşturulurken bulunamadı.");
            }
            checksumSatirlari.add(dosyaAdi + " " + sha256(dosya));
        }
        Path geciciManifest = Files.createTempFile(veriKlasoru, "veri-manifest-", ".tmp");
        try {
            Files.write(geciciManifest, checksumSatirlari, StandardCharsets.UTF_8);
            Files.move(geciciManifest, veriKlasoru.resolve(ANA_VERI_MANIFEST),
                    StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(geciciManifest);
        }
    }

    private void eskiYedekleriTemizle() throws IOException {
        List<Path> yedekler = new ArrayList<>();
        try (Stream<Path> yollar = Files.list(yedekKlasoru)) {
            yollar.filter(Files::isDirectory)
                    .filter(yol -> yol.getFileName().toString().startsWith("yedek-"))
                    .sorted(Comparator.comparing((Path yol) -> yol.getFileName().toString()).reversed())
                    .forEach(yedekler::add);
        }
        for (int i = AZAMI_YEDEK_SAYISI; i < yedekler.size(); i++) {
            silKlasorIcerigi(yedekler.get(i));
        }
    }

    private String sha256(Path dosya) throws IOException {
        try {
            byte[] hash = MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(dosya));
            StringBuilder sonuc = new StringBuilder();
            for (byte deger : hash) sonuc.append(String.format("%02x", deger));
            return sonuc.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IOException("SHA-256 algoritması kullanılamıyor.", e);
        }
    }

    private void silKlasorIcerigi(Path klasor) {
        if (klasor == null || !Files.exists(klasor)) return;
        try (Stream<Path> yollar = Files.walk(klasor)) {
            yollar.sorted(Comparator.reverseOrder()).forEach(yol -> {
                try { Files.deleteIfExists(yol); } catch (IOException ignored) { }
            });
        } catch (IOException ignored) { }
    }
}
