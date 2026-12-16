package ConsoleMenu;

import storage.SafeInputReader;
import subscription.SubscriptionService;
import subscription.DigitalSubscription;
import subscription.GymSubscription;
import subscription.InternetSubscription;
import subscription.PhoneSubscription;
import subscription.Subscription;
import storage.InputValidator;
import storage.StorageException;
import analysis.Budget;
import analysis.ExpenseAnalyzer;
import analysis.SavingsAnalyzer;
import payment.PaymentService;
import storage.SubscriptionStorage;
import storage.PaymentStorage;
import storage.SettingsStorage;
import storage.BackupStorage;

public class ConsoleMenu {

    private SubscriptionService servis;
    private SafeInputReader okuyucu = new SafeInputReader();

    private ExpenseAnalyzer expenseAnalyzer;
    private SavingsAnalyzer analiz;
    private PaymentService odemeServisi;
    private SubscriptionStorage abonelikDepolama;
    private PaymentStorage odemeDepolama;
    private SettingsStorage ayarDepolama;
    private BackupStorage yedeklemeDepolama;

    public ConsoleMenu(SubscriptionService servis) {
        this.servis = servis;

        expenseAnalyzer = new ExpenseAnalyzer(servis);
        analiz = new SavingsAnalyzer(expenseAnalyzer);

        odemeServisi = new PaymentService();
        abonelikDepolama = new SubscriptionStorage(servis);
        odemeDepolama = new PaymentStorage(odemeServisi, servis);
        ayarDepolama = new SettingsStorage();

        // FileStorage ile aynı çalışma dizinindeki veri klasörünü kullanır.
        yedeklemeDepolama = new BackupStorage("veriler", "yedekler");
    }

    public void showMenu() {

        // Veriler güvenli şekilde yüklenemezse menüyü açma.
        // Geri yükleme yapılırsa kullanıcı programı yeniden başlatmalıdır.
        if (!verileriYukle()) {
            return;
        }

        while (true) {

            System.out.println("\n===== ABONELİK YÖNETİM SİSTEMİ =====");
            System.out.println("1 - Abonelik Ekle");
            System.out.println("2 - Abonelik Sil");
            System.out.println("3 - Abonelikleri Listele");
            System.out.println("4 - Rapor Hazırla");
            System.out.println("5 - Ödeme İşlemleri");
            System.out.println("0 - Çıkış");

            int secim = okuyucu.secimOku("Seçiminiz: ", 0, 5);

            switch (secim) {

                case 0:
                    verileriKaydet();
                    System.out.println("Çıkış Yapılıyor...");
                    return;

                case 1:
                    abonelikEklemeEkrani();
                    break;

                case 2:
                    abonelikSilmeEkrani();
                    break;

                case 3:
                    servis.listSubscriptions();
                    break;

                case 4:
                    raporHazirla();
                    break;

                case 5:
                    new OdemeMenu(odemeServisi, servis, okuyucu, this::verileriKaydet).menuGoster();
                    break;

                default:
                    System.out.println("Geçersiz seçim!");
                    break;
            }
        }
    }

