package ejercicio03_empleados;

// Extiende Empleado (para tener name, salarioBase) e implementa las 2 interfaces
public class EmpleadoPlanta extends Empleado implements Trabajador, Bonificable {

    private int anosAntiguedad;

    public EmpleadoPlanta(String nombre, double salarioBase, int anosAntiguedad) {
        super(nombre, salarioBase);
        this.anosAntiguedad = anosAntiguedad;
    }

    // IMPLEMENTACIÓN OBLIGATORIA (Clase Abstracta)
    @Override
    public double calcularSalarioTotal() {
        // Salario total = salarioBase + (salarioBase × 0.05 × años)
        double bonifAntiguedad = this.salarioBase * 0.05 * this.anosAntiguedad;
        return this.salarioBase + bonifAntiguedad;
    }

    // IMPLEMENTACIÓN OBLIGATORIA (Interface Trabajador)
    @Override
    public void trabajar() {
        System.out.println(this.nombre + " (Planta) está realizando tareas permanentes.");
    }

    @Override
    public void tomarDescanso() {
        System.out.println(this.nombre + " está tomando su descanso reglamentario.");
    }

    // IMPLEMENTACIÓN OBLIGATORIA (Interface Bonificable)
    @Override
    public double calcularBonificacion() {
        // Bonificación simple por ser de planta
        return this.salarioBase * 0.10;
    }
}