public class Order
{
    /// Eine Bestellung besteht nur aus einer Auflistung von Produkten
    private Product[] products;

    public Order(Product[] products)
    {
        this.products = products;
    }

    /// Gibt den Gesamtpreis dieser Bestellung zurück.
    /// Dazu gehören alle Produkte mit ihren Extrakosten (Extrazutaten).
    public double getPrice()
    {
        double orderSum = 0;
        for (int i = 0; i < products.length; i++)
        {
            // Produktpreis auf die Summe addieren (Extrazutaten etc. sind damit schon einkalkuliert)
            orderSum += products[i].getPrice();
        }
        return orderSum;
    }

    /// Gibt eine Auflistung der Produkte mit Preisen in der Konsole aus.
    /// Für Pizzen werden zusätzlich noch die Extrazutaten mit aufgelistet!
    /// Der Gesamtpreis wird als Letztes mit ausgegeben.
    public void printOrderContent()
    {
        for (int i = 0; i < products.length; i++)
        {
            // Produktnamen und Preis ausgeben (Getränke UND Pizzen haben einen Namen und einen Preis)
            Product product = products[i];
            IO.println("- " + product.name + " (" + product.getPrice() + " €)");

            // Handelt es sich um eine Pizza, dessen Extrazutaten wir ausgeben können?
            if (product instanceof Pizza)
            {
                // Dieses Produkt ist eine Pizza, also können wir das Produkt jetzt konvertieren!
                Pizza pizza = (Pizza)product; // <-- Explizite Konvertierung / Type Casting

                // Auf Getränken gibt es diese Methode nicht, daher können wir sie auch nicht
                // auf einem Produkt aufrufen. Nach der Konvertierung von einem Produkt zu einer Pizza
                // bekommen wir aber Zugriff auf diese Methode!
                pizza.printExtraIngredientList();
            }
        }

        IO.println("Gesamtpreis: " + this.getPrice() + " €");
    }
}
