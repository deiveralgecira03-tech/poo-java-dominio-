package ejercicio04_integracion;

public class ProductoDigital extends Producto {

    private String urlDescarga;
    private final double CANON_DIGITAL = 0.05; // 5% de canon

    public ProductoDigital(String nombre, double precioBase, String sku, String urlDescarga) {
        super(nombre, precioBase, sku);
        this.urlDescarga = urlDescarga;
    }

    // Implementación OBLIGATORIA: El precio final incluye canon digital
    @Override
    public double calcularPrecioConImpuestos() {
        return this.precioBase * (1 + CANON_DIGITAL);
    }
}