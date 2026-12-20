package system_desing;

public class Main3
{
    public static void main(String[] args)
    {
        Book book1 = new Book("Clean Code", "Robert Martin", 35.5);
        Book book2 = new Book("Effective Java", "Joshua Bloch", 40.0);
        Book book3 = new Book("The Pragmatic Programmer", "Andrew Hunt", 32.0);
        Book book4 = new Book("Head First Java", "Kathy Sierra", 28.0);
        Book book5 = new Book("Java: The Complete Reference", "Herbert Schildt", 45.0);

        Library library1 = new Library("National Library");
        Library library2 = new Library("University Library");

        library1.addBook(book1);
        library1.addBook(book2);
        library1.addBook(book3);

        library2.addBook(book3);
        library2.addBook(book4);
        library2.addBook(book5);

        library1.showBooks();
        library2.showBooks();
    }
}
