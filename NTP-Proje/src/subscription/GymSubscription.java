package subscription; //burası spor salonu abonelikleri için ana sınıftan kalıtım alıp ve kendi detaylarını yazdırıyo
public class GymSubscription extends Subscription {
    //  id üst sınıfta otomatik atanıyor
    public GymSubscription(String name, double price, String date) {
        super(name, price, date);
    }

    //YENİ eklendi id leri parametre olarak alıyor
    public GymSubscription(int id,String name, double price, String date){

        super(id, name, price, date);

    }
    // başa getid eklendi fiyat %2f formatına alındı
    public GymSubscription(String name, double price, String date, int periodMonths) {
        super(name, price, date, periodMonths);
    }

    public GymSubscription(int id, String name, double price, String date, int periodMonths) {
        super(id, name, price, date);
        setPeriodMonths(periodMonths);
    }

    @Override
    public String getDetails() {
        return "id: " + getId() + " | spor salonu aboneliği: " + getName() + " | fiyat: " + String.format("%.2f", getPrice()) + " tl | periyot: " + (getPeriodMonths() == 12 ? "yıllık" : "aylık") + " | tarih: " + getDate();
    }
}