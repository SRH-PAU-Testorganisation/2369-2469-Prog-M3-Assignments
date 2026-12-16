```mermaid
classDiagram
class Product {
    #name : String
    #price : double
}
class Pizza {
    -diameter : double
    +getPrice() double
    +addIngredient(additionalIngredient: ExtraIngredient) void
    +printExtraIngredientList() void
}
class Drink {
    -hasCaffeine : boolean
}
class ExtraIngredient {
    -name : String
    -price : double
}
class Order {
    +getPrice() double
    +printOrderContent() void
}

Product <|-- Pizza
Product <|-- Drink
Pizza o-- ExtraIngredient
Order o-- Product
```