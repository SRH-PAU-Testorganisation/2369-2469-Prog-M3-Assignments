# Pizza-Konfigurator

## Aufgabe 1: Klassen

Erstellen Sie Klassen die folgendes abbilden können:

- Eine Zutat (`Ingredient`) hat einen Namen und einen Preis (Aufpreis).
- Eine Pizza hat einen Namen, besteht aus Zutaten und hat einen Basispreis.
- Eine Bestellung (`Order`) besteht aus mehreren Pizzen.

Die Attribute der Klassen sollen alle `private` sein.

Um eine Pizza mit _mehreren_ Zutaten und eine Order mit _mehreren_ Pizzen
darzustellen, verwenden Sie als Attribute Arrays, die als Datentyp die jeweilige
Klasse nutzt (z. B. `private Ingredient[] ingredients`).

Schreiben Sie `get`-ter für Ihre Attribute und `set`-ter nach eigenem Ermessen.

## Aufgabe 2: Objekte und Konstruktoren

Ergänzen Sie sinnvolle Konstruktoren für Ihre Klassen. Stellen Sie sich z. B.
folgende Fragen:
- In welcher Reihenfolge werden die Objekte instanziiert? Zutaten zuerst oder Bestellungen? Oder doch die Pizzen?
- In welcher Klasse (Datei) werden welche Objekte instanziiert?
- Welche Parameter sind z. B. sinnvoll für die Pizza? Übergibt man ein Array `Ingredients[]`
  als Parameter an den Pizzakonstruktor? Oder hat die Pizza vielleicht eine Methode
  `addIngredient(...)`/`setIngredients(...)` die man nach der Instanziierung auf dem Objekt aufrufen kann?
  (Denken Sie daran, dass Sie Arrays nicht nachträglich vergrößern können.)

Ziel ist es, dass Sie in der `Main_PizzaConfig` mindestens zwei Bestellungen instanziieren mit
jeweils mindestens zwei Pizzen von denen mindestens eine Pizza zusätzliche Zutaten hat. Beispiel:
- **Bestellung 1**
    - Pizza Prosciutto 9,00€
      - Parmesan 1,50€
      - Sucuk 2,50€
  - Pizza Quattro Formaggi 11,00€
- **Bestellung 2**
  - Pizza Frutti di Mare 12,00€
  - Pizza Funghi 9,00€
      - Jalapeños 1,00€

Das Programm soll nur kompilieren. Es sind erstmal noch keine Ausgaben nötig (aber hilfreich).

Programmieren Sie **nicht alles auf einmal.** Tasten Sie sich an die fertigen Bestellungen Schritt für Schritt heran.

> **Tipp:** Auch ohne Ausgabe können Sie sich mit dem Debugger Ihre objekte anschauen.

> **Denken Sie auch über folgende Situation nach:**
> 
> Wenn ich zwei Pizzen mit extra Rucola bestelle, wird der Rucola einmal instanziiert und beiden Pizzen zugewiesen
> oder werden zwei Rucola-Instanzen erzeugt und der jeweiligen Pizza zugeordnet? Gibt es hier eine richtige Antwort
> und was könnten Vor- und Nachteile sein?

## Aufgabe 3: Ausgabe

Geben Sie den Gesamtpreis für eine Ihrer Bestellungen aus.

Die "Zuständigkeit" für die **Berechnung des Gesamtpreises** und
für die **Ausgabe auf der Konsole** soll auf unterschiedliche Klasse aufgeteilt werden:

- Platzieren Sie die Logik für die Preisberechnung **nicht** in der `Main_PizzaConfig`.
  Definieren Sie eine Methode `calcTotalPrice()` in Ihrer `Order`-Klasse.
- Erzeugen Sie auch **keine** Konsolenausgaben mit `IO.println()` außerhalb der `Main_PizzaConfig`.

Wäre es sinnvoll, die Berechnung noch weiter auf mehrere Klassen aufzuteilen?
Rechnet eine `Order` die Basispreise der Pizzen und der Zutaten zusammen oder
könnte eine Pizza seine Zutaten selbst summieren? Was fänden Sie sinnvoll?

## Aufgabe 4 (optional): Zutat _nachträglich_ hinzufügen

Ein Array lässt sich zwar nachträglich nicht mehr vergrößern aber Sie können ein neues,
größeres Array instanziieren und die schon vorhandenen Zutaten einzeln in das neue Array übertragen.
Implementieren Sie folgende Methode, die es ermöglicht das Zutatenarray mit neuen Zutaten
zu "vergrößern."

Hier die Methodensignatur: `public void addIngredient(Ingredient ingr)`
