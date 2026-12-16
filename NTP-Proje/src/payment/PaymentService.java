package payment;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Ödeme kayıtlarını yöneten servis.
public class PaymentService {

    private final ArrayList<Payment> payments = new ArrayList<>();

    public void addPayment(Payment payment) {
        if (payment == null) throw new IllegalArgumentException("Ödeme boş olamaz.");
        // Payment kurucusu alanları doğrular; burada yalnızca kayıt eklenir.
        payments.add(payment);
    }

    public ArrayList<Payment> getPayments() {
        return new ArrayList<>(payments);
    }

    public List<Payment> getPaymentsBySubscription(int subscriptionId) {
        List<Payment> sonuc = new ArrayList<>();
        for (Payment payment : payments) {
            if (payment.getSub().getId() == subscriptionId) sonuc.add(payment);
        }
        sonuc.sort(Comparator.comparing(Payment::getPaymentDate));
        return sonuc;
    }

    public int removePaymentsForSubscription(int subscriptionId) {
        int oncekiBoyut = payments.size();
        payments.removeIf(p -> p.getSub().getId() == subscriptionId);
        return oncekiBoyut - payments.size();
    }

    public void listPayments() {
        List<Payment> sirali = new ArrayList<>(payments);
        sirali.sort(Comparator.comparing(Payment::getPaymentDate));
        System.out.println("--- TÜM ÖDEMELER (tarihe göre) ---");
        if (sirali.isEmpty()) {
            System.out.println("Henüz ödeme kaydı bulunmuyor.");
            return;
        }
        for (Payment payment : sirali) System.out.println(payment);
    }

    public void showPaymentHistory(int subscriptionId) {
        System.out.println("--- ÖDEME GEÇMİŞİ (Abonelik ID: " + subscriptionId + ") ---");
        List<Payment> gecmis = getPaymentsBySubscription(subscriptionId);
        if (gecmis.isEmpty()) {
            System.out.println("Bu abonelik için ödeme geçmişi bulunmuyor.");
            return;
        }
        for (Payment payment : gecmis) System.out.println(payment);
        System.out.printf("Toplam: %.2f TL (%d ödeme)%n", toplam(gecmis), gecmis.size());
    }

    public double getTotalPaid() { return toplam(payments); }

    private double toplam(List<Payment> liste) {
        double total = 0;
        for (Payment payment : liste) total += payment.getAmount();
        return total;
    }
}
