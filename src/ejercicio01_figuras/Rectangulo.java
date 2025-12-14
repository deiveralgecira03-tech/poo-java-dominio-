package ejercicio01_figuras;

public class Rectangulo extends Figura {

    private double base;
    private double altura;

    public Rectangulo(String color, double base, double altura) {
        super(color);
        this.base = base;
        this.altura = altura;
    }

    // IMPLEMENTACIÓN OBLIGATORIA
    @Override
    public double calcularArea() {
        return base * altura;
    }

    // IMPLEMENTACIÓN OBLIGATORIA
    @Override
    public double calcularPerimetro() {
        return 2 * (base + altura);
    }
}