    /**
     * Kayıtlı verileri yükler.
     * Yükleme hatasında kullanılabilir yedek varsa kullanıcıya geri yükleme sunar.
     * Geri yükleme sonrasında bellekte kısmen yüklenmiş veri kalabileceği için
     * uygulama durdurulur; temiz yükleme için yeniden başlatılmalıdır.
     */
    private boolean verileriYukle() {
        try {
            if (!yedeklemeDepolama.veriDosyalariKontrolEt()) {
                throw new StorageException("Ana veri dosyalarından biri eksik veya okunamıyor.");
            }
            // Üç ana dosyanın tamamı kayıpsa ve yedek varsa bunu ilk kurulum sanma.
            if (yedeklemeDepolama.veriDosyalariTamamenYok()
                    && yedeklemeDepolama.oncekiVeriKaydiVarMi()) {
                throw new StorageException("Ana veri dosyalarının tamamı bulunamadı.");
            }
            if (!yedeklemeDepolama.veriDosyalariTamamenYok()
                    && !yedeklemeDepolama.anaVeriSetiDogrula()) {
                throw new StorageException("Ana veri dosyalarının bütünlük kontrolü başarısız. Dosyalar değiştirilmiş veya bozulmuş olabilir.");
            }
            abonelikDepolama.yukle();
            odemeDepolama.yukle();
            ayarDepolama.yukle();

            System.out.println("Kayıtlı veriler yüklendi.");
            return true;

        } catch (StorageException e) {
            System.out.println("Veriler yüklenirken hata: " + e.getMessage());

            if (!yedeklemeDepolama.yedekKontrolEt()) {
                System.out.println("Kullanılabilir bir yedek bulunamadı. Program güvenlik için kapatılıyor.");
                return false;
            }

            System.out.println("Kullanılabilir bir yedek bulundu.");
            int secim = okuyucu.secimOku(
                    "Yedekten geri yüklemek istiyor musunuz? (1: Evet, 0: Hayır): ",
                    0,
                    1
            );

            if (secim == 1) {
                try {
                    yedeklemeDepolama.yedektenGeriYukle();
                    System.out.println("Yedek başarıyla geri yüklendi.");
                    System.out.println("Değişikliklerin doğru yüklenmesi için programı yeniden başlatın.");
                } catch (StorageException geriYuklemeHatasi) {
                    System.out.println("Geri yükleme hatası: " + geriYuklemeHatasi.getMessage());
                }
            } else {
                System.out.println("Geri yükleme iptal edildi. Program güvenlik için kapatılıyor.");
            }

            return false;
        }
    }

    private void abonelikEklemeEkrani() {

        System.out.println("\n--- ABONELİK EKLE ---");

        System.out.println("1 - Dijital Abonelik (Netflix, Spotify)");
        System.out.println("2 - Spor Salonu Üyeliği");
        System.out.println("3 - İnternet Üyeliği");
        System.out.println("4 - Telefon Faturası");

        int tur = okuyucu.secimOku("Abonelik Türü: ", 1, 4);
        String ad = okuyucu.isimOku("Abonelik Adı: ");
        double ucret = okuyucu.fiyatOku("Ödeme dönemindeki ücret (TL): ");
        System.out.println("Ödeme Periyodu:");
        System.out.println("1 - Aylık");
        System.out.println("2 - Yıllık");
        int periyotSecimi = okuyucu.secimOku("Seçiminiz: ", 1, 2);
        int periodMonths = periyotSecimi == 1 ? 1 : 12;
        String date = okuyucu.tarihOku("Abonelik Tarihi (gg.aa.yyyy): ");

        Subscription yeniAbonelik;

        switch (tur) {
            case 1:
                yeniAbonelik = new DigitalSubscription(ad, ucret, date, periodMonths);
                break;
            case 2:
                yeniAbonelik = new GymSubscription(ad, ucret, date, periodMonths);
                break;
            case 3:
                yeniAbonelik = new InternetSubscription(ad, ucret, date, periodMonths);
                break;
            case 4:
                yeniAbonelik = new PhoneSubscription(ad, ucret, date, periodMonths);
                break;
            default:
                System.out.println("Geçersiz abonelik türü!");
                return;
        }

        servis.addSubscription(yeniAbonelik);

        if (verileriKaydet()) {
            System.out.println("Başarılı: " + ad + " sisteme eklendi ve kaydedildi!");
            System.out.println("Abonelik ID: " + yeniAbonelik.getId());
        } else {
            System.out.println(ad + " sisteme eklendi ancak dosyaya kaydedilemedi.");
            System.out.println("Program kapatılırsa bu abonelik kaybolabilir.");
        }
    }

    private void abonelikSilmeEkrani() {

        System.out.println("\n--- ABONELİK SİL ---");

        servis.listSubscriptions();
        int id = okuyucu.secimOku(
                "Silmek istediğiniz aboneliğin ID numarası: ",
                1,
                Integer.MAX_VALUE
        );

        boolean silindi = servis.removeSubscription(id);
        if (silindi) {
            int silinenOdeme = odemeServisi.removePaymentsForSubscription(id);
            if (silinenOdeme > 0) {
                System.out.println("Silinen aboneliğe ait " + silinenOdeme + " ödeme geçmişi kaydı da kaldırıldı.");
            }
            verileriKaydet();
        }
    }

