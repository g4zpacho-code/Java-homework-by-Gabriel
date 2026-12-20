package inheritance_homework;

public class Main3
{
    public static void main(String[] args)
    {
        Truck truck = new Truck(2, 'd');

        truck.setPassengerCount(3);
        truck.setEngineType('A');
        truck.setCapacity(5000);

        System.out.println("Passenger count: " +
                truck.getPassengerCount());

        System.out.println("Engine type: " +
                truck.getEngineType());

        System.out.println("Capacity: " +
                truck.getCapacity());
    }
}
