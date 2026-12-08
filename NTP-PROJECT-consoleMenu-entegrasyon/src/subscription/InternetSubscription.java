package subscription;
// ev interneti aboneliklerin temsil eden alt sınıf
public class InternetSubscription extends Subscription {
    public InternetSubscription(String name, double price, String date) {
        super(name, price, date);
    }

    //YENİ eklendi id leri parametre olarak alıyor

    public InternetSubscription(int id,String name, double price, String date){

        super(id, name, price, date);

    }
    @Override
    public String getDetails() {
        return "id: " + getId() + " | internet aboneliği: " + getName() + " | fiyat: " + String.format("%.2f", getPrice()) + " tl | tarih: " + getDate();    }
}