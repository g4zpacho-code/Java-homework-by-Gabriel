package inheritance_homework;

public class Truck extends Car
{
    private int capacity;

    public Truck(int passengerCount, char engineType)
    {
        super(passengerCount, engineType);

        capacity = 0;
    }

    public int getCapacity()
    {
        return capacity;
    }

    public void setCapacity(int capacity)
    {
        if (capacity < 0)
        {
            throw new IllegalArgumentException(
                    "Capacity cannot be negative"
            );
        }

        this.capacity = capacity;
    }
}
