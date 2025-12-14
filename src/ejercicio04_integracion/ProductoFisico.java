package ejercicio04_integracion;

public class ProductoFisico extends Producto {

    private double pesoKg;
    private final double IVA = 0.19; // 19% de IVA

    public ProductoFisico(String nombre, double precioBase, String sku, double pesoKg) {
        super(nombre, precioBase, sku);
        this.pesoKg = pesoKg;
    }

    // Implementación OBLIGATORIA: El precio final incluye IVA
    @Override
    public double calcularPrecioConImpuestos() {
        return this.precioBase * (1 + IVA);
    }

    // Método único para esta subclase
    public double calcularCostoEnvio() {
        // Lógica: 2 USD por kg
        return this.pesoKg * 2.0;
    }

    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles(); // Reutiliza el método del padre
        System.out.println("  Peso: " + this.pesoKg + " Kg");
        System.out.println("  Costo Envío Estimado: $" + calcularCostoEnvio());
    }
}