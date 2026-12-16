package storage;

import payment.Payment;
import payment.PaymentService;
import subscription.SubscriptionService;
import subscription.Subscription;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

// Ödemeleri dosyaya kaydeden ve dosyadan geri yükleyen sınıf
public class PaymentStorage extends FileStorage {

    private PaymentService odemeServisi;          // ödemeleri yöneten servis (2. kişinin sınıfı)
    private SubscriptionService abonelikServisi;  // ödemeyi aboneliğe bağlamak için lazım

    public PaymentStorage(PaymentService odemeServisi, SubscriptionService abonelikServisi) {
        super("odemeler.txt");
        this.odemeServisi = odemeServisi;
        this.abonelikServisi = abonelikServisi;
    }

    // Tüm ödemeleri "aboneliğin id'si;tutar;tarih" biçiminde dosyaya yazar
    @Override
    public void kaydet() throws StorageException {
        List<String> satirlar = new ArrayList<>();
        for (Payment odeme : odemeServisi.getPayments()) {
            String satir = odeme.getSub().getId() + ";"
                    + odeme.getAmount() + ";"
                    + odeme.getPaymentDate();
            satirlar.add(satir);
        }
        satirlariYaz(satirlar);
    }

    // Dosyadaki her satırı okuyup ödeme nesnesine çevirir ve doğru aboneliğe bağlar
    @Override
    public void yukle() throws StorageException {
        List<String> satirlar = satirlariOku();
        for (String satir : satirlar) {
            try {
                String[] parcalar = satir.split(";");
                if (parcalar.length != 3) {
                    throw new IllegalArgumentException("Eksik bilgi var.");
                }
                int abonelikId = Integer.parseInt(parcalar[0]);
                double tutar = Double.parseDouble(parcalar[1]);
                if (abonelikId <= 0 || !Double.isFinite(tutar) || tutar <= 0) {
                    throw new IllegalArgumentException("Geçersiz ödeme bilgisi.");
                }
                LocalDate tarih = LocalDate.parse(parcalar[2]);

                // ID ile aboneliği bul
                Subscription abonelik = abonelikServisi.findById(abonelikId);
                if (abonelik == null) {
                    throw new IllegalArgumentException("Ödemenin bağlı olduğu abonelik bulunamadı.");
                }
                odemeServisi.addPayment(new Payment(abonelik, tutar, tarih));
            } catch (IllegalArgumentException | DateTimeParseException e) {
                throw new StorageException("odemeler.txt dosyasında bozuk kayıt bulundu: " + satir);
            }
        }
    }
}