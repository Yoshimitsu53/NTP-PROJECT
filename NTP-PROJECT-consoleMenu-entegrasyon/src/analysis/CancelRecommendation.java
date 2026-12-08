
package analysis;

/*
 * Bu sınıf abonelik iptal önerisi oluşturmak için kullanılır.
 * Bir abonelik iptal edildiğinde sağlanacak tasarrufu gösterir.
 * Recommendation sınıfından kalıtım (Inheritance) alır.
 */
public class CancelRecommendation extends Recommendation {

    // İptal edilmesi önerilen aboneliğin adını ve aylık fiyatını alır.
    public CancelRecommendation(String subscriptionName, double monthlyPrice){

        // super() ile üst sınıfın constructor metoduna gerekli bilgiler gönderilir.
        // Abonelik tamamen iptal edileceği için aylık fiyatın tamamı tasarruf olarak kabul edilir.
        super(subscriptionName, "Aboneligin iptal edilmesi oneriliyor.", monthlyPrice);
    }

    // Üst sınıftaki soyut metot Override edilerek önerinin türü belirlenir.
    @Override
    public String getRecommendationType(){
        return "Iptal Onerisi";
    }
}
