// Name: Sarpong Ernestina
// Student ID: 22451011
// Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.0, "Madina - Circle"),
            new Taxi("GT-5678-23", 10.0, true),
            new IntercityBus("AS-4321-22", 45, 20.0, "STC"),
            new VipBus("GW-8765-25", 30, 20.0, "VIP", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.println("Fare for 20 km: GHS " + String.format("%.2f", v.calculateFare(20)));
        }
    }
}
