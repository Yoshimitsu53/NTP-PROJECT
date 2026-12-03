package payment;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

// Yaklaşan ve geçmiş ödemeleri kontrol edip konsola uyarı yazar.
public class PaymentReminder {

    private int warningDays; // ödemeye kaç gün kala uyarı verilecek

    public PaymentReminder(int warningDays) {
        this.warningDays = warningDays;
    }

    // Ödemeye kaç gün kaldı? (ödeme tarihi geçtiyse negatif çıkar)
    public long getDaysLeft(PaymentSchedule schedule) {
        return ChronoUnit.DAYS.between(LocalDate.now(), schedule.getNextPaymentDate());
    }

    // Ödeme yaklaşıyor mu?
    public boolean isUpcoming(PaymentSchedule schedule) {
        long days = getDaysLeft(schedule);
        return days >= 0 && days <= warningDays;
    }

    // Ödeme tarihi geçmiş mi?
    public boolean isOverdue(PaymentSchedule schedule) {
        return getDaysLeft(schedule) < 0;
    }

    // Tüm takvimleri kontrol edip uyarıları yazdırır
    public void checkReminders(ArrayList<PaymentSchedule> schedules) {
        for (PaymentSchedule schedule : schedules) {
            String name = schedule.getSub().getName();
            long days = getDaysLeft(schedule);
            if (isOverdue(schedule)) {
                System.out.println("GECIKMIS ODEME: " + name + " (" + (-days) + " gun gecti)");
            } else if (isUpcoming(schedule)) {
                System.out.println("UYARI: " + name + " odemesine " + days + " gun kaldi");
            }
        }
    }
}