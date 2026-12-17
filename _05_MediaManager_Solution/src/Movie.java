public class Movie extends Media
{
    private String director;
    private String genre;
    private String language;

    public Movie(String title, int year, String director, String genre, String language)
    {
        super(title, year);
        this.director = director;
        this.genre = genre;
        this.language = language;
    }

    @Override // Mit dem @Override sagen Sie java explizit, dass Sie eine Methode aus der Elternklasse überschreiben wollen (nicht unbedingt nötig)
    public String toString()
    {
        return "[Film] Titel: " + this.title
                + ", Jahr: " + this.year
                + ", Regisseur: " + this.director
                + ", Genre: " + this.genre
                + ", Originalsprache: " + this.language;
    }

    public String getDirector()
    {
        return director;
    }

    public String getGenre()
    {
        return genre;
    }

    public String getLanguage()
    {
        return language;
    }
}
