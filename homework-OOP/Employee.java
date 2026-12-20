package system_desing;

public class Employee
{
    private String name;
    private double salary;

    public Employee(String name, double salary)
    {
        this.name = name;
        this.salary = salary;
    }

    public Employee(String name)
    {
        this(name, 0);
    }

    public void printInfo()
    {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}
