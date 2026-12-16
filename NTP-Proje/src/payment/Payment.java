package payment;

import subscription.Subscription;
import java.time.LocalDate;

// Bir ödemeyi temsil eder: hangi abonelik, ne kadar, hangi tarih.
public class Payment {

    private Subscription sub;
    private double amount;
    private LocalDate paymentDate;

    public Payment(Subscription sub, double amount, LocalDate paymentDate) {
        if (sub == null) throw new IllegalArgumentException("Ödeme bir aboneliğe bağlı olmalı.");
        if (!Double.isFinite(amount) || amount <= 0)
            throw new IllegalArgumentException("Ödeme tutarı sıfırdan büyük ve geçerli olmalı.");
        if (paymentDate == null) throw new IllegalArgumentException("Ödeme tarihi boş olamaz.");
        this.sub = sub;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    // Tutar belirtilmezse aboneliğin dönem ücreti kullanılır.
    public Payment(Subscription sub, LocalDate paymentDate) {
        this(sub, sub == null ? 0 : sub.getPrice(), paymentDate);
    }

    public Subscription getSub() { return sub; }
    public void setSub(Subscription sub) {
        if (sub == null) throw new IllegalArgumentException("Ödeme bir aboneliğe bağlı olmalı.");
        this.sub = sub;
    }

    public double getAmount() { return amount; }
    public void setAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0)
            throw new IllegalArgumentException("Ödeme tutarı sıfırdan büyük ve geçerli olmalı.");
        this.amount = amount;
    }

    public LocalDate getPaymentDate() { return paymentDate; }
    public void setPaymentDate(LocalDate paymentDate) {
        if (paymentDate == null) throw new IllegalArgumentException("Ödeme tarihi boş olamaz.");
        this.paymentDate = paymentDate;
    }

    @Override
    public String toString() {
        return "Abonelik: " + sub.getName() + " (ID: " + sub.getId() + ") | "
                + String.format("%.2f TL", amount) + " | Tarih: " + paymentDate;
    }
}
