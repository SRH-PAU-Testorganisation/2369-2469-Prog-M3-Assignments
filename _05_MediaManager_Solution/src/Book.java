public class Book extends Media
{
    private String author;
    private String genre;
    private int pageCount;

    public Book(String title, int year, String author, String genre, int pageCount)
    {
        super(title, year);
        this.author    = author;
        this.genre     = genre;
        this.pageCount = pageCount;
    }

    @Override // Mit dem @Override sagen Sie java explizit, dass Sie eine Methode aus der Elternklasse überschreiben wollen (nicht unbedingt nötig)
    public String toString()
    {
        return "[Buch] Titel: "    + this.title
                + ", Jahr: "       + this.year
                + ", Author: "     + this.author
                + ", Genre: "      + this.genre
                + ", Seitenzahl: " + this.pageCount;
    }

    public String getAuthor()
    {
        return author;
    }

    public String getGenre()
    {
        return genre;
    }

    public int getPageCount()
    {
        return pageCount;
    }
}
