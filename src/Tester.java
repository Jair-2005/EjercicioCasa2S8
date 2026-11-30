public class Tester extends Empleado {

    private int pruebasRealizadas;

    public Tester(String identificacion,
                  String nombre,
                  double salarioBase,
                  int pruebasRealizadas) {

        super(identificacion, nombre, salarioBase);
        this.pruebasRealizadas = pruebasRealizadas;
    }

    @Override
    public double calcularBono() {
        return salarioBase * 0.15;
    }

    @Override
    public void mostrarInformacion() {

        System.out.println("TESTER");
        System.out.println("ID: " + identificacion);
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario Base: $" + salarioBase);
        System.out.println("Pruebas Realizadas: " + pruebasRealizadas);
        System.out.println("Bono: $" + calcularBono());
    }
}