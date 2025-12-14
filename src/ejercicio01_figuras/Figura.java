package ejercicio01_figuras;

// La palabra 'abstract' significa que no se pueden crear instancias directas (new Figura())
public abstract class Figura {

    // 1. Atributo PROTEGIDO (accesible a las clases hijas)
    protected String color;

    // 2. Constructor
    public Figura(String color) {
        this.color = color;
    }

    // 3. Métodos ABSTRACTOS (Promesas: las subclases DEBEN implementarlos)
    public abstract double calcularArea();
    public abstract double calcularPerimetro();

    // 4. Método CONCRETO (Lógica común que no cambia)
    public String obtenerColor() {
        return this.color;
    }

    public void mostrarInfo() {
        // Usamos los métodos abstractos, pero la implementación final la dan las clases hijas
        System.out.println("Figura de color: " + obtenerColor());
        // Math.round() se usa para redondear a 2 decimales y coincidir con la salida esperada
        System.out.println("Área: " + Math.round(calcularArea() * 100.0) / 100.0);
        System.out.println("Perímetro: " + Math.round(calcularPerimetro() * 100.0) / 100.0);
    }
}