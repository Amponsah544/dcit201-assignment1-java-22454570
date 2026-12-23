public class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String registrationNumber, double baseFare,boolean airConditioned){
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km){
        double fare;
        if (airConditioned){
            fare = super.calculateFare(km) * 1.20;
        }else{
            fare = super.calculateFare(km);
        }
        return fare;
    }

    @Override 
    public String getDetails(){
       return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
    
}
