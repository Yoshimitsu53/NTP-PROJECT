
package analysis;

// Abonelik yönetimi modülündeki SubscriptionService sınıfını kullanabilmek için eklenir.
import subscription.SubscriptionService;

/*
 * Bu sınıf kullanıcının toplam abonelik harcamalarını analiz eder.
 * Aylık ve yıllık harcamayı hesaplar, kalan bütçeyi belirler
 * ve bütçenin aşılıp aşılmadığını kontrol eder.
 * SubscriptionService ve Budget sınıflarıyla birlikte çalışır.
 */
public class ExpenseAnalyzer {

    // Abonelik bilgilerine ve toplam harcamaya ulaşmak için kullanılır.
    private SubscriptionService subscriptionService;

    // Mevcut abonelik servisini constructor aracılığıyla alır.
    public ExpenseAnalyzer(SubscriptionService subscriptionService){

        // Abonelik servisi boş ise nesne oluşturulmasını engeller.
        if(subscriptionService == null){
            throw new IllegalArgumentException(
                    "Abonelik servisi bos olamaz.");
        }

        this.subscriptionService = subscriptionService;
    }

    // SubscriptionService sınıfındaki toplam maliyet metodunu kullanır.
    // Şimdilik bütün abonelik fiyatları aylık olarak kabul edilmektedir.
    public double calculateMonthlyExpense(){
        return subscriptionService.calculateTotalCost();
    }

    // Aylık toplam harcamayı 12 ile çarparak yıllık harcamayı hesaplar.
    public double calculateYearlyExpense(){
        return calculateMonthlyExpense() * 12;
    }

    // Toplam aylık harcamadan sonra kullanıcının kalan bütçesini hesaplar.
    public double calculateRemainingBudget(Budget budget){

        validateBudget(budget);

        // Hesaplama işlemi Budget sınıfındaki mevcut metot ile yapılır.
        return budget.calculateRemainingBudget(
                calculateMonthlyExpense());
    }

    // Kullanıcının toplam aylık harcamasının bütçeyi aşıp aşmadığını kontrol eder.
    // Bütçe aşılmışsa true, aşılmamışsa false döndürür.
    public boolean isOverBudget(Budget budget){

        validateBudget(budget);

        return budget.isOverBudget(
                calculateMonthlyExpense());
    }

    // Bütçe nesnesinin boş olup olmadığını kontrol eder.
    // Aynı kontrolü farklı metotlarda tekrar yazmamak için oluşturulmuştur.
    private void validateBudget(Budget budget){

        if(budget == null){
            throw new IllegalArgumentException(
                    "Butce bos olamaz.");
        }
    }
}
