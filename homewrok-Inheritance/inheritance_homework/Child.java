package inheritance_homework;

public class Child extends Parent
{
    @Override
    public void showMessage()
    {
        super.showMessage();

        System.out.println("Hello Child class");
    }
}
