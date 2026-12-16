package ConsoleMenu;

import payment.Payment;
import payment.PaymentService;
import storage.SafeInputReader;
import subscription.Subscription;
import subscription.SubscriptionService;

import java.time.LocalDate;
import java.util.List;
import java.util.function.BooleanSupplier;

// Ödeme işlemlerini ana menüden ayrı yönetir; kayıt işlemini ana menünün
// doğrulanmış kaydetme/yedekleme akışına devreder.
public class OdemeMenu {

    private final PaymentService odemeServisi;
    private final SubscriptionService abonelikServisi;
    private final SafeInputReader okuyucu;
    private final BooleanSupplier kaydet;

    public OdemeMenu(PaymentService odemeServisi,
                     SubscriptionService abonelikServisi,
                     SafeInputReader okuyucu,
                     BooleanSupplier kaydet) {
        this.odemeServisi = odemeServisi;
        this.abonelikServisi = abonelikServisi;
        this.okuyucu = okuyucu;
        this.kaydet = kaydet;
    }

    public void menuGoster() {
        while (true) {
            System.out.println("\n===== ÖDEME İŞLEMLERİ =====");
            System.out.println("1 - Yeni Ödeme Kaydet");
            System.out.println("2 - Tüm Ödemeleri Listele");
            System.out.println("3 - Aboneliğe Göre Ödeme Geçmişi");
            System.out.println("4 - Toplam Ödeme Özeti");
            System.out.println("0 - Ana Menüye Dön");
            int secim = okuyucu.secimOku("Seçiminiz: ", 0, 4);
            switch (secim) {
                case 0: return;
                case 1: odemeEkle(); break;
                case 2: odemeServisi.listPayments(); break;
                case 3: abonelikGecmisi(); break;
                case 4: toplamOzet(); break;
                default: break;
            }
        }
    }

    private void odemeEkle() {
        System.out.println("\n--- YENİ ÖDEME KAYDI ---");
        List<Subscription> abonelikler = abonelikServisi.getSubscriptions();
        if (abonelikler.isEmpty()) {
            System.out.println("Ödeme kaydetmek için önce bir abonelik eklemelisiniz.");
            return;
        }
        abonelikServisi.listSubscriptions();
        int abonelikId = okuyucu.secimOku("Ödeme yapılacak aboneliğin ID numarası: ", 1, Integer.MAX_VALUE);
        Subscription abonelik = abonelikServisi.findById(abonelikId);
        if (abonelik == null) {
            System.out.println("Bu ID ile kayıtlı abonelik bulunamadı. Ödeme eklenmedi.");
            return;
        }

        double tutar;
        while (true) {
            tutar = okuyucu.fiyatOku("Ödenen tutar (TL): ");
            if (tutar > 0) break;
            System.out.println("Ödeme tutarı sıfırdan büyük olmalı.");
        }
        String tarihMetni = okuyucu.tarihOku("Ödeme tarihi (gg.aa.yyyy): ");
        LocalDate tarih = LocalDate.parse(tarihMetni);

        Payment yeniOdeme = new Payment(abonelik, tutar, tarih);
        odemeServisi.addPayment(yeniOdeme);
        if (kaydet.getAsBoolean()) {
            System.out.println("Ödeme kaydedildi ve yedeklendi.");
        } else {
            System.out.println("UYARI: Ödeme belleğe eklendi ancak dosyaya kaydedilemedi.");
            System.out.println("Program kapatılırsa bu ödeme kaydı kaybolabilir.");
        }
    }

    private void abonelikGecmisi() {
        if (abonelikServisi.getSubscriptions().isEmpty()) {
            System.out.println("Kayıtlı abonelik bulunmuyor.");
            return;
        }
        abonelikServisi.listSubscriptions();
        int id = okuyucu.secimOku("Geçmişini görmek istediğiniz aboneliğin ID numarası: ", 1, Integer.MAX_VALUE);
        if (abonelikServisi.findById(id) == null) {
            System.out.println("Bu ID ile kayıtlı abonelik bulunamadı.");
            return;
        }
        odemeServisi.showPaymentHistory(id);
    }

    private void toplamOzet() {
        List<Payment> odemeler = odemeServisi.getPayments();
        System.out.println("--- ÖDEME ÖZETİ ---");
        System.out.println("Toplam ödeme adedi: " + odemeler.size());
        System.out.printf("Toplam ödenen tutar: %.2f TL%n", odemeServisi.getTotalPaid());
    }
}
