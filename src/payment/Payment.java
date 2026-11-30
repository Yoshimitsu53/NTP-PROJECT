package payment;

import subscription.subscription;
import java.time.LocalDate;

// Bir ödemeyi temsil eder: hangi abonelik, ne kadar, hangi tarih.
public class Payment {

    private subscription sub;       // ödemenin ait olduğu abonelik
    private double amount;          // ödeme tutarı
    private LocalDate paymentDate;  // ödeme tarihi

    // Constructor: tutarı biz veriyoruz
    public Payment(subscription sub, double amount, LocalDate paymentDate) {
        this.sub = sub;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    // Method Overloading: tutar verilmezse aboneliğin fiyatı kullanılır
    public Payment(subscription sub, LocalDate paymentDate) {
        this.sub = sub;
        this.amount = sub.getPrice();
        this.paymentDate = paymentDate;
    }

    // Getter ve Setter metotları
    public subscription getSub() {
        return sub;
    }

    public void setSub(subscription sub) {
        this.sub = sub;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    // Method Overriding: ödeme bilgisini okunabilir yazdırır
    @Override
    public String toString() {
        return "Odeme: " + sub.getName() + " | " + amount + " TL | " + paymentDate;
    }
}