import deals.Deal;
import deals.Expenditure;
import deals.Sale;
import taxes.DebitTaxSystem;
import taxes.IncomeTaxSystem;

public class Main {
    public static void main(String[] args) {
        Company company1 = new Company("Торговый Дом", new DebitTaxSystem());
        company1.shiftMoney(1000);
        company1.shiftMoney(-200);
        company1.payTaxes();

        Company company2 = new Company("Производство", new IncomeTaxSystem());
        company2.shiftMoney(2000);
        company2.shiftMoney(-500);
        company2.payTaxes();

        Company company3 = new Company("Сервис", new IncomeTaxSystem());
        company3.shiftMoney(500);
        company3.shiftMoney(-700);
        company3.payTaxes();

        System.out.println();

        Deal[] deals = new Deal[] {
                new Sale("Товары", 1000),
                new Expenditure("Материалы", 400),
                new Sale("Услуги", 700),
                new Expenditure("Офис", 300)
        };

        int income1 = company1.applyDeals(deals);
        System.out.printf(
                "Прибыль компании %s после сделок: %d руб.\n",
                company1.getTitle(), income1
        );

        int income2 = company2.applyDeals(deals);
        System.out.printf(
                "Прибыль компании %s после сделок: %d руб.\n",
                company2.getTitle(), income2
        );

        int income3 = company3.applyDeals(deals);
        System.out.printf(
                "Прибыль компании %s после сделок: %d руб.\n",
                company3.getTitle(), income3
        );
    }
}