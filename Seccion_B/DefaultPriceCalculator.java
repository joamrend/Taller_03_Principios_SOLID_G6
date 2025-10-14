import java.util.List;

public class DefaultPriceCalculator implements PriceCalculator {
    @Override
    public double calculateTotal(List<Product> products) {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }
}
