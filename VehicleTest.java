// Name: Bawa Damian Ayinbila | Student ID: 22449896 | Question: Q2 (Inheritance)
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina to Legon"),
            new Taxi("GT-2345-24", 10.00, true),
            new IntercityBus("AS-3456-24", 50, 25.00, "STC"),
            new VipBus("BA-4567-24", 36, 40.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("20 km fare: GHS %.2f%n%n", vehicle.calculateFare(20));
        }
    }
}
