public class Magazine extends Media
{
    private int edition;

    public Magazine(String title, int year, int edition)
    {
        super(title, year);
        this.edition = edition;
    }

    @Override // Mit dem @Override sagen Sie java explizit, dass Sie eine Methode aus der Elternklasse überschreiben wollen (nicht unbedingt nötig)
    public String toString()
    {
        return "[Magazin] Titel: " + this.title
                + ", Jahr: " + this.year
                + ", Edition: " + this.edition;
    }

    public int getEdition()
    {
        return edition;
    }
}
