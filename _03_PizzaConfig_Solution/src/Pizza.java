public class Pizza
{
    private String name;
    private double price;
    private ExtraIngredient[] ingredients;

    public Pizza(String name, double price, ExtraIngredient[] ingredients)
    {
        this.name = name;
        this.price = price;
        this.ingredients = ingredients;
    }

    /// Hilfsmethode
    public int getIngredientCount()
    {
        return this.ingredients.length;
    }

    public double getTotalPrice()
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

    // ==================== Getter und Setter ====================
    public String getName()
    {
        return name;
    }

    public double getBasePrice()
    {
        return price;
    }

    public void setBasePrice(double price)
    {
        this.price = price;
    }

    public void setIngredients(ExtraIngredient[] ingredients)
    {
        this.ingredients = ingredients;
    }
}
