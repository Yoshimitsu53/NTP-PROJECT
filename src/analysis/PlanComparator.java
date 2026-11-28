package analysis;

public class PlanComparator {

    public double calculateMonthlySavings(double currentPrice, double newPrice){

        validatePrice(currentPrice);
        validatePrice(newPrice);


        return currentPrice - newPrice;
    }

    public double calculateYearlySavings(double currentPrice, double newPrice){
        double monthlySavings = calculateMonthlySavings(currentPrice, newPrice);
        return monthlySavings *12;
    }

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
    public double calculateSavingsPercentage(double currentPrice, double newPrice){

        validatePrice(currentPrice);
        validatePrice(newPrice);

        if(currentPrice == 0){
            throw new IllegalArgumentException("Mevcut fiyat sifir olamaz.");

        }

        double savings = calculateMonthlySavings(currentPrice, newPrice);
        return (savings / currentPrice) * 100;
    }

    public double calculateMonthlySavings(double currentPrice, double newPrice, boolean currentYearly, boolean newYearly){

        validatePrice(currentPrice);
        validatePrice(newPrice);
        if(currentYearly){
            currentPrice = currentPrice / 12;
        }
        if(newYearly){
            newPrice = newPrice / 12;
        }
        return calculateMonthlySavings(currentPrice, newPrice);
    }

    private void validatePrice(double price){
        if(price < 0 || Double.isNaN(price) || Double.isInfinite(price)){
            throw new IllegalArgumentException("Gecersiz fiyat degeri.");
        }
    }

}
