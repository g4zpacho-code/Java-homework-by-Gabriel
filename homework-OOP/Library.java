package system_desing;

public class Library
{
    protected String libraryName;

    private Book[] books;
    private int bookCount;

    public Library(String libraryName)
    {
        this.libraryName = libraryName;
        books = new Book[3];
        bookCount = 0;
    }

    public void addBook(Book book)
    {
        if (bookCount < books.length)
        {
            books[bookCount] = book;
            bookCount++;
        }
        else
        {
            System.out.println("Library is full!");
        }
    }

    void showBooks()
    {
        System.out.println("\nLibrary: " + libraryName);

        for (int i = 0; i < bookCount; i++)
        {
            books[i].printInfo();
            System.out.println();
        }
    }
}