    private void tasarrufAnalizEkrani() {
        System.out.println("\n--- TASARRUF ANALİZİ ---");

        double butceTutari = okuyucu.fiyatOku("Aylık bütçenizi girin (TL): ");
        Budget butce = new Budget(butceTutari);

        ayarDepolama.setButce(butce);
        verileriKaydet();

        double gerekliTasarruf = analiz.calculateRequiredSavings(butce);
        System.out.printf("Gerekli tasarruf miktarı: %.2f TL%n", gerekliTasarruf);
    }

    /**
     * Önce üç veri dosyasını kaydeder, ardından yeni ve doğrulanabilir bir yedek sürümü oluşturur.
     * Kayıt yarıda kalırsa önceki yedek sürümleri korunur.
     */
    private boolean verileriKaydet() {
        try {
            if (!yedeklemeDepolama.veriDosyalariKontrolEt()) {
                throw new StorageException("Ana veri dosyaları eksik veya okunamıyor; kayıt durduruldu.");
            }
            if (!yedeklemeDepolama.veriDosyalariTamamenYok()
                    && !yedeklemeDepolama.anaVeriSetiDogrula()) {
                throw new StorageException("Ana veri dosyaları değiştirilmiş; kurtarma yapılmadan kayıt durduruldu.");
            }

            abonelikDepolama.kaydet();
            odemeDepolama.kaydet();
            ayarDepolama.kaydet();

            // Yedek, yalnızca üç dosyanın da yeni hâli başarıyla yazıldıktan sonra alınır.
            yedeklemeDepolama.yedekOlustur();

            System.out.println("Veriler başarıyla kaydedildi ve yeni yedek oluşturuldu.");
            return true;

        } catch (StorageException e) {
            System.out.println("Kayıt veya yedekleme sırasında hata: " + e.getMessage());
            System.out.println("Önceki doğrulanmış yedekler korunur; son değişiklikler kaydedilmemiş olabilir.");
            return false;
        }
    }

