package com.entregasexpress.util;

/**
 * Clase de utilidad con métodos estáticos.
 * No requiere ser instanciada (no se crean objetos de esta clase).
 */
public class OrderUtils {

    // Tarifa base fija para el cálculo
    private static final double BASE_RATE = 5.00;
    private static final double DISTANCE_FACTOR = 0.50;

    /**
     * Método Estático para calcular el costo estimado de una entrega.
     * @param distanceKm Distancia del trayecto en kilómetros.
     * @return Costo total estimado.
     */
    public static double calculateDeliveryCost(double distanceKm) {
        // Ejemplo de fórmula: Tarifa base + (Distancia * Factor)
        return BASE_RATE + (distanceKm * DISTANCE_FACTOR);
    }

    /**
     * Método Estático para limpiar y estandarizar un código de pedido.
     * @param rawCode Código con posible formato incorrecto.
     * @return Código limpio (ej. mayúsculas, sin espacios).
     */
    public static String formatOrderCode(String rawCode) {
        return rawCode.toUpperCase().trim();
    }
}