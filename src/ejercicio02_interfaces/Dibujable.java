package ejercicio02_interfaces;

// Interface 1: Contrato para objetos que se pueden dibujar y tienen color
public interface Dibujable {

    // Métodos abstractos (se asume 'public abstract')
    void dibujar();
    String obtenerColor();
    void establecerColor(String color);
}