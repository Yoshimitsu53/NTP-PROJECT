
package subscription;

public class InternetSubscription extends Subscription {

    public InternetSubscription(String name, double price, String date) {
        super(name, price, date);
    }

    @Override
    public String getDetails() {
        return "id: " + getId()
                + " | internet aboneliği: " + getName()
                + " | fiyat: " + String.format("%.2f", getPrice())
                + " tl | tarih: " + getDate();
    }
}
