public class Drink extends Product
{
    private boolean hasCaffeine;

    public Drink(String name, double price, boolean hasCaffeine)
    {
        super(name, price);
        this.hasCaffeine = hasCaffeine;
    }
}
