package payment;

import subscription.subscription;
import java.util.List;

// Yıllık abonelikler için maliyet hesaplar (getPrice() yıllık ücret kabul edilir).
public class YearlyBilling {

    // Tek aboneliğin yıllık maliyeti
    public double calculateYearlyCost(subscription sub) {
        return sub.getPrice();
    }

    // Yıllık ücretin aylık karşılığı: 12 aya bölünür (1200 TL -> 100 TL)
    public double calculateMonthlyEquivalent(subscription sub) {
        return calculateYearlyCost(sub) / 12;
    }

    // Birden fazla aboneliğin yıllık toplamı
    public double calculateTotalYearlyCost(List<subscription> subscriptions) {
        double total = 0;
        for (subscription sub : subscriptions) {
            total += calculateYearlyCost(sub);
        }
        return total;
    }
}