
package subscription;

public class GymSubscription extends Subscription {

    public GymSubscription(String name, double price, String date) {
        super(name, price, date);
    }

    @Override
    public String getDetails() {
        return "id: " + getId()
                + " | spor salonu aboneliği: " + getName()
                + " | fiyat: " + String.format("%.2f", getPrice())
                + " tl | tarih: " + getDate();
    }
}
