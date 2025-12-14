package ejercicio04_integracion;

// Interface: Define el contrato para cualquier método de pago
public interface MetodoPago {

    // Método que todo método de pago debe implementar: calcular el monto final
    double calcularMontoFinal(double montoBase);

    // Método que todo método de pago debe implementar: procesar el pago
    void procesarPago(double montoFinal);
}