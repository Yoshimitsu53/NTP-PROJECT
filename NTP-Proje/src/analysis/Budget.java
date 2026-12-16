
package analysis;

/*
 * Bu sınıf kullanıcının aylık bütçesini yönetir.
 * Kalan bütçeyi hesaplar ve toplam abonelik
 * harcamasının bütçeyi aşıp aşmadığını kontrol eder.
 */
public class Budget {

    // Aylık bütçe limiti. Private kullanılarak kapsülleme sağlanır.
    private double monthlyLimit;

    // Nesne oluşturulurken aylık bütçe belirlenir.
    public Budget(double monthlyLimit){
        setMonthlyLimit(monthlyLimit);
    }

    // Kullanıcının belirlediği aylık bütçeyi döndürür.
    public double getMonthlyLimit(){
        return monthlyLimit;
    }

    // Aylık bütçeyi belirlemek veya güncellemek için kullanılır.
    public void setMonthlyLimit(double monthlyLimit){

        // Negatif, tanımsız veya sonsuz bütçe değerlerini engeller.
        if(monthlyLimit < 0 || Double.isNaN(monthlyLimit) || Double.isInfinite(monthlyLimit)){

            throw new IllegalArgumentException("Butce negatif olamaz.");
        }

        this.monthlyLimit = monthlyLimit;
    }

    // Toplam abonelik harcamasını bütçeden çıkararak kalan bütçeyi hesaplar.
    // Sonuç negatifse kullanıcının bütçesi aşılmıştır.
    public double calculateRemainingBudget(double totalExpense){

        validateExpense(totalExpense);

        return monthlyLimit - totalExpense;
    }

    // Toplam harcamanın aylık bütçeyi aşıp aşmadığını kontrol eder.
    // Bütçe aşılmışsa true, aşılmamışsa false döndürür.
    public boolean isOverBudget(double totalExpense){

        validateExpense(totalExpense);

        if(totalExpense > monthlyLimit){
            return true;
        }
        else{
            return false;
        }
    }

    // Harcama değerinin geçerli olup olmadığını kontrol eder.
    // Aynı kontrolü farklı metotlarda tekrar yazmamak için oluşturulmuştur.
    private void validateExpense(double totalExpense){

        if(totalExpense < 0 || Double.isNaN(totalExpense) || Double.isInfinite(totalExpense)){

            throw new IllegalArgumentException("Gecersiz harcama degeri");
        }
    }
}
