package subscription; //burası netflix spotify gibi dijital aboneliklerin  için ana sınıftan kalıtım alıp super ile üst sınıflara aktarıyo;

public class DigitalSubscription extends subscription {

    public DigitalSubscription(int id, String name, double price, String date) {
        super(id, name, price, date);
    }

    @Override
    public String getDetails() {
        return "dijital abonelik: " + getName() + " | fiyat: " + getPrice() + " tl | tarih: " + getDate();
    }
}