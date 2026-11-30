public class Empleado {

    protected String identificacion;
    protected String nombre;
    protected double salarioBase;

    public Empleado(String identificacion,
                    String nombre,
                    double salarioBase) {

        this.identificacion = identificacion;
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public double calcularBono() {
        return 0;
    }

    public void mostrarInformacion() {
        System.out.println("ID: " + identificacion);
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario Base: $" + salarioBase);
    }
}