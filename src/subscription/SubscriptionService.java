package subscription;

import java.util.ArrayList;
import java.util.List;

// tüm abonelikleri tek bir listede yöneten tek sınıf
public class SubscriptionService {

    //  4 farklı alt sınıfı tek bir subscription listede tutuyor
    private List<subscription> subscriptions = new ArrayList<>();

    // yeni abonelik ekleme
    public void addSubscription(subscription sub) {
        subscriptions.add(sub);
        System.out.println("Eklendi: " + sub.getName());
    }

    // id ye göre abonelik silme
    public void removeSubscription(int id) {
        subscriptions.removeIf(sub -> sub.getId() == id);
        System.out.println(id + " ID'li abonelik silindi.");
    }

    // tüm abonelikleri listeleme
    public void listSubscriptions() {
        System.out.println("--- Tüm Abonelikler ---");
        for (subscription sub : subscriptions) {
            System.out.println(sub.getDetails());
        }
    }

    // toplam aylık maliyeti hesaplama
    public double calculateTotalCost() {
        double total = 0;
        for (subscription sub : subscriptions) {
            total += sub.getPrice();
        }
        return total;
    }
}