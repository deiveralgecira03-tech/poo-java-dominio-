package ejercicio02_interfaces;

// Implementa los 3 contratos: Dibujable, Redimensionable, Rotable
public class Circulo implements Dibujable, Redimensionable, Rotable {

    private double radio;
    private String color;
    private double angulo; // 0 por defecto

    public Circulo(double radio, String color) {
        this.radio = radio;
        this.color = color;
        this.angulo = 0.0;
    }

    // --- Implementación de Dibujable ---
    @Override
    public void dibujar() {
        System.out.println("Dibujando Círculo [Color: " + color + ", Radio: " + radio + ", Ángulo: " + angulo + "°]");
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
        this.radio *= factor;
        System.out.println("Círculo redimensionado por factor " + factor + ". Nuevo radio: " + radio);
    }

    @Override
    public double obtenerTamaño() {
        return this.radio;
    }

    // --- Implementación de Rotable ---
    @Override
    public void rotar(double grados) {
        this.angulo += grados;
        System.out.println("Círculo rotado " + grados + "°. Nuevo ángulo: " + angulo + "°");
    }

    @Override
    public double obtenerAngulo() {
        return this.angulo;
    }
}