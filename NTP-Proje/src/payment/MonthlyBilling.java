package payment;

import subscription.Subscription;
import java.util.List;

// Aylık eşdeğer maliyeti hesaplar; yıllık fiyatlar 12 aya bölünür.
public class MonthlyBilling {

    // Tek aboneliğin aylık maliyeti
    public double calculateMonthlyCost(Subscription sub) {
        return sub.getMonthlyEquivalentPrice();
    }

    // Birden fazla aboneliğin aylık toplamı.
    // Polymorphism: listede hangi abonelik alt sınıfı olursa olsun ortak maliyet metodu kullanılır.
    public double calculateTotalMonthlyCost(List<Subscription> subscriptions) {
        double total = 0;
        for (Subscription sub : subscriptions) {
            total += calculateMonthlyCost(sub);
        }
        return total;
    }
}