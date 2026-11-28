package subscription; //"burası spor salonu abonelikleri için ana sınıftan kalıtım alıp ve kendi detaylarını yazdırıyo."
public class GymSubscription extends subscription {
    public GymSubscription(int id, String name, double price, String date) {
        super(id, name, price, date);
    }
    @Override
    public String getDetails() {
        return "spor salonu aboneliği: " + getName() + " | fiyat: " + getPrice() + " tl | Tarih: " + getDate();
    }
}