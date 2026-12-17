public class Media
{
    protected String title;
    protected int year;
    protected boolean isAvailable;

    public Media(String title, int year)
    {
        setTitle(title); // Setter, in denen Validierung enthalten ist, können auch im Konstruktor sinnvoll zum Einsatz kommen!
        this.year = year;
        this.isAvailable = true;
    }

    /// Setzt den Status auf "nicht verfügbar" bzw. "ausgeliehen" und gibt eine Erfolgsmeldung aus.
    /// Ist das Medium bereits ausgeliehen, wird eine Warnung ausgegeben und der Status bleibt auf "nicht verfügbar".
    public boolean borrow()
    {
        // Noch vorhanden?
        if (!this.isAvailable)
        {
            IO.println("Ausleihen nicht möglich: nicht verfügbar!");
            return false;
        }

        // ausleihen
        this.isAvailable = false;
        IO.println("Ausgeliehen erfolgreich.");
        return true;
    }

    /// Gibt ein Medium zurück, nachdem es mit ausgeliehen wurde.
    /// Bereits zurückgegebene Medien werden ignoriert.
    public void returnMedia()
    {
        this.isAvailable = true;
    }

    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        if (title == null || title.isEmpty())
        {
            IO.println("Der Titel darf nicht leer sein!");

            // Hier werden wir später eine bessere Lösung finden, mit Fehlerfällen umzugehen!
            System.exit(1);
        }
        this.title = title;
    }

    public int getYear()
    {
        return year;
    }

    // Ist auch ein Getter. Bei Boolean schreibt man oft "is" anstelle von "get".
    public boolean isAvailable()
    {
        return this.isAvailable;
    }

    @Override
    public String toString()
    {
        return "Titel: " + this.title
                + ", Jahr: " + this.year;
    }
}
