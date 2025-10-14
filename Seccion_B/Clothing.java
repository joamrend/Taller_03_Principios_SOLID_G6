public class Clothing extends Product {
    public Clothing(String name, double price) { super(name, price); }
    @Override public double calculateIVA() { return price * 0.12; }
}