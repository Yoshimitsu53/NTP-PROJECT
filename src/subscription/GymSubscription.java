package subscription; //burası spor salonu abonelikleri için ana sınıftan kalıtım alıp ve kendi detaylarını yazdırıyo
public class GymSubscription extends subscription {
    //  id üst sınıfta otomatik atanıyor
    public GymSubscription(String name, double price, String date) {
        super(name, price, date);
    }
    // başa getid eklendi fiyat %2f formatına alındı
    @Override
    public String getDetails() {
        return "id: " + getId() + " | spor salonu aboneliği: " + getName() + " | fiyat: " + String.format("%.2f", getPrice()) + " tl | tarih: " + getDate();
    }
}