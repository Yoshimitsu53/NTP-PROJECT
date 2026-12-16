
package analysis;

/*
 * Bu sınıf mevcut aboneliğin daha uygun fiyatlı bir pakete
 * geçirilmesi durumunda sağlanacak tasarrufu hesaplar.
 * Recommendation sınıfından kalıtım (Inheritance) alır.
 */
public class DowngradeRecommendation extends Recommendation {

    // Abonelik adını, mevcut aylık fiyatı ve yeni aylık fiyatı alır.
    public DowngradeRecommendation(String subscriptionName,
                                   double currentPrice,
                                   double newPrice){

        // Hesaplanan tasarruf miktarı ve öneri bilgileri
        // super() ile üst sınıfın constructor metoduna gönderilir.
        super(subscriptionName,
                "Daha uygun fiyatli pakete gecilmesi oneriliyor.",
                calculateSavings(currentPrice, newPrice));
    }

    /*
     * Mevcut paket ile yeni paket arasındaki tasarrufu hesaplar.
     * Private olduğu için yalnızca bu sınıf içerisinde kullanılabilir.
     * Static tanımlandığı için nesne oluşturulmadan çağrılabilir.
     * Böylece super() içerisinde kullanılabilir.
     */
    private static double calculateSavings(double currentPrice,
                                           double newPrice){

        // Paket karşılaştırma işlemleri için PlanComparator kullanılır.
        PlanComparator comparator = new PlanComparator();

        // Yeni paket daha ucuz değilse öneri oluşturulması engellenir.
        // Fiyatların eşit veya yeni paketin daha pahalı olması durumunda hata fırlatılır.
        if(!comparator.isCheaper(currentPrice, newPrice)){
            throw new IllegalArgumentException(
                    "Yeni paket daha ucuz olmalidir.");
        }

        // İki paket arasındaki aylık fiyat farkı tasarruf olarak döndürülür.
        return comparator.calculateMonthlySavings(currentPrice, newPrice);
    }

    // Üst sınıftaki soyut metot Override edilerek önerinin türü belirlenir.
    @Override
    public String getRecommendationType(){
        return "Paket Dusurme Onerisi";
    }
}
