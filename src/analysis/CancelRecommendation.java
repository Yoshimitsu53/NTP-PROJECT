package analysis;

public class CancelRecommendation extends Recommendation {

    public CancelRecommendation(String subscriptionName, double monthlyPrice){

        super(subscriptionName, "Aboneligin iptal edilmesi oneriliyor.", monthlyPrice);
    }

    @Override
    public String getRecommendationType(){
        return "Iptal Onerisi";
    }
}
