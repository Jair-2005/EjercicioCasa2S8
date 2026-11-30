public class ArquitectoSoftware extends Empleado {

    private int proyectosArquitectura;

    public ArquitectoSoftware(String identificacion,
                              String nombre,
                              double salarioBase,
                              int proyectosArquitectura) {

        super(identificacion, nombre, salarioBase);
        this.proyectosArquitectura = proyectosArquitectura;
    }

    @Override
    public double calcularBono() {
        return salarioBase * 0.25;
    }

    @Override
    public void mostrarInformacion() {

        System.out.println("ARQUITECTO DE SOFTWARE");
        System.out.println("ID: " + identificacion);
        System.out.println("Nombre: " + nombre);
        System.out.println("Salario Base: $" + salarioBase);
        System.out.println("Proyectos: " + proyectosArquitectura);
        System.out.println("Bono: $" + calcularBono());
    }
}