public class Compra {
    private MetodoPago pago;
    private List<Articulo> articulos;

    public Compra(MetodoPago pago) {
        this.pago = pago;
    }

    public void agregarArticulo(Articulo articulo) { }
    public void removerArticulo(Articulo articulo) { }
}