package inheritance_homework;

public class Car
{
    private int passengerCount;
    private char engineType;

    public Car(int passengerCount, char engineType)
    {
        setPassengerCount(passengerCount);
        setEngineType(engineType);
    }

    public int getPassengerCount()
    {
        return passengerCount;
    }

    public void setPassengerCount(int passengerCount)
    {
        if (passengerCount < 2)
        {
            throw new IllegalArgumentException(
                    "Passenger count cannot be less than 2"
            );
        }

        this.passengerCount = passengerCount;
    }

    public char getEngineType()
    {
        return engineType;
    }

    public void setEngineType(char engineType)
    {
        if (!Character.isLetter(engineType) ||
                engineType > 'z' && engineType < 'A' ||
                engineType < 'A' && engineType > 'z')
        {
            throw new IllegalArgumentException(
                    "Engine type must be one English letter"
            );
        }

        this.engineType = engineType;
    }
}
