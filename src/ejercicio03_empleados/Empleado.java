package ejercicio03_empleados;

// Clase Abstracta (Planilla Incompleta)
public abstract class Empleado {

    protected String nombre;
    protected double salarioBase;

    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    // Método Abstracto OBLIGATORIO: Debe ser implementado por todas las subclases
    public abstract double calcularSalarioTotal();

    // Método Concreto (reutilizable)
    public void mostrarInfo() {
        System.out.println("\n--- Info Empleado ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario Base: $" + salarioBase);
        // Llama al método abstracto para obtener el total:
        System.out.println("Salario Total: $" + calcularSalarioTotal());
    }
}