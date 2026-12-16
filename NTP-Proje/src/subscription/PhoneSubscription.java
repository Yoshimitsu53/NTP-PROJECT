package subscription;
// telefon hattı ve tarife aboneliklerini temsil eden alt sınıf
public class PhoneSubscription extends Subscription {
    //  id üst sınıfta otomatik atanıyor
    public PhoneSubscription(String name, double price, String date) {
        super(name, price, date);
    }

    //YENİ eklendi id leri parametre olarak alıyor
    public PhoneSubscription(int id,String name, double price, String date){

        super(id, name, price, date);

    }
    // listelemede id görünmesi için başa getid eklendi
    public PhoneSubscription(String name, double price, String date, int periodMonths) {
        super(name, price, date, periodMonths);
    }

    public PhoneSubscription(int id, String name, double price, String date, int periodMonths) {
        super(id, name, price, date);
        setPeriodMonths(periodMonths);
    }

    @Override
    public String getDetails() {
        return "id: " + getId() + " | telefon aboneliği: " + getName() + " | fiyat: " + String.format("%.2f", getPrice()) + " tl | periyot: " + (getPeriodMonths() == 12 ? "yıllık" : "aylık") + " | tarih: " + getDate();
    }
}