package deals;

public class Sale extends Deal {
    protected String name;
    protected int price;

    public Sale(String name, int price) {
        super(
            String.format("Продажа %s на %d руб.", name, price),
            0, price
        );
        this.name = name;
        this.price = price;
    }
}
