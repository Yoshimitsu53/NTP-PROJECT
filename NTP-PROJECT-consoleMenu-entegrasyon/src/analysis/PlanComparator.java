
package analysis;

/*
 * Bu sınıf mevcut abonelik paketi ile alternatif paketi karşılaştırır.
 * Aylık ve yıllık tasarruf miktarını, tasarruf yüzdesini
 * ve yeni paketin daha avantajlı olup olmadığını hesaplar.
 */
public class PlanComparator {

    // İki paketin aylık fiyatları arasındaki farkı hesaplar.
    public double calculateMonthlySavings(double currentPrice, double newPrice){

        validatePrice(currentPrice);
        validatePrice(newPrice);

        return currentPrice - newPrice;
    }

    // Aylık tasarrufu 12 ile çarparak yıllık tasarrufu hesaplar.
    public double calculateYearlySavings(double currentPrice, double newPrice){

        double monthlySavings = calculateMonthlySavings(currentPrice, newPrice);

        return monthlySavings * 12;
    }

    // Yeni paketin mevcut paketten daha ucuz olup olmadığını kontrol eder.
    // Daha ucuzsa true, değilse false döndürür.
    public boolean isCheaper(double currentPrice, double newPrice){

        validatePrice(currentPrice);
        validatePrice(newPrice);

        if(newPrice < currentPrice){
            return true;
        }
        else{
            return false;
        }
    }

    // Mevcut pakete göre yüzde kaç tasarruf sağlanacağını hesaplar.
    public double calculateSavingsPercentage(double currentPrice, double newPrice){

        validatePrice(currentPrice);
        validatePrice(newPrice);

        // Sıfıra bölme işlemini engellemek için mevcut fiyat kontrol edilir.
        if(currentPrice == 0){
            throw new IllegalArgumentException("Mevcut fiyat sifir olamaz.");
        }

        double savings = calculateMonthlySavings(currentPrice, newPrice);

        return (savings / currentPrice) * 100;
    }

    /*
     * Aylık ve yıllık ödeme yapılan paketleri karşılaştırmak için kullanılır.
     * Aynı isimli metodun farklı parametrelerle tanımlanması
     * Method Overloading (metot aşırı yükleme) örneğidir.
     *
     * true: Yıllık ödeme
     * false: Aylık ödeme
     */
    public double calculateMonthlySavings(double currentPrice, double newPrice, boolean currentYearly, boolean newYearly){

        validatePrice(currentPrice);
        validatePrice(newPrice);

        // Mevcut paket yıllıksa fiyatı aylık tutara dönüştürür.
        if(currentYearly){
            currentPrice = currentPrice / 12;
        }

        // Yeni paket yıllıksa fiyatı aylık tutara dönüştürür.
        if(newYearly){
            newPrice = newPrice / 12;
        }

        // İki fiyat da aylık tutara dönüştürüldükten sonra tasarruf hesaplanır.
        return calculateMonthlySavings(currentPrice, newPrice);
    }

    // Negatif, tanımsız veya sonsuz fiyat değerlerini engeller.
    // Fiyat kontrolünü her metotta tekrar yazmamak için kullanılır.
    private void validatePrice(double price){

        if(price < 0 || Double.isNaN(price) || Double.isInfinite(price)){
            throw new IllegalArgumentException("Gecersiz fiyat degeri.");
        }
    }
}
