public class Main_MediaManager_Solution
{
    public static void main(String[] args)
    {
        // Bücher
        Media b_lotr = new Book("Der Herr der Ringe", 1954, "J. R. R. Tolkien", "Fantasy", 1200);
        Media b_panem = new Book("Die Tribute von Panem", 2008, "Suzanne Collins", "Dystopie / Science-Fiction", 416);
        Media b_prinz = new Book("Der kleine Prinz", 1943, "Antoine de Saint-Exupéry", "Literarisches Märchen / Fabel", 96);
        Media b_unendl = new Book("Die unendliche Geschichte", 1979, "Michael Ende", "Fantasy", 480);
        Media b_parfum = new Book("Das Parfum", 1985, "Patrick Süskind", "Historischer Roman / Kriminalroman", 320);
        Media b_desp = new Book("Design Patterns: Elements of Reusable Objekt-Oriented Software", 1994, "Gang of Four", "IT", 380);

        // Magazine
        Media m_ng = new Magazine("National Geographic", 2024, 1);
        Media m_spiegel = new Magazine("Der Spiegel", 2024, 15);
        Media m_geo = new Magazine("GEO", 2024, 6);

        // Filme
        Media f_idi = new Movie("Idiocracy", 2006, "Mike Judge", "Science-Fiction / Komödie", "Englisch");
        Media f_spir = new Movie("Chihiros Reise ins Zauberland", 2001, "Hayao Miyazaki", "Anime / Fantasy", "Japanisch");
        Media f_blade = new Movie("Blade Runner 2049", 2017, "Denis Villeneuve", "Science-Fiction / Thriller", "Englisch");
        Media f_incept = new Movie("Inception", 2010, "Christopher Nolan", "Science-Fiction / Action", "Englisch");
        Media f_pulp = new Movie("Pulp Fiction", 1994, "Quentin Tarantino", "Krimi / Thriller", "Englisch");

        // Array mit allen Medien
        Media[] mediaLib = {
            b_lotr, b_panem, b_prinz, b_unendl, b_parfum, b_desp,
            m_ng, m_spiegel, m_geo,
            f_idi, f_spir, f_blade, f_incept, f_pulp,
        };

        // Alle Medien ausgeben
        IO.println("--- Medienliste ---");
        for (int i = 0; i < mediaLib.length; i++)
        {
            IO.println(mediaLib[i].toString());
            // Tipp: .toString() ist eine besondere Methode. Sie können das .toString() deshalb weg lassen!
            //       Geht auch: IO.println(mediaLib[i]);
        }

        // Beispiel
        IO.println("\n--- Testausleihe ---");
        IO.println("Folgendes Buch soll ausgeliehen werden: " + b_desp);
        b_desp.borrow();
        b_desp.borrow();
    }
}
