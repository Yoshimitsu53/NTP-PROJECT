
package subscription;

public abstract class Subscription {

    private static int nextId = 1;

    private int id;
    private String name;
    private double price;
    private String date;

    public Subscription(String name, double price, String date) {
        this.id = nextId++;
        this.name = name;
        this.price = price;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public abstract String getDetails();
}
