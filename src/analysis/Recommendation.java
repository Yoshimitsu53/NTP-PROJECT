
package analysis;

/*
 * Bu sınıf tasarruf önerilerinin ortak özelliklerini içerir.
 * İptal ve paket düşürme önerileri bu sınıftan türetilir.
 * Abstract olarak tanımlandığı için doğrudan nesnesi oluşturulamaz.
 * Bu yapı soyutlama (Abstraction) ilkesine örnektir.
 */
public abstract class Recommendation {

    // Önerinin ait olduğu abonelik, açıklaması ve aylık tasarruf miktarı.
    // Değişkenler private tanımlanarak kapsülleme sağlanır.
    private String subscriptionName;
    private String description;
    private double monthlySavings;

    // Öneri oluşturulurken gerekli bilgiler alınır.
    // Setter metotları kullanılarak bilgilerin geçerliliği kontrol edilir.
    public Recommendation(String subscriptionName, String description, double monthlySavings){

        setSubscriptionName(subscriptionName);
        setDescription(description);
        setMonthlySavings(monthlySavings);
    }

    // Önerinin hangi aboneliğe ait olduğunu döndürür.
    public String getSubscriptionName(){
        return subscriptionName;
    }

    // Tasarruf önerisinin açıklamasını döndürür.
    public String getDescription(){
        return description;
    }

    // Öneri uygulanırsa sağlanacak aylık tasarrufu döndürür.
    public double getMonthlySavings(){
        return monthlySavings;
    }

    // Abonelik adını belirlemek veya güncellemek için kullanılır.
    public void setSubscriptionName(String subscriptionName){

        // Abonelik adının boş veya sadece boşluklardan oluşmasını engeller.
        if(subscriptionName == null || subscriptionName.trim().isEmpty()){
            throw new IllegalArgumentException("Abonelik adi bos olamaz.");
        }

        this.subscriptionName = subscriptionName;
    }

    // Önerinin açıklamasını belirlemek veya güncellemek için kullanılır.
    public void setDescription(String description){

        // Açıklamanın boş bırakılmasını engeller.
        if(description == null || description.trim().isEmpty()){
            throw new IllegalArgumentException("Aciklama bos olamaz.");
        }

        this.description = description;
    }

    // Öneri sonucunda sağlanacak aylık tasarruf miktarını belirler.
    public void setMonthlySavings(double monthlySavings){

        // Negatif, tanımsız veya sonsuz tasarruf değerlerini engeller.
        if(monthlySavings < 0 || Double.isNaN(monthlySavings) || Double.isInfinite(monthlySavings)){

            throw new IllegalArgumentException("Gecersiz tasarruf degeri.");
        }

        this.monthlySavings = monthlySavings;
    }

    // Aylık tasarrufu 12 ile çarparak yıllık tasarrufu hesaplar.
    public double calculateYearlySavings(){
        return monthlySavings * 12;
    }

    /*
     * Önerinin türünü belirleyen soyut metottur.
     * CancelRecommendation ve DowngradeRecommendation sınıfları
     * bu metodu Override ederek kendi öneri türlerini belirler.
     * Böylece her öneri türü kendi davranışını gösterebilir.
     */
    public abstract String getRecommendationType();
}
