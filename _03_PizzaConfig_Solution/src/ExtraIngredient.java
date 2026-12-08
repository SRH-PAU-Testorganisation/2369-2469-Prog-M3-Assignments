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

    public void setPrice(double price)
    {
        this.price = price;
    }
}
