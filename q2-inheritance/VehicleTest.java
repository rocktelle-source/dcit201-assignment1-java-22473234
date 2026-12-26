// Name: Chantelle Rockson | Student ID: 22473234 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 5.0, "Circle - Madina"),
            new Taxi("GW-4321-24", 8.0, true),
            new IntercityBus("GT-8821-23", 45, 25.0, "STC"),
            new VipBus("GE-9012-25", 35, 35.0, "VIP Jeoun", true)
        };

        double distanceKm = 20.0;
        for (Vehicle v : fleet) {
            System.out.printf("%s | 20km Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(distanceKm));
        }
    }
}