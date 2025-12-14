package ejercicio02_interfaces;

public class TestInterfaces {
    public static void main(String[] args) {

        System.out.println("--- PRUEBA DE CÍRCULO (Implementa 3 Interfaces) ---");
        Circulo circulo = new Circulo(5.0, "Rojo");

        circulo.dibujar();
        circulo.redimensionar(1.5);
        circulo.rotar(45); // Solo Circulo tiene esta capacidad
        circulo.dibujar();

        System.out.println("\n--- PRUEBA DE CUADRADO (Implementa 2 Interfaces) ---");
        Cuadrado cuadrado = new Cuadrado(4.0, "Azul");

        cuadrado.dibujar();
        cuadrado.redimensionar(2.0);
        // cuadrado.rotar(45); // Esto causaría un error de compilación
        cuadrado.dibujar();
    }
}