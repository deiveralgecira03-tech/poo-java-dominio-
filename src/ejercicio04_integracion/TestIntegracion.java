package ejercicio04_integracion;

public class TestIntegracion {
    public static void main(String[] args) {

        System.out.println("--- PRUEBA DE JERARQUÍA DE PRODUCTOS (S06) ---");

        // 1. Instanciamos los diferentes tipos de productos (Herencia y Abstracción)
        ProductoFisico laptop = new ProductoFisico("Laptop Gaming", 1200.0, "LG-001", 3.5);
        ProductoDigital ebook = new ProductoDigital("Ebook Java POO", 45.0, "E-002", "http://descarga.com/java");
        Servicio consultoria = new Servicio("Consultoría Web", 50.0, "SW-003", 5);

        // 2. Mostramos los detalles (Polimorfismo y Lógica Única)
        laptop.mostrarDetalles();
        ebook.mostrarDetalles();
        consultoria.mostrarDetalles();

        System.out.println("\n--- PRUEBA DE INTERFACES DE PAGO (S06) ---");

        // 3. Probamos el pago con Tarjeta (Interface MetodoPago)

        // Calculamos el costo total del producto físico (Laptop)
        double costoTotalProducto = laptop.calcularPrecioConImpuestos();

        // Creamos la instancia del método de pago
        MetodoPago pago = new PagoTarjeta(); // Instanciamos la implementación

        // Usamos el contrato: calcular el monto final (aplica comisión)
        double montoFinal = pago.calcularMontoFinal(costoTotalProducto);

        // Usamos el contrato: procesar el pago
        pago.procesarPago(montoFinal);
    }
}