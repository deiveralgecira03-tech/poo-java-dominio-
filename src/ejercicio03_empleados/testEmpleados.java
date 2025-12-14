package ejercicio03_empleados;

public class testEmpleados {
    public static void main(String[] args) {

        // Creamos instancias
        EmpleadoPlanta empPlanta = new EmpleadoPlanta("Ana López", 3000.0, 5);
        EmpleadoContrato empContrato = new EmpleadoContrato("Luis Pérez", 2000.0, 6);

        // 1. Demostrar el cálculo de salario total (Método Abstracto)
        empPlanta.mostrarInfo();
        empContrato.mostrarInfo();

        // 2. Demostrar capacidades (Interfaces)
        System.out.println("\n--- DEMOSTRACIÓN DE CAPACIDADES ---");

        // Ambos implementan Trabajador
        empPlanta.trabajar();
        empContrato.trabajar();

        // Solo EmpleadoPlanta es Bonificable
        double bonificacion = empPlanta.calcularBonificacion();
        System.out.println("Bonificación de " + empPlanta.nombre + ": $" + bonificacion);

        // Si intentamos llamar empContrato.calcularBonificacion() daría error de compilación
    }
}