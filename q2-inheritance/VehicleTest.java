public class VehicleTest {
    public static void main(String[] args) {
        Trotro trotro = new Trotro("GR12347", 16, 300, "Madina");

        Taxi taxi = new Taxi("GA1467", 20, true);

        IntercityBus intercityBus = new IntercityBus("AD 236788", 81, 100, "STC");

        VipBus vipBus = new VipBus("BA 3671", 90, 120, "VIP", true);

        Vehicle[] vehicles = {
            trotro,
            taxi,
            intercityBus,
            vipBus
        };

        // Display vehicle details and fares
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.println("Fare for 20 km: GHS " + vehicle.calculateFare(20));
            System.out.println("--------------------------------");
        }
    }
}