package ejercicio04_integracion;

public class PagoTarjeta implements MetodoPago {

    private final double COMISION_TARJETA = 0.03; // 3% de comisión

    @Override
    public double calcularMontoFinal(double montoBase) {
        return montoBase * (1 + COMISION_TARJETA);
    }

    @Override
    public void procesarPago(double montoFinal) {
        System.out.println("Pago procesado con Tarjeta. Comisión aplicada.");
        System.out.println("Total debitado: $" + montoFinal);
    }
}