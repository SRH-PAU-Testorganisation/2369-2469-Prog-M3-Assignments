public class Order
{
    /// Eine Bestellung besteht nur aus einer Auflistung von Pizzen
    private Pizza[] pizzas;

    public Order(Pizza[] pizzas)
    {
        this.pizzas = pizzas;
    }

    /// Gibt den Gesamtpreis dieser Bestellung zurück.
    /// Dazu gehören alle Pizzen mit ihren Extrakosten (Extrazutaten).
    public double getPrice()
    {
        double orderSum = 0;
        for (int i = 0; i < pizzas.length; i++)
        {
            // Pizzapreis auf die Summe addieren (Extrazutaten sind damit schon einkalkuliert)
            orderSum += pizzas[i].getTotalPrice();
        }
        return orderSum;
    }
}
