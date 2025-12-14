package ejercicio03_empleados;

// Extiende Empleado, pero solo implementa Trabajador
public class EmpleadoContrato extends Empleado implements Trabajador {

    private int mesesContrato;

    public EmpleadoContrato(String nombre, double salarioBase, int mesesContrato) {
        super(nombre, salarioBase);
        this.mesesContrato = mesesContrato;
    }

    // IMPLEMENTACIÓN OBLIGATORIA (Clase Abstracta)
    @Override
    public double calcularSalarioTotal() {
        // Salario total = salarioBase (sin bonificaciones complejas)
        return this.salarioBase;
    }

    // IMPLEMENTACIÓN OBLIGATORIA (Interface Trabajador)
    @Override
    public void trabajar() {
        System.out.println(this.nombre + " (Contrato) está cumpliendo con su contrato de " + mesesContrato + " meses.");
    }

    @Override
    public void tomarDescanso() {
        System.out.println(this.nombre + " está tomando un breve receso.");
    }

    // NOTA: Esta clase NO tiene el método calcularBonificacion()
}