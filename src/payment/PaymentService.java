package payment;

import java.util.ArrayList;

// Ödeme kayıtlarını yöneten sınıf (SubscriptionService'e benzer).
public class PaymentService {

    // Composition: ödeme listesi bu sınıfın içinde tutulur
    private ArrayList<Payment> payments = new ArrayList<>();

    // Yeni ödeme kaydı ekler
    public void addPayment(Payment payment) {
        if (payment == null) {
            System.out.println("Hata: odeme bos olamaz.");
            return; // metottan çık, kayıt ekleme
        }
        if (payment.getAmount() <= 0) {
            System.out.println("Hata: odeme tutari 0'dan buyuk olmali, kaydedilmedi.");
            return;
        }
        payments.add(payment);
        System.out.println("Odeme kaydedildi: " + payment);
    }

    public ArrayList<Payment> getPayments(){
        return new ArrayList<>(payments);   // stroge sınıfına verilerin  bir kopyasını oluşturmak için yazıldı
    }

    // Tüm ödemeleri listeler
    public void listPayments() {
        System.out.println("--- Tum Odemeler ---");
        for (Payment p : payments) {
            System.out.println(p);
        }
    }

    // Bir aboneliğin (id ile) ödeme geçmişini gösterir
    public void showPaymentHistory(int subscriptionId) {
        System.out.println("--- Odeme Gecmisi (abonelik ID: " + subscriptionId + ") ---");
        for (Payment p : payments) {
            if (p.getSub().getId() == subscriptionId) {
                System.out.println(p);
            }
        }
    }

    // Toplam ödenen tutar
    public double getTotalPaid() {
        double total = 0;
        for (Payment p : payments) {
            total += p.getAmount();
        }
        return total;
    }
}