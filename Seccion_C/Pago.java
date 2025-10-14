public abstract class Pago implements MetodoPago {
    public abstract void realizarCobro(double monto);
    public void calcularImpuestosFactura() { }
    public void generarFactura() { }
}