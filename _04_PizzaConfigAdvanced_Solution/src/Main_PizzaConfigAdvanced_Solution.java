public class Main_PizzaConfigAdvanced_Solution
{
    public static void main(String[] args)
    {
        IO.println("=============== Pizzakonfigurator mit Getränken (Beispiel) ===============");

        // Mit dem Konstruktor auf der Pizza sind wir gezwungen die Extrazutaten vor den Pizzen zu instanziieren
        ExtraIngredient parmesan  = new ExtraIngredient("Parmesan", 1.50);
        ExtraIngredient sucuk     = new ExtraIngredient("Sucuk", 2.50);
        ExtraIngredient jalapenos = new ExtraIngredient("Jalapeños", 1.00);

        // Jetzt können wir die Pizzen mit den Extrazutaten instanziieren.
        // NEU: Hier werden die Zutatenarrays ohne Hilfvariablen direkt beim Konstruktoraufruf erstellt!
        Pizza pizzaProsciutto = new Pizza(
                "Prosciutto",
                9.00,
                28.0,
                // Hier wird ein Array instanziiert und ohne Variable sofort an den Pizzakonstruktor übergeben
                new ExtraIngredient[]{ parmesan, sucuk }
        );
        Pizza pizzaQuattro = new Pizza(
                "Quattro Formaggi",
                11.00,
                22.0,
                new ExtraIngredient[0] // keine Extrazutaten (Array mit 0 Elementen)
            );
        Pizza pizzaFrutti = new Pizza(
                "Frutti di Mare",
                12.00,
                16.0,
                new ExtraIngredient[0] // keine Extrazutaten (Array mit 0 Elementen)
        );

        // Alternative: diese Pizza wird mit einer Hilfsvariable instanziiert, wie Sie es gewohnt sind
        ExtraIngredient[] extraIngredientsForFunghiPizza = { jalapenos }; // Array mit nur einem Element
        Pizza pizzaFunghi = new Pizza(
                "Funghi",
                9.00,
                60.0,
                extraIngredientsForFunghiPizza
        );

        // =================================== Neue Getränke Logik ====================================
        // Jetzt können wir die Bestellungen instanziieren.
        // Dieses Mal auch mit Hilfsvariablen für die Arrays.
        Drink water   = new Drink("Wasser still", 1.75, false);
        Drink coke    = new Drink("Coca Cola", 2.00, true);
        Drink monster = new Drink("Monster Energy™️ Original", 2.50, true);

        // Bestellung 1 (Pizzen und Getränke in einem Array!)
        Product[] firstOrderPizzaArr = { pizzaProsciutto, pizzaQuattro, coke, water };
        Order firstOrder = new Order(firstOrderPizzaArr);

        // Bestellung 2
        Product[] secondOrderPizzaArr = { pizzaFrutti, pizzaFunghi, monster, monster };
        Order secondOrder = new Order(secondOrderPizzaArr);
        // ============================================================================================

        // Ausgabe
        IO.println("--- Bestellung 1 ---");
        firstOrder.printOrderContent(); // Diese Methode ruft println selbst auf und gibt nichts zurück

        IO.println("\n--- Bestellung 1 mit extra Jalapenos auf der Prosciutto ---");
        pizzaProsciutto.addIngredient(jalapenos); // Zusatzaufgabe
        firstOrder.printOrderContent();

        IO.println("\n--- Bestellung 2 ---");
        secondOrder.printOrderContent();

        // TODO: Aktuell wird der Basispreis der Pizzen nicht dargestellt, sondern der Pries inklusive
        //       Extrazutaten. Das ist in der Rechnung für einen Kunden vielleicht verwirrend.
        //       Wie lässt sich diese Ausgabe verbessern? Wäre eine Unterscheidung zwischen
        //       Basispreis und Gesamtpreis nur für die Pizza sinnvoll oder für alle Produkte?
    }
}
