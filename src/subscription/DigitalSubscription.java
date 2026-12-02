
package subscription;

public class DigitalSubscription extends Subscription {

    public DigitalSubscription(String name, double price, String date) {
        super(name, price, date);
    }

    @Override
    public String getDetails() {
        return "id: " + getId()
                + " | dijital abonelik: " + getName()
                + " | fiyat: " + String.format("%.2f", getPrice())
                + " tl | tarih: " + getDate();
    }
}
