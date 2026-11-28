package analysis;

public abstract class Recommendation {

    private String subscriptionName;
    private String description;
    private double monthlySavings;

    public Recommendation(String subscriptionName, String description, double monthlySavings){

        setSubscriptionName(subscriptionName);
        setDescription(description);
        setMonthlySavings(monthlySavings);
    }
    public String getSubscriptionName(){
        return subscriptionName;
    }
    public String getDescription(){
        return description;
    }
    public double getMonthlySavings(){
        return monthlySavings;
    }
    public void setSubscriptionName(String subscriptionName){

        if(subscriptionName == null || subscriptionName.trim().isEmpty()){
            throw new IllegalArgumentException("Abonelik adi bos olamaz.");
        }

        this.subscriptionName = subscriptionName;
    }

    public void setDescription(String description){

        if(description == null || description.trim().isEmpty()){
            throw new IllegalArgumentException("Aciklama bos olamaz.");
        }

        this.description = description;
    }
    public void setMonthlySavings(double monthlySavings){
        if(monthlySavings < 0 || Double.isNaN(monthlySavings) || Double.isInfinite(monthlySavings)){

            throw new IllegalArgumentException("Gecersiz tasarruf degeri.");
        }

        this.monthlySavings = monthlySavings;
    }

    public double calculateYearlySavings(){
        return monthlySavings *12;
    }

    public abstract String getRecommendationType();
}
