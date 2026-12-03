package subscription; //burası netflix spotify gibi dijital aboneliklerin  için ana sınıftan kalıtım alıp super ile üst sınıflara aktarıyo;
public class DigitalSubscription extends Subscription {
    // id üst sınıfta otomatik atanıyor
    public DigitalSubscription(String name, double price, String date) {
        super(name, price, date);
    }
    //YENİ eklendi id leri parametre olarak alıyor
    public DigitalSubscription(int id,String name, double price, String date){

        super(id, name, price, date);

    }

    // listelemede id görünmesi için başa getid eklendi fiyat %2f ile iki basamaklı formata alındı
    @Override
    public String getDetails() {
        return "id: " + getId() + " | dijital abonelik: " + getName() + " | fiyat: " + String.format("%.2f", getPrice()) + " tl | tarih: " + getDate();
    }
}

