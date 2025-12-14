package ejercicio01_figuras;

public class Triangulo extends Figura {

    private double base;
    private double altura;
    private double lado1, lado2, lado3; // Atributos de lados

    // El constructor recibe más datos, pero solo el color va al padre
    public Triangulo(String color, double base, double altura, double lado1, double lado2, double lado3) {
        super(color);
        this.base = base;
        this.altura = altura;
        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    // IMPLEMENTACIÓN OBLIGATORIA
    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    // IMPLEMENTACIÓN OBLIGATORIA
    @Override
    public double calcularPerimetro() {
        return lado1 + lado2 + lado3;
    }
}