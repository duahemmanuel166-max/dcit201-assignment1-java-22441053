// Name: Emmanuel Duah | Student ID: 22441053 | Question: Q2 (Inheritance Test)

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.00, "Circle - Madina"),
            new Taxi("GW-4321-24", 5.00, true),
            new IntercityBus("AS-7788-24", 45, 25.00, "STC"),
            new VipBus("GT-9090-24", 36, 40.00, "VIP Jeoun", true)
        };

        double distanceKm = 20.0;

        for (Vehicle v : vehicles) {
            System.out.printf("%s | 20 km Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(distanceKm));
        }
    }
}