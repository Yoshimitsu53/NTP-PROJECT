package subscription;

public abstract class Subscription { //tüm aboneliklerin ortak kalıbı burası
    private static int idCounter = 1; // tüm abonelikler için ortak çalışan otomatik id sayacı
    private final int id; // abonelik idsi sonradan değiştirilemesin diye final eklendi
    private String name;
    private double price;
    private String date;
    public Subscription(String name, double price, String date) { // 4 temel bilgiyi aldı
        setName(name); // veriler kurucuda doğrudan setter doğrulamasından geçiriliyor
        setPrice(price);
        setDate(date);
        this.id = idCounter++; // dışarıdan id alma kaldırıldı, otomatik 1, 2, 3 diye atanıyor
    }


    protected Subscription(int id,String name,double price,String date){
        if (id<=0){
            throw new IllegalArgumentException("ID pozitif olmalı.");
        }
        setName(name);
        setPrice(price);
        setDate(date);
        this.id=id;
        if(id>=idCounter){
            idCounter= id+1;

        }
    }



    public int getId() {
        return id;}
    public String getName() {
        return name;}
    // kurucudan güvenle çağrılması için final yapıldı ve boş isim kontrolü eklendi
    public final void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Abonelik adı boş olamaz.");
        }
        this.name = name.trim();
    }
    public double getPrice() {
        return price;
    }
    public final void setPrice(double price) {
        if (price < 0 || Double.isNaN(price) || Double.isInfinite(price)) {
            throw new IllegalArgumentException("Fiyat geçerli ve negatif olmayan bir sayı olmalı.");
        }
        this.price = price;
    }
    public String getDate() {
        return date;
    }
    // kurucudan çağrılması için final yapıldı boş tarih kontrolü eklendi
    public final void setDate(String date) {
        if (date == null || date.trim().isEmpty()) {
            throw new IllegalArgumentException("Tarih boş olamaz.");
        }
        this.date = date.trim();
    }
    public abstract String getDetails();
    // abonelik nesnesi doğrudan println ile yazdırıldığında getDetails çalışsın diye eklendi
    @Override
    public String toString() {
        return getDetails();
    }
}