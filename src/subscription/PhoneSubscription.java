package subscription;

// telefon hattı ve tarife aboneliklerini temsil eden alt sınıf
public class PhoneSubscription extends subscription {

    public PhoneSubscription(int id, String name, double price, String date) {
        super(id, name, price, date);
    }

    @Override
    public String getDetails() {
        return "telefon aboneliği: " + getName() + " | fiyat: " + getPrice() + " tl | tarih: " + getDate();
    }
}