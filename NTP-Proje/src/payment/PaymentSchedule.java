package payment;

import subscription.Subscription;
import java.time.LocalDate;
import java.util.ArrayList;

// Bir aboneliğin ödeme takvimi.
// Subscription'daki date alanı "yyyy-MM-dd" (örn: 2026-12-01) biçiminde olmalı.
public class PaymentSchedule {

    private Subscription sub;           // takvimi tutulan abonelik
    private LocalDate nextPaymentDate;  // bir sonraki ödeme tarihi
    private int periodMonths;           // kaç ayda bir ödeme: 1 = aylık, 12 = yıllık

    public PaymentSchedule(Subscription sub, int periodMonths) {
        if (periodMonths <= 0) { // geçersiz periyot girilirse aylık kabul et
            periodMonths = 1;
        }
        this.sub = sub;
        this.periodMonths = periodMonths;
        this.nextPaymentDate = LocalDate.parse(sub.getDate()); // String -> LocalDate
    }

    // Method Overloading: periyot verilmezse aylık kabul edilir
    public PaymentSchedule(Subscription sub) {
        this.sub = sub;
        this.periodMonths = sub.getPeriodMonths();
        this.nextPaymentDate = LocalDate.parse(sub.getDate());
    }

    public Subscription getSub() {
        return sub;
    }

    public LocalDate getNextPaymentDate() {
        return nextPaymentDate;
    }

    public int getPeriodMonths() {
        return periodMonths;
    }

    // Ödeme yapılınca tarihi bir sonraki döneme kaydırır (plusMonths: ay ekler)
    public void moveToNextPeriod() {
        nextPaymentDate = nextPaymentDate.plusMonths(periodMonths);
    }

    // Sıradaki ödeme tarihlerini listeler (count: kaç tane isteniyor)
    public ArrayList<LocalDate> listDates(int count) {
        ArrayList<LocalDate> dates = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            dates.add(nextPaymentDate.plusMonths(periodMonths * i));
        }
        return dates;
    }

    @Override
    public String toString() {
        return sub.getName() + " | siradaki odeme: " + nextPaymentDate;
    }
}