public class Disenador extends Empleado {

    private int disenosCreados;

    public Disenador(String identificacion,
                     String nombre,
                     double salarioBase,
                     int disenosCreados) {

        super(identificacion, nombre, salarioBase);
        this.disenosCreados = disenosCreados;
    }

    @Override
    public double calcularBono() {
        return salarioBase * 0.10;
    }

    @Override
    public void mostrarInformacion() {

        System.out.println("DISEÑADOR");
        System.out.println("ID: " + identificacion);
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario Base: $" + salarioBase);
        System.out.println("Diseños Creados: " + disenosCreados);
        System.out.println("Bono: $" + calcularBono());
    }
}