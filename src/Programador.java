public class Programador extends Empleado {

    private int lineasCodigo;

    public Programador(String identificacion,
                       String nombre,
                       double salarioBase,
                       int lineasCodigo) {

        super(identificacion, nombre, salarioBase);
        this.lineasCodigo = lineasCodigo;
    }

    @Override
    public double calcularBono() {
        return salarioBase * 0.20;
    }

    @Override
    public void mostrarInformacion() {

        System.out.println("PROGRAMADOR");
        System.out.println("ID: " + identificacion);
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario Base: $" + salarioBase);
        System.out.println("Líneas de Código: " + lineasCodigo);
        System.out.println("Bono: $" + calcularBono());
    }
}