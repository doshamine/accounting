import deals.Deal;
import taxes.TaxSystem;

public class Company {
    private String title;
    private int debit;
    private int credit;
    private TaxSystem taxSystem;

    public Company(String title, TaxSystem taxSystem) {
        this.title = title;
        this.taxSystem = taxSystem;
    }

    public String getTitle() {
        return title;
    }

    public void setTaxSystem(TaxSystem taxSystem) {
        this.taxSystem = taxSystem;
    }

    public void shiftMoney(int amount) {
        if (amount > 0) {
            this.debit += amount;
        } else if (amount < 0) {
            this.credit += Math.abs(amount);
        }
    }

    public void payTaxes() {
        int tax = taxSystem.calcTaxFor(this.debit, this.credit);
        System.out.printf(
                "Компания %s уплатила налог в размере: %d руб.\n",
                this.title, tax
        );
        this.debit = 0;
        this.credit = 0;
    }

    public int applyDeals(Deal[] deals) {
        for (Deal deal : deals) {
            this.debit += deal.getDebitChange();
            this.credit += deal.getCreditChange();
        }

        int income = this.debit - this.credit;
        payTaxes();
        return income;
    }
}
