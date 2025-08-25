package deals;

public class Expenditure extends Deal {
    protected String name;
    protected int price;

    public Expenditure(String name, int price) {
        super(
            String.format("Покупка %s на %d руб.", name, price),
            price, 0
        );
        this.name = name;
        this.price = price;
    }
}
