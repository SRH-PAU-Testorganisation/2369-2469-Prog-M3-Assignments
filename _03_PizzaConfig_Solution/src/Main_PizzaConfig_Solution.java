public class Main_PizzaConfig_Solution
{
    public static void main(String[] args)
    {
        IO.println("--- Musterlösung von Herrn Pauls ---");

        // Mit dem Konstruktor auf der Pizza sind wir gezwungen die Extrazutaten als Erstes zu instanziieren.
        ExtraIngredient parmesan  = new ExtraIngredient("Parmesan", 1.50);
        ExtraIngredient sucuk     = new ExtraIngredient("Sucuk", 2.50);
        ExtraIngredient jalapenos = new ExtraIngredient("Jalapeños", 1.00);

        // Jetzt können wir die Pizzen mit den Extrazutaten instanziieren.
        // NEU: Hier werden die Zutatenarrays ohne Hilfvariablen direkt beim Konstruktoraufruf erstellt!
        Pizza pizzaProsciutto = new Pizza(
                "Prosciutto",
                9.00,
                // Hier wird ein Array instanziiert und ohne Variable sofort an den Pizzakonstruktor übergeben
                new ExtraIngredient[]{ parmesan, sucuk }
        );
        Pizza pizzaQuattro = new Pizza(
                "Quattro Formaggi",
                11.00,
                new ExtraIngredient[0] // keine Extrazutaten (Array mit 0 Elementen)
            );
        Pizza pizzaFrutti = new Pizza(
                "Frutti di Mare",
                12.00,
                new ExtraIngredient[0] // keine Extrazutaten (Array mit 0 Elementen)
        );

        // Alternative: diese Pizza wird mit einer Hilfsvariable instanziiert, wie Sie es gewohnt sind
        ExtraIngredient[] extraIngredientsForFunghiPizza = { jalapenos }; // Array mit nur einem Element
        Pizza pizzaFunghi = new Pizza(
                "Funghi",
                9.00,
                extraIngredientsForFunghiPizza
        );

        // Jetzt können wir die Bestellungen instanziieren.
        // Dieses Mal auch mit Hilfsvariablen für die Arrays.

        // Bestellung 1:
        // - Pizza Prosciutto 9,00€
        //     - Parmesan 1,50€
        //     - Sucuk 2,50€
        // - Pizza Quattro Formaggi 11,00€
        Pizza[] firstOrderPizzaArr = { pizzaProsciutto, pizzaQuattro };
        Order firstOrder = new Order(firstOrderPizzaArr);

        // Bestellung 2:
        // - Pizza Frutti di Mare 12,00€
        // - Pizza Funghi 9,00€
        //     - Jalapeños 1,00€
        Pizza[] secondOrderPizzaArr = { pizzaFrutti, pizzaFunghi };
        Order secondOrder = new Order(secondOrderPizzaArr);

        // Ausgabe
        IO.println("Gesamtpreis für die erste Bestellung:  " + firstOrder.getPrice());
        IO.println("Gesamtpreis für die zweite Bestellung: " + secondOrder.getPrice());

        // Zusatzaufgabe
        IO.println("\n--- Zusatzaufgabe ---");
        IO.println("Anzahl Zutaten auf der 'pizzaProsciutto':   " + pizzaProsciutto.getIngredientCount());
        pizzaProsciutto.addIngredient(jalapenos);
        IO.println("Anzahl Zutaten auf der 'pizzaProsciutto':   " + pizzaProsciutto.getIngredientCount());
        IO.println("Neuer Gesamtpreis für die erste Bestellung: " + firstOrder.getPrice());
    }
}
