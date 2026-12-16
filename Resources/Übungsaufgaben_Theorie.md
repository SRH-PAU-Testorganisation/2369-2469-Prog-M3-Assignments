# Theorie-Übungsaufgaben

Nehmen Sie sich Stift und Papier zur Hand und bearbeiten Sie folgende Aufgaben.

### 1. Objektorientierte Programmierung

Ein Unternehmen entwickelt eine Software zur Verwaltung seiner Mitarbeiter.

Erklären Sie den Unterschied zwischen einer Klasse und einem Objekt. Veranschaulichen Sie Ihre Erklärung anhand des Beispiels eines Mitarbeiters.

### 2. Analyse eines Java-Programms

Betrachten Sie den folgenden Code und beantworten Sie die anschließenden Fragen.

```
public class Product {

    private String productName;              ┐ A
    private double price;                    ┘ 
                                             
    public Product() {                       ┐ 
        productName = "unnamed";             │ B
        price = 0.0;                         ┘
    }                                        
                                             
    public double getPrice() {               ┐ 
        return price;                        │
    }                                        │
                                             │ C
    public void setPrice(double price) {     │
        this.price = price;                  │
    }                                        ┘
}
```

Nennen Sie passende Fachbegriffe für die drei Abschnitte im Code (A, B und C).

### 3. UML-Klassendiagramm

Ein Unternehmen möchte eine Software zur Verwaltung seiner Kunden entwickeln.

Das folgende UML-Klassendiagramm beschreibt die Klasse `Customer`.

```mermaid
classDiagram
class Customer {
    - customerNumber: int
    - firstName: String
    - email: String

    + Customer(customerNumber: int, firstName: String, email: String)
    + getEmail() String
    + setEmail(email: String) void
    + getCustomerNumber() int
}
```

**a)** Implementieren Sie die Klasse `Customer` entsprechend dem UML-Klassendiagramm in Java.

**b)** Ergänzen Sie einen zweiten Konstruktor, der nur die Parameter `firstName` und `email` entgegennimmt. Die Kundennummer soll automatisch den Wert `1000` erhalten.

### 4. Verständnisfragen zur Datenkapselung

Ein Entwickler hat folgende Klasse erstellt:

```
public class BankAccount {

    public double balance;

    public void deposit(double amount) {
        balance = balance + amount;
    }
}
```

**a)** Erklären Sie, welches Problem bei der aktuellen Implementierung hinsichtlich der Datenkapselung besteht.

**b)** Welche Änderung am Zugriffsmodifikator des Attributs würden Sie vornehmen? Begründen Sie Ihre Entscheidung.

**c)** Nennen Sie eine Möglichkeit, wie verhindert werden kann, dass ein negativer Betrag eingezahlt wird.

### 5. Vererbung und Überladung

Betrachten Sie die folgenden Klassen:

```
public class Person {
    private String name;
    public Person(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void introduce() {
        System.out.println("My name is " + name);
    }
}
```

```
public class Student extends Person {
    public Student(String name) {
        super(name);
    }
    public void introduce() {
        System.out.println("I am a student: " + getName());
    }
    public void study(String subject) {
        System.out.println("I study " + subject);
    }
    public void study(int hours) {
        System.out.println("I study for " + hours + " hours");
    }
}
```

**a)** Welche Klasse ist die Elternklasse und welche die Unterklasse?

**b)** Erklären Sie, warum im Konstruktor der Klasse `Student` das Schlüsselwort `super` verwendet wird.

**c)** Handelt es sich bei den beiden Methoden `study()` um Überladung oder Überschreibung? Begründen Sie Ihre Antwort.

### 6. Fehleranalyse

Ein Entwickler hat folgende Klasse geschrieben:

```
public class Laptop {

    private String brand;
    private int ram;

    public Laptop(String brand, int ram) {
        brand = brand;
        ram = ram;
    }

    public void setRam(int ram) {
    
        this.ram = ram;
        
    }

    public String getBrand() {
        return brand;
    }
}
```

**a)** Im Konstruktor befinden sich zwei Fehler bzw. Probleme bei den Zuweisungen. Erklären Sie diese und korrigieren Sie den Konstruktor.

**b)** Ergänzen Sie den Setter für `ram` um eine Validierung. Der Arbeitsspeicher darf nicht kleiner als 1 sein.

**c)** Warum sind die Attribute `private` deklariert?

### 7. Codeverständnis

Gegeben sind folgende Klassen:

```
public class Machine {
    public void start() {
        IO.println("Machine started");
    }
}
```

```
public class Printer extends Machine {
    public void start() {
        IO.println("Printer started");
    }
}
```

Betrachten Sie die Main-Methode:

```
public class Main {
    public static void main(String[] args) {
        Machine m1 = new Machine();
        Machine m2 = new Printer();
        Printer p1 = new Printer();
        m1.start();
        m2.start();
        p1.start();
    }
}
```

**a)** Geben Sie die drei Konsolenausgaben in der richtigen Reihenfolge an.

**b)** Erklären Sie, warum die Variable `m2` trotz ihres Datentyps `Machine` die überschreibende Methode der Klasse `Printer` ausführt.
