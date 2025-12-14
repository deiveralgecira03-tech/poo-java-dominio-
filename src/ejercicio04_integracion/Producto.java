package ejercicio04_integracion;

public abstract class Producto {

    protected String nombre;
    protected double precioBase;
    protected String sku; // Stock Keeping Unit

    public Producto(String nombre, double precioBase, String sku) {
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.sku = sku;
    }

    // Método abstracto: OBLIGA a cada hijo a definir su costo total
    public abstract double calcularPrecioConImpuestos();

    // Método concreto: Para mostrar información común
    public void mostrarDetalles() {
        System.out.println("SKU: " + this.sku + " - " + this.nombre);
        System.out.println("  Precio Base: $" + this.precioBase);
        System.out.println("  Precio Final: $" + calcularPrecioConImpuestos());
    }

    // Getters
    public double getPrecioBase() {
        return precioBase;
    }
    public String getNombre() {
        return nombre;
    }
}