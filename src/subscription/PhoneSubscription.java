package subscription;
// telefon hattı ve tarife aboneliklerini temsil eden alt sınıf
public class PhoneSubscription extends subscription {
    //  id üst sınıfta otomatik atanıyor
    public PhoneSubscription(String name, double price, String date) {
        super(name, price, date);
    }
    // listelemede id görünmesi için başa getid eklendi
    @Override
    public String getDetails() {
        return "id: " + getId() + " | telefon aboneliği: " + getName() + " | fiyat: " + String.format("%.2f", getPrice()) + " tl | tarih: " + getDate();
    }
}