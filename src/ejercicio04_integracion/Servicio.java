package ejercicio04_integracion;

public class Servicio extends Producto {

    private int horasEstimadas;

    public Servicio(String nombre, double precioBase, String sku, int horasEstimadas) {
        super(nombre, precioBase, sku);
        this.horasEstimadas = horasEstimadas;
    }

    // Implementación OBLIGATORIA: Precio final es igual al precio base (no hay impuestos)
    @Override
    public double calcularPrecioConImpuestos() {
        return this.precioBase;
    }

    @Override
    public void mostrarDetalles() {
        super.mostrarDetalles();
        System.out.println("  Horas Estimadas: " + this.horasEstimadas);
    }
}