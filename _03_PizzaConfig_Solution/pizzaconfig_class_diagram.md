# Klassendiagram: Pizzakonfigurator (simpel)
Klassendiagramm **mit** Konstruktoren, Gettern und Settern.

```mermaid
classDiagram
class Pizza {
    -name : String
    -price : double
    
    +Pizza(name: String, price: double, extraIngr: ExtraIngredient[])
    
    +getIngredientCount() int
    +getTotalPrice() double
    +addIngredient(additionalIngredient : ExtraIngredient) void
    
    +getName() String
    +getBasePrice() double
    +setBasePrice(price: double) void
    +setIngredients(ingredients : ExtraIngredient[]) void
}
class ExtraIngredient {
    -name : String
    -price : double
    
    +ExtraIngredient(name: String, price: double)
    
    +getName() String
    +getPrice() double
    +setPrice(price: double) void
}
class Order {
    +Order(pizzas: Pizza[])
    +getPrice() double
}

Order o-- Pizza
Pizza o-- ExtraIngredient
```