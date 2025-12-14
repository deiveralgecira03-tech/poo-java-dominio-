package ejercicio02_interfaces;

// Implementa 2 contratos: Dibujable y Redimensionable
public class Cuadrado implements Dibujable, Redimensionable {

    private double lado;
    private String color;

    public Cuadrado(double lado, String color) {
        this.lado = lado;
        this.color = color;
    }

    // --- Implementación de Dibujable ---
    @Override
    public void dibujar() {
        System.out.println("Dibujando Cuadrado [Color: " + color + ", Lado: " + lado + "]");
    }

    @Override
    public String obtenerColor() {
        return this.color;
    }

    @Override
    public void establecerColor(String color) {
        this.color = color;
    }

    // --- Implementación de Redimensionable ---
    @Override
    public void redimensionar(double factor) {
        this.lado *= factor;
        System.out.println("Cuadrado redimensionado por factor " + factor + ". Nuevo lado: " + lado);
    }

    @Override
    public double obtenerTamaño() {
        return this.lado;
    }

    // NOTA: Como NO implementa Rotable, no tiene los métodos rotar/obtenerAngulo
}