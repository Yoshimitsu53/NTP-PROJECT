package payment;

import subscription.subscription;
import java.util.List;

// Aylık abonelikler için maliyet hesaplar (getPrice() aylık ücret kabul edilir).
public class MonthlyBilling {

    // Tek aboneliğin aylık maliyeti
    public double calculateMonthlyCost(subscription sub) {
        return sub.getPrice();
    }

    // Birden fazla aboneliğin aylık toplamı.
    // Polymorphism: listede hangi alt sınıf olursa olsun getPrice() çalışır.
    public double calculateTotalMonthlyCost(List<subscription> subscriptions) {
        double total = 0;
        for (subscription sub : subscriptions) {
            total += calculateMonthlyCost(sub);
        }
        return total;
    }
}