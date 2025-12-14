package ejercicio02_interfaces;

// Interface 2: Contrato para objetos que se pueden escalar
public interface Redimensionable {

    void redimensionar(double factor);
    double obtenerTamaño(); // Retorna el tamaño actual (ej: radio o lado)
}