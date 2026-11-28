package subscription;

public abstract class subscription { //tüm aboneliklerin ortak kalıbı burası
    private int id;
    private String name;
    private double price;
    private String date;

    public subscription(int id, String name, double price, String date) { // 4 temel bilgiyi aldı
        this.id = id;
        this.name = name;
        this.price = price;
        this.date = date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
    public abstract  String getDetails();
}

