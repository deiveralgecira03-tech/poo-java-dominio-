package ejercicio01_figuras;

// NOTA: Para que funcione, debes asegurar que este archivo esté en el mismo paquete
// que las otras clases (ejercicio-01-figuras/)

public class TestFiguras {
    public static void main(String[] args) {

        // 1. Declaramos un array de la CLASE ABSTRACTA Figura
        Figura[] figuras = new Figura[3];

        // 2. Instanciamos clases concretas (Círculo, Rectángulo, Triángulo)
        // Podemos usar new Circulo(), pero no podemos usar new Figura()
        figuras[0] = new Circulo("Rojo", 5.0);
        figuras[1] = new Rectangulo("Azul", 4.0, 6.0);
        figuras[2] = new Triangulo("Verde", 3.0, 4.0, 3.0, 4.0, 5.0);

        // 3. Iteramos y llamamos al método mostrarInfo()
        for (Figura figura : figuras) {
            // mostrarInfo() llama a los métodos calcularArea/Perimetro,
            // y Java sabe cuál versión ejecutar para cada tipo de figura.
            figura.mostrarInfo();
            System.out.println("---");
        }
    }
}