package taxes;

public class DebitTaxSystem extends TaxSystem {
    public static final double TAX_PERCENT = 0.06;

    @Override
    public int calcTaxFor(int debit, int credit) {
        return (int) (TAX_PERCENT * debit);
    }
}
