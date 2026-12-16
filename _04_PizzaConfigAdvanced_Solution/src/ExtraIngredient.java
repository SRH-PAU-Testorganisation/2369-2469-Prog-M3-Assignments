/// TODO: Sollte eine ExtraIngredient auch von Product erben?
public class ExtraIngredient
{
    private String name;
    private double price;

    public ExtraIngredient(String name, double price)
    {
        this.name = name;
        this.price = price;
    }

    // ==================== Getter und Setter ====================
    public String getName()
    {
        return name;
    }

    public double getPrice()
    {
        return price;
    }
}
