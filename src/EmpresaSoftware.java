import java.util.ArrayList;

public class EmpresaSoftware {

    private ArrayList<Empleado> empleados;

    public EmpresaSoftware() {
        empleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
    }

    public double calcularTotalBonos() {

        double total = 0;

        for (Empleado e : empleados) {
            total += e.calcularBono();
        }

        return total;
    }

    public void mostrarEmpleados() {

        System.out.println("\nEMPLEADOS ");

        for (Empleado e : empleados) {
            e.mostrarInformacion();

        }
    }
}