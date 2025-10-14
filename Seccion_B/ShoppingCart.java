import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<Product> products = new ArrayList<>();
    private PriceCalculator calculator;
    private ReceiptSender receiptSender;
    // Inyección de dependencias (DIP)
    public ShoppingCart(PriceCalculator calculator, ReceiptSender receiptSender) {
        this.calculator = calculator;
        this.receiptSender = receiptSender;
    }
    public void addProduct(Product product) { products.add(product); }
    public void removeProduct(Product product) { products.remove(product); }
    public double getTotal() {
        return calculator.calculateTotal(products);
    }
    public void checkout() {
        double total = getTotal();
        receiptSender.sendReceipt(total);
    }