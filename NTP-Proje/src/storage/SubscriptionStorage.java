package storage;

import subscription.*;

import java.util.ArrayList;
import java.util.List;

// Abonelikleri dosyaya kaydeden ve dosyadan geri yükleyen sınıf
public class SubscriptionStorage extends FileStorage {

    private SubscriptionService servis; // abonelik listesini yöneten servis (1. kişinin sınıfı)

    public SubscriptionStorage(SubscriptionService servis) {
        super("abonelikler.txt"); // üst sınıfa dosya adını veriyoruz
        this.servis = servis;
    }

    // Tüm abonelikleri "tür;id;isim;fiyat;tarih;periyotAy" biçiminde dosyaya yazar

    public void kaydet() throws StorageException {
        List<String> satirlar = new ArrayList<>();
        for (Subscription abonelik : servis.getSubscriptions()) {
            String satir = turBul(abonelik) + ";"
                    + abonelik.getId() + ";"
                    + abonelik.getName() + ";"
                    + abonelik.getPrice() + ";"
                    + abonelik.getDate() + ";"
                    + abonelik.getPeriodMonths();
            satirlar.add(satir);
        }
        satirlariYaz(satirlar);
    }

    // Dosyadaki her satırı okuyup abonelik nesnesine çevirir ve listeye ekler
    @Override
    public void yukle() throws StorageException {
        List<String> satirlar = satirlariOku();
        for (String satir : satirlar) {
            try {
                String[] parcalar = satir.split(";");
                if (parcalar.length != 5 && parcalar.length != 6) {
                    throw new IllegalArgumentException("Eksik veya fazla bilgi var.");
                }
                String tur = parcalar[0];
                int id = Integer.parseInt(parcalar[1]);
                String isim = InputValidator.isimKontrol(parcalar[2]);
                double fiyat = Double.parseDouble(parcalar[3]);
                String tarih = InputValidator.dosyaTarihiKontrol(parcalar[4]);
                // Eski 5 alanlı kayıtlar geriye dönük uyumluluk için aylık kabul edilir.
                int periodMonths = parcalar.length == 6 ? Integer.parseInt(parcalar[5]) : 1;
                if (periodMonths != 1 && periodMonths != 12) {
                    throw new IllegalArgumentException("Geçersiz ödeme periyodu.");
                }

                Subscription abonelik = abonelikOlustur(tur, id, isim, fiyat, tarih, periodMonths);
                servis.addSubscription(abonelik);
            } catch (IllegalArgumentException e) {
                throw new StorageException("abonelikler.txt dosyasında bozuk kayıt bulundu: " + satir);
            }
        }
    }

    // Aboneliğin hangi alt sınıftan olduğunu bulur
    private String turBul(Subscription abonelik) {
        if (abonelik instanceof DigitalSubscription) {
            return "DIJITAL";
        } else if (abonelik instanceof GymSubscription) {
            return "SPOR";
        } else if (abonelik instanceof InternetSubscription) {
            return "INTERNET";
        } else if (abonelik instanceof PhoneSubscription) {
            return "TELEFON";
        }
        throw new IllegalArgumentException("Bilinmeyen abonelik türü.");
    }

    // Türe bakarak doğru alt sınıftan nesne oluşturur (ID'li yeni constructor ile)
    private Subscription abonelikOlustur(String tur, int id, String isim, double fiyat, String tarih, int periodMonths) {
        if (tur.equals("DIJITAL")) {
            return new DigitalSubscription(id, isim, fiyat, tarih, periodMonths);
        } else if (tur.equals("SPOR")) {
            return new GymSubscription(id, isim, fiyat, tarih, periodMonths);
        } else if (tur.equals("INTERNET")) {
            return new InternetSubscription(id, isim, fiyat, tarih, periodMonths);
        } else if (tur.equals("TELEFON")) {
            return new PhoneSubscription(id, isim, fiyat, tarih, periodMonths);
        }
        throw new IllegalArgumentException("Bilinmeyen abonelik türü: " + tur);
    }
}