public class PagoPayPal extends Pago {
    private boolean loggedIn;

    @Override
    public void realizarCobro(double monto) {
        if (!loggedIn) {
            throw new PagoException("No autenticado en PayPal");
        }
        // lógica de cobro con PayPal
    }
}