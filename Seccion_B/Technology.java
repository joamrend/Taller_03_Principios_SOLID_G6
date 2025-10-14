public class Technology extends Product {
    public Technology(String name, double price) { super(name, price); }
    @Override public double calculateIVA() { return price * 0.15; }
}