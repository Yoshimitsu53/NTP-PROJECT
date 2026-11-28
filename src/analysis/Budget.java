package analysis;


public class Budget {

    private double monthlyLimit;

    public Budget(double monthlyLimit){
        setMonthlyLimit(monthlyLimit);
    }

    public double getMonthlyLimit(){
        return monthlyLimit;
    }

    public void setMonthlyLimit(double monthlyLimit){

      if(monthlyLimit < 0 || Double.isNaN(monthlyLimit) || Double.isInfinite(monthlyLimit)){

          throw new IllegalArgumentException("Butce negatif olamaz.");
      }
        this.monthlyLimit = monthlyLimit;
    }

    public double calculateRemainingBudget(double totalExpense){
        validateExpense(totalExpense);
        return monthlyLimit - totalExpense;
    }

    public boolean isOverBudget(double totalExpense){

        validateExpense(totalExpense);

        if(totalExpense > monthlyLimit){
            return true;
        }
        else{

            return false;
        }

    }

    private void validateExpense(double totalExpense){

        if(totalExpense < 0 || Double.isNaN(totalExpense) || Double.isInfinite(totalExpense)){

            throw new IllegalArgumentException("Gecersiz harcama degeri");
        }
    }

}
