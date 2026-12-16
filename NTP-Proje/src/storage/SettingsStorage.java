package storage;

import analysis.Budget;
import subscription.User;

import java.util.ArrayList;
import java.util.List;

// Kullanıcının bütçesini ve kullanıcı bilgilerini dosyaya kaydeden ve yükleyen sınıf
public class SettingsStorage extends FileStorage {

    private Budget butce;     //
    private User kullanici;   //

    public SettingsStorage() {
        super("ayarlar.txt");
    }

    public Budget getButce() {
        return butce;
    }

    public void setButce(Budget butce) {
        this.butce = butce;
    }

    public User getKullanici() {
        return kullanici;
    }

    public void setKullanici(User kullanici) {
        this.kullanici = kullanici;
    }

    // Bütçe ve kullanıcı bilgisini "ad=değer" biçiminde dosyaya yazar
    @Override
    public void kaydet() throws StorageException {
        List<String> satirlar = new ArrayList<>();
        if (butce != null) {
            satirlar.add("butce=" + butce.getMonthlyLimit());
        }
        if (kullanici != null) {
            satirlar.add("kullaniciAdi=" + kullanici.getName());
            satirlar.add("eposta=" + kullanici.getEmail());
        }
        satirlariYaz(satirlar);
    }

    // Dosyadaki satırları okuyup bütçe ve kullanıcı nesnelerini yeniden oluşturur
    @Override
    public void yukle() throws StorageException {
        List<String> satirlar = satirlariOku();
        String kullaniciAdi = null;
        String eposta = null;

        for (String satir : satirlar) {
            String[] parcalar = satir.split("=");
            if (parcalar.length != 2) {
                throw new StorageException("ayarlar.txt dosyasında bozuk kayıt bulundu: " + satir);
            }
            String anahtar = parcalar[0];
            String deger = parcalar[1];

            try {
                if (anahtar.equals("butce")) {
                    butce = new Budget(Double.parseDouble(deger));
                } else if (anahtar.equals("kullaniciAdi")) {
                    kullaniciAdi = deger;
                } else if (anahtar.equals("eposta")) {
                    eposta = deger;
                }
            } catch (IllegalArgumentException e) {
                throw new StorageException("ayarlar.txt dosyasında geçersiz değer bulundu: " + satir);
            }
        }

        // kullanıcı ancak hem isim hem e-posta bulunduysa oluşturulur
        if (kullaniciAdi != null && eposta != null) {
            try {
                kullanici = new User(kullaniciAdi, eposta);
            } catch (IllegalArgumentException e) {
                throw new StorageException("ayarlar.txt dosyasındaki kullanıcı bilgileri bozuk.");
            }
        }
    }
}