
package analysis;

/*
 * Bu sınıf kullanıcının tasarruf işlemlerini yönetir.
 * Abonelik iptal ve paket düşürme önerileri oluşturur.
 * Bütçeye ulaşmak için gereken tasarrufu ve öneri uygulandığında
 * oluşacak yeni aylık harcamayı hesaplar.
 */
public class SavingsAnalyzer {

    // Mevcut harcama ve bütçe bilgilerine ulaşmak için kullanılır.
    private ExpenseAnalyzer expenseAnalyzer;

    // ExpenseAnalyzer nesnesini constructor aracılığıyla alır.
    public SavingsAnalyzer(ExpenseAnalyzer expenseAnalyzer){

        // Harcama analizcisi boş ise nesne oluşturulmasını engeller.
        if(expenseAnalyzer == null){
            throw new IllegalArgumentException(
                    "Harcama analizcisi bos olamaz.");
        }

        this.expenseAnalyzer = expenseAnalyzer;
    }

    // Verilen abonelik adı ve aylık fiyat üzerinden iptal önerisi oluşturur.
    // Aboneliğin aylık ücretinin tamamı tasarruf olarak kabul edilir.
    public Recommendation createCancelRecommendation(
            String subscriptionName, double monthlyPrice){

        return new CancelRecommendation(
                subscriptionName, monthlyPrice);
    }

    // Mevcut paketten daha uygun fiyatlı bir pakete geçme önerisi oluşturur.
    // Tasarruf hesaplaması DowngradeRecommendation sınıfında yapılır.
    public Recommendation createDowngradeRecommendation(
            String subscriptionName,
            double currentPrice,
            double newPrice){

        return new DowngradeRecommendation(
                subscriptionName, currentPrice, newPrice);
    }

    /*
     * Öneri oluşturma metotlarında dönüş tipi Recommendation olmasına
     * rağmen farklı alt sınıflardan nesneler döndürülmektedir.
     * Bu yapı çok biçimlilik (Polymorphism) ilkesine örnektir.
     */

    // Kullanıcının bütçesini aşmaması için gereken tasarrufu hesaplar.
    public double calculateRequiredSavings(Budget budget){

        // Kalan bütçe ExpenseAnalyzer sınıfından alınır.
        double remaining =
                expenseAnalyzer.calculateRemainingBudget(budget);

        // Kalan bütçe negatifse bütçe aşılmış demektir.
        // Negatif değer pozitife çevrilerek gereken tasarruf bulunur.
        if(remaining < 0){
            return -remaining;
        }

        // Bütçe aşılmamışsa ek tasarruf gerekmez.
        return 0;
    }

    // Tasarruf önerisi uygulanırsa oluşacak yeni aylık harcamayı hesaplar.
    // Bu metot mevcut aboneliklerde herhangi bir değişiklik yapmaz.
    public double calculateExpenseAfterSavings(
            Recommendation recommendation){

        // Öneri nesnesinin boş olup olmadığını kontrol eder.
        if(recommendation == null){
            throw new IllegalArgumentException(
                    "Oneri bos olamaz.");
        }

        // Kullanıcının mevcut toplam aylık harcamasını alır.
        double monthlyExpense =
                expenseAnalyzer.calculateMonthlyExpense();

        // Öneri sonucunda sağlanacak aylık tasarruf miktarını alır.
        double savings = recommendation.getMonthlySavings();

        // Tasarruf miktarının toplam harcamadan fazla olmasını engeller.
        if(savings > monthlyExpense){
            throw new IllegalArgumentException(
                    "Tasarruf toplam harcamadan fazla olamaz.");
        }

        // Toplam harcamadan tasarrufu çıkararak yeni harcamayı hesaplar.
        return monthlyExpense - savings;
    }
}
