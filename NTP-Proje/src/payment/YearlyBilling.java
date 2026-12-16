package payment;

import subscription.Subscription;
import java.util.List;

// Aboneliğin yıllık eşdeğer maliyetini hesaplar.
public class YearlyBilling {

    // Tek aboneliğin yıllık maliyeti
    public double calculateYearlyCost(Subscription sub) {
        return sub.getMonthlyEquivalentPrice() * 12;
    }

    // Yıllık ücretin aylık karşılığı: 12 aya bölünür (1200 TL -> 100 TL)
    public double calculateMonthlyEquivalent(Subscription sub) {
        return sub.getMonthlyEquivalentPrice();
    }

    // Birden fazla aboneliğin yıllık toplamı
    public double calculateTotalYearlyCost(List<Subscription> subscriptions) {
        double total = 0;
        for (Subscription sub : subscriptions) {
            total += calculateYearlyCost(sub);
        }
        return total;
    }
}