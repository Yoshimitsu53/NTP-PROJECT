
package subscription;

import java.util.ArrayList;
import java.util.List;

public class SubscriptionService {

    private List<Subscription> subscriptions = new ArrayList<>();

    public void addSubscription(Subscription sub) {
        if (sub == null) {
            throw new IllegalArgumentException("Abonelik boş olamaz.");
        }

        if (findById(sub.getId()) != null) {
            throw new IllegalArgumentException("Bu ID'ye sahip abonelik zaten kayıtlı.");
        }

        subscriptions.add(sub);
        System.out.println("Eklendi: " + sub.getName() + " (ID: " + sub.getId() + ")");
    }

    public boolean removeSubscription(int id) {
        boolean removed = subscriptions.removeIf(sub -> sub.getId() == id);

        if (removed) {
            System.out.println(id + " ID'li abonelik silindi.");
        } else {
            System.out.println(id + " ID'li abonelik bulunamadı.");
        }

        return removed;
    }

    public Subscription findById(int id) {
        for (Subscription sub : subscriptions) {
            if (sub.getId() == id) {
                return sub;
            }
        }

        return null;
    }

    public boolean updatePrice(int id, double newPrice) {
        Subscription sub = findById(id);

        if (sub == null) {
            System.out.println(id + " ID'li abonelik bulunamadı.");
            return false;
        }

        sub.setPrice(newPrice);
        return true;
    }

    public void listSubscriptions() {
        System.out.println("--- Tüm Abonelikler ---");

        if (subscriptions.isEmpty()) {
            System.out.println("Kayıtlı abonelik yok.");
            return;
        }

        for (Subscription sub : subscriptions) {
            System.out.println(sub.getDetails());
        }
    }

    public List<Subscription> getSubscriptions() {
        return new ArrayList<>(subscriptions);
    }

    public int getSubscriptionCount() {
        return subscriptions.size();
    }

    // Farklı ödeme periyotlarını aylık eşdeğere çevirerek toplam aylık maliyeti verir.
    public double calculateTotalCost() {
        double total = 0;

        for (Subscription sub : subscriptions) {
            total += sub.getMonthlyEquivalentPrice();
        }

        return total;
    }

    public double calculateTotalMonthlyCost() {
        return calculateTotalCost();
    }
}
