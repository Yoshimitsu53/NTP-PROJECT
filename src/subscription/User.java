package subscription; // uygulamayı kullanan kişinin bilgilerini kapsülleyerek tutan sınıf.
public class User {
    private static int idCounter = 1; // her yeni kullanıcıda 1 artan ortak otomatik id sayacı
    private final int id; // ID sonradan değiştirilemesin diye final yapıldı (setId kaldırıldı)
    private String name;
    private String email;
    // dışarıdan id alma kalktı  isim ve eposta doğrulaması idye otomatik atanıyor


    public User(String name, String email) {
        setName(name);
        setEmail(email);
        this.id = idCounter++; // kullanıcıya otomatik artan id atanıyor
    }
    public int getId() {
        return id;}
    public String getName() {
        return name;
    }
    // kurucudan güvenle çağrılabilmesi için final yapıldı ve boş isim kontrolü
    public final void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Kullanıcı adı boş olamaz.");}
        this.name = name.trim();}
    public String getEmail() {
        return email;
    }
    // final yapıldı ve sadece @ yerine gerçek format kontrolü regex eklendi
    public final void setEmail(String email) {
        if (email == null || !email.trim().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException("Geçersiz e-posta adresi.");
        }
        this.email = email.trim();
    }
    // kullanıcı nesnesi doğrudan yazdırıldığında id ile birlikte düzgün görünmesi için
    @Override
    public String toString() {
        return "id: " + id + " | " + name + " | " + email;
    }
}