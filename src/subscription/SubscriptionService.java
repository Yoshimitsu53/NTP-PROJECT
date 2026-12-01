package subscription;

import java.util.ArrayList;
import java.util.List;

// tüm abonelikleri tek bir listede yöneten tek sınıf
public class SubscriptionService {
    //  4 farklı alt sınıfı tek bir subscription listede tutuyor
    private List<subscription> subscriptions = new ArrayList<>();
    public void addSubscription(subscription sub) {
        if (sub == null) { // boş (null) abonelik eklenmesini engellemek için eklendi
            throw new IllegalArgumentException("Abonelik boş olamaz.");
        }
        if (findById(sub.getId()) != null) { // aynı ID'li aboneliğin iki kez eklenmesini engellemek için eklendi
            throw new IllegalArgumentException("Bu ID'ye sahip abonelik zaten kayıtlı.");
        }
        subscriptions.add(sub);
        System.out.println("Eklendi: " + sub.getName() + " (ID: " + sub.getId() + ")");
    }


    // id ye göre abonelik silme
    public boolean removeSubscription(int id) {
        boolean removed = subscriptions.removeIf(sub -> sub.getId() == id);
        if (removed) {
            System.out.println(id + " ID'li abonelik silindi.");
        } else {
            System.out.println(id + " ID'li abonelik bulunamadı.");
        }
        return removed;
    }
    // idye göre tek bir aboneliği listeden bulup çağırmak için eklendi
    public subscription findById(int id) {
        for (subscription sub : subscriptions) {
            if (sub.getId() == id) {
                return sub;
            }
        }
        return null;
    }
    // idsi verilen aboneliğin fiyatını güncellemek için eklendi
    public boolean updatePrice(int id, double newPrice) {
        subscription sub = findById(id);
        if (sub == null) {
            System.out.println(id + " ID'li abonelik bulunamadı.");
            return false;
        }
        sub.setPrice(newPrice);
        return true;
    }


    // tüm abonelikleri listeleme
    public void listSubscriptions() {
        System.out.println("--- Tüm Abonelikler ---");
        if (subscriptions.isEmpty()) { // liste boşsa uyarı vermesi için eklendi
            System.out.println("Kayıtlı abonelik yok.");
            return;
        }
        for (subscription sub : subscriptions) {
            System.out.println(sub.getDetails());}}
    // diğer paketlerin  orijinal listeyi bozmadan erişmesi
    public List<subscription> getSubscriptions() {
        return new ArrayList<>(subscriptions);
    }
    // toplam kayıtlı abonelik sayısını döndürmek için
    public int getSubscriptionCount() {
        return subscriptions.size();}
    // toplam aylık maliyeti hesaplama
    public double calculateTotalCost() {
        double total = 0;
        for (subscription sub : subscriptions) {
            total += sub.getPrice();}
        return total;
    }
}