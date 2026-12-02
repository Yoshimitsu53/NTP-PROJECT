package storage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

// Tüm depolama sınıflarının ortak üst sınıfı.
// Dosyaya yazma ve dosyadan okuma işlerini tek yerde toplar.

public abstract class DosyaDepolama {

    private static final String KLASOR = "veriler";

    private String dosyaAdi; //

    public DosyaDepolama(String dosyaAdi) {
        this.dosyaAdi = dosyaAdi;
    }

    public String getDosyaAdi() {
        return dosyaAdi;
    }




    protected void satirlariYaz(List<String> satirlar) throws DepolamaHatasi {
        try {
            Files.createDirectories(Paths.get(KLASOR));
            Files.write(Paths.get(KLASOR, dosyaAdi), satirlar);
        } catch (IOException e) {
            throw new DepolamaHatasi(dosyaAdi + " dosyasına yazılamadı.");
        }
    }


    protected List<String> satirlariOku() throws DepolamaHatasi {
        Path yol = Paths.get(KLASOR, dosyaAdi);
        if (!Files.exists(yol)) {
            return new ArrayList<>(); // program ilk kez açılıyorsa dosya yoktur, bu bir hata değil
        }
        try {
            return Files.readAllLines(yol);
        } catch (IOException e) {
            throw new DepolamaHatasi(dosyaAdi + " dosyası okunamadı.");
        }
    }


    public abstract void kaydet() throws DepolamaHatasi;


    public abstract void yukle() throws DepolamaHatasi;
}