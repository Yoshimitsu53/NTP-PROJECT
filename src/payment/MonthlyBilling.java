package payment;

import subscription.Subscription;
import java.util.List;

// Aylık abonelikler için maliyet hesaplar (getPrice() aylık ücret kabul edilir).
public class MonthlyBilling {

    // Tek aboneliğin aylık maliyeti
    public double calculateMonthlyCost(Subscription sub) {
        return sub.getPrice();
    }

    // Birden fazla aboneliğin aylık toplamı.
    // Polymorphism: listede hangi alt sınıf olursa olsun getPrice() çalışır.
    public double calculateTotalMonthlyCost(List<Subscription> subscriptions) {
        double total = 0;
        for (Subscription sub : subscriptions) {
            total += calculateMonthlyCost(sub);
        }
        return total;
    }
}