    private void raporHazirla() {
        System.out.println("\n========== ABONELİK VE HARCAMA RAPORU ==========");

        java.util.List<Subscription> abonelikler = servis.getSubscriptions();
        int toplamAbonelik = abonelikler.size();
        int aylikAbonelikSayisi = 0;
        int yillikAbonelikSayisi = 0;
        double aylikPeriyotUcreti = 0;
        double yillikPeriyotUcreti = 0;

        Subscription enPahali = null;
        Subscription enUcuz = null;

        for (Subscription abonelik : abonelikler) {
            if (abonelik.getPeriodMonths() == 12) {
                yillikAbonelikSayisi++;
                yillikPeriyotUcreti += abonelik.getPrice();
            } else {
                aylikAbonelikSayisi++;
                aylikPeriyotUcreti += abonelik.getPrice();
            }

            if (enPahali == null || abonelik.getMonthlyEquivalentPrice() > enPahali.getMonthlyEquivalentPrice()) {
                enPahali = abonelik;
            }
            if (enUcuz == null || abonelik.getMonthlyEquivalentPrice() < enUcuz.getMonthlyEquivalentPrice()) {
                enUcuz = abonelik;
            }
        }

        double aylikHarcama = expenseAnalyzer.calculateMonthlyExpense();
        double yillikHarcama = expenseAnalyzer.calculateYearlyExpense();

        System.out.println("\n--- GENEL ÖZET ---");
        System.out.println("Toplam abonelik sayısı: " + toplamAbonelik);
        System.out.printf("Aylık eşdeğer toplam harcama: %.2f TL%n", aylikHarcama);
        System.out.printf("Yıllık tahmini toplam harcama: %.2f TL%n", yillikHarcama);
        if (toplamAbonelik > 0) {
            System.out.printf("Abonelik başına ortalama aylık maliyet: %.2f TL%n", aylikHarcama / toplamAbonelik);
            System.out.printf("En yüksek aylık maliyet: %s (%.2f TL/ay)%n",
                    enPahali.getName(), enPahali.getMonthlyEquivalentPrice());
            System.out.printf("En düşük aylık maliyet: %s (%.2f TL/ay)%n",
                    enUcuz.getName(), enUcuz.getMonthlyEquivalentPrice());
        } else {
            System.out.println("Henüz raporlanabilecek abonelik bulunmuyor.");
        }

        System.out.println("\n--- ÖDEME PERİYODU DAĞILIMI ---");
        System.out.println("Aylık ödeme yapan abonelik sayısı: " + aylikAbonelikSayisi);
        System.out.printf("Aylık aboneliklerin dönem toplamı: %.2f TL%n", aylikPeriyotUcreti);
        System.out.println("Yıllık ödeme yapan abonelik sayısı: " + yillikAbonelikSayisi);
        System.out.printf("Yıllık aboneliklerin dönem toplamı: %.2f TL%n", yillikPeriyotUcreti);

        System.out.println("\n--- ABONELİK TÜRÜNE GÖRE HARCAMA ---");
        raporKategoriYazdir("Dijital", abonelikler, 1, aylikHarcama);
        raporKategoriYazdir("Spor salonu", abonelikler, 2, aylikHarcama);
        raporKategoriYazdir("İnternet", abonelikler, 3, aylikHarcama);
        raporKategoriYazdir("Telefon", abonelikler, 4, aylikHarcama);

        System.out.println("\n--- ÖDEME GEÇMİŞİ ÖZETİ ---");
        java.util.List<payment.Payment> odemeler = odemeServisi.getPayments();
        System.out.println("Kayıtlı ödeme sayısı: " + odemeler.size());
        System.out.printf("Kayıtlı ödemelerin toplamı: %.2f TL%n", odemeServisi.getTotalPaid());
        if (odemeler.isEmpty()) {
            System.out.println("Henüz ödeme geçmişi kaydı bulunmuyor.");
        } else {
            System.out.println("Ödeme kayıtlarının detayları:");
            for (payment.Payment odeme : odemeler) {
                System.out.printf("- %-20s | %10.2f TL | Tarih: %s%n",
                        odeme.getSub().getName(), odeme.getAmount(), odeme.getPaymentDate());
            }
        }

        System.out.println("\n--- BÜTÇE DURUMU ---");
        Budget butce = ayarDepolama.getButce();
        if (butce != null) {
            double aylikButce = butce.getMonthlyLimit();
            double kalanButce = expenseAnalyzer.calculateRemainingBudget(butce);
            System.out.printf("Aylık bütçe: %.2f TL%n", aylikButce);
            System.out.printf("Aylık eşdeğer harcama: %.2f TL%n", aylikHarcama);

            if (expenseAnalyzer.isOverBudget(butce)) {
                System.out.printf("Bütçe aşımı: %.2f TL%n", -kalanButce);
            } else {
                System.out.printf("Kalan bütçe: %.2f TL%n", kalanButce);
            }

            if (aylikButce > 0) {
                System.out.printf("Bütçe kullanım oranı: %.2f%%%n", (aylikHarcama / aylikButce) * 100);
            } else if (aylikHarcama == 0) {
                System.out.println("Bütçe kullanım oranı: %0.00");
            } else {
                System.out.println("Bütçe kullanım oranı hesaplanamadı (bütçe 0 TL).");
            }
        } else {
            System.out.println("Henüz aylık bütçe belirlenmemiş.");
        }

        System.out.println("\n--- KAYITLI ABONELİKLER ---");
        servis.listSubscriptions();
        System.out.println("\nRapor sonu.");
    }

    /**
     * Belirtilen abonelik türünün adedini, aylık/yıllık eşdeğer giderini
     * ve toplam aylık harcama içindeki payını raporlar.
     */
    private void raporKategoriYazdir(String kategori,
                                     java.util.List<Subscription> abonelikler,
                                     int tur,
                                     double genelAylikHarcama) {
        int adet = 0;
        double aylikEsdegerToplam = 0;

        for (Subscription abonelik : abonelikler) {
            boolean eslesiyor =
                    (tur == 1 && abonelik instanceof DigitalSubscription)
                    || (tur == 2 && abonelik instanceof GymSubscription)
                    || (tur == 3 && abonelik instanceof InternetSubscription)
                    || (tur == 4 && abonelik instanceof PhoneSubscription);

            if (eslesiyor) {
                adet++;
                aylikEsdegerToplam += abonelik.getMonthlyEquivalentPrice();
            }
        }

        double pay = genelAylikHarcama > 0
                ? (aylikEsdegerToplam / genelAylikHarcama) * 100
                : 0;

        System.out.printf("%-14s | Adet: %d | Aylık: %.2f TL | Yıllık: %.2f TL | Harcama payı: %.2f%%%n",
                kategori, adet, aylikEsdegerToplam, aylikEsdegerToplam * 12, pay);
    }

}
