package subscription;

// ev interneti aboneliklerin temsil eden alt sınıf
public class InternetSubscription extends subscription {

    public InternetSubscription(int id, String name, double price, String date) {
        super(id, name, price, date);
    }

    @Override
    public String getDetails() {
        return "internet aboneliği: " + getName() + " | fiyat: " + getPrice() + " tl | tarih: " + getDate();
    }
}