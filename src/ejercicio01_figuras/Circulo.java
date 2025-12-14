package ejercicio01_figuras;

// 'extends Figura' obliga a implementar calcularArea() y calcularPerimetro()
public class Circulo extends Figura {

    private double radio;
    private final double PI = 3.14159; // Usaremos PI para cálculo

    // Constructor que llama al constructor del padre (super())
    public Circulo(String color, double radio) {
        super(color);
        this.radio = radio;
    }

    // IMPLEMENTACIÓN OBLIGATORIA del método abstracto
    @Override
    public double calcularArea() {
        return PI * radio * radio; // π * radio²
    }

    // IMPLEMENTACIÓN OBLIGATORIA del método abstracto
    @Override
    public double calcularPerimetro() {
        return 2 * PI * radio; // 2 * π * radio
    }
}