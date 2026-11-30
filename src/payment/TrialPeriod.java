package payment;

import subscription.subscription;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

// Ücretsiz deneme süresini takip eder.
public class TrialPeriod {

    private subscription sub;      // deneme yapılan abonelik
    private LocalDate startDate;   // deneme başlangıcı
    private LocalDate endDate;     // deneme bitişi

    public TrialPeriod(subscription sub, LocalDate startDate, LocalDate endDate) {
        this.sub = sub;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public subscription getSub() {
        return sub;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    // Tarihler mantıklı mı? (bitiş, başlangıçtan önce olmamalı)
    public boolean isValid() {
        return !endDate.isBefore(startDate);
    }

    // Deneme bugün devam ediyor mu?
    public boolean isActive() {
        LocalDate today = LocalDate.now();
        return !today.isBefore(startDate) && !today.isAfter(endDate);
    }

    // Denemenin bitmesine kaç gün kaldı? (bittiyse 0)
    public long getRemainingDays() {
        LocalDate today = LocalDate.now();
        if (today.isAfter(endDate)) {
            return 0;
        }
        return ChronoUnit.DAYS.between(today, endDate); // iki tarih arasındaki gün sayısı
    }
}