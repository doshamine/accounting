package taxes;

public class IncomeTaxSystem extends TaxSystem {
    public static final double TAX_PERCENT = 0.15;

    @Override
    public int calcTaxFor(int debit, int credit) {
        return (debit > credit) ?
                (int) (TAX_PERCENT * (debit - credit)) : 0;
    }
}
