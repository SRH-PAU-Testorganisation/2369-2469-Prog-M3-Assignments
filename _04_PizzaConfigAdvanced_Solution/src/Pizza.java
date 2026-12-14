public class Pizza extends Product
{
    private double diameter;
    private ExtraIngredient[] ingredients;

    public Pizza(String name, double price, double diameter, ExtraIngredient[] ingredients)
    {
        super(name, price);
        this.diameter = diameter;
        this.ingredients = ingredients;
    }

    /// Gibt den Preis der Pizza zurück, **inklusive** Extrazutaten.
    public double getPrice()
    {
        // Wenn kein Array vorhanden ist, dann gib nur den Basispreis zurück
        if (this.ingredients == null)
        {
            return this.price;
        }

        // Wenn ein Array vorhanden ist (auch ein leeres) dann iteriere alle Zutaten
        // und gib die Summe der Zutatenprise plus den Basispreis zurück
        double sumIngredients = 0;
        for (int i = 0; i < this.ingredients.length; i++)
        {
            // ACHTUNG: FEHLER
            sumIngredients += this.ingredients[i].getPrice();
        }
        return this.price + sumIngredients;
    }

    /// Optionale Zusatzaufgabe
    public void addIngredient(ExtraIngredient additionalIngredient)
    {
        // Ein neues Array instanziieren, dass ein Element größer ist als die aktuelle Zutatenliste
        ExtraIngredient[] newIngredientArr = new ExtraIngredient[this.ingredients.length + 1];

        // Alle aktuellen Zutaten in das neue leere Array kopieren
        for (int i = 0; i < this.ingredients.length; i++)
        {
            newIngredientArr[i] = this.ingredients[i];
        }

        // Die neue Zutat als letztes Element in der neuen größeren Zutatenliste hinzufügen
        // (der Index des letzten Elements ist immer die Anzahl der Elemente minus 1)
        newIngredientArr[newIngredientArr.length - 1] = additionalIngredient;

        // Die neue Zutatenliste im Attribut dieses Objekts speichern
        this.ingredients = newIngredientArr;
    }

    /// Gibt alle Extrazutaten mit Preis in der Konsole aus.
    /// Die Ausgabe ist **immer** um 4 Leerzeichen eingerückt.
    ///
    /// TODO: Einrückung als Parameter übergeben?
    public void printExtraIngredientList()
    {
        for (int i = 0; i < this.ingredients.length; i++)
        {
            ExtraIngredient ingr = this.ingredients[i];
            IO.println("    - " + ingr.getName() + " (" + ingr.getPrice() + " €)");
            /// TODO: Sollte eine Pizza die Extrazutaten ausgeben oder wäre es sinnvoll
            ///       eine Extrazutat "sich selbst" ausgeben zu lassen?
            ///       Bezahlt mich mein Chef dafür darüber zwei Stunden lang mit fünf
            ///       anderen Kollegen zu diskutieren?
        }
    }
}
