package inheritance_homework;

public class SubClass extends SuperClass
{
    String message = "Hello SubClass class";

    public void showMessages()
    {
        System.out.println(super.message);

        System.out.println(this.message);
    }
}
