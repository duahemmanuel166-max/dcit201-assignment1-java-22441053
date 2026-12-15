// Name: Emmanuel Duah | Student ID: 22441053 | Question: Q2 (Inheritance)

public class Taxi extends Vehicle {
    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km);
        if (airConditioned) {
            fare *= 1.20;
        }
        return fare;
    }

    @Override
    public String getDetails() {
        String acStatus = airConditioned ? "Yes" : "No";
        return super.getDetails() + String.format(" | A/C: %s", acStatus);
    }
}