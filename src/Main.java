public class Main {

    public static void main(String[] args) {

        EmpresaSoftware empresa = new EmpresaSoftware();

        empresa.agregarEmpleado(
                new Programador("P01",
                        "Boris", 1200, 5000));

        empresa.agregarEmpleado(
                new Programador("P02",
                        "Constanza", 1400, 6500));

        empresa.agregarEmpleado(
                new Tester("T01",
                        "Luis", 1000, 80));

        empresa.agregarEmpleado(
                new Tester("T02",
                        "Ariel", 1100, 90));

        empresa.agregarEmpleado(
                new Disenador("D01",
                        "Kim", 950, 25));

        empresa.agregarEmpleado(
                new Disenador("D02",
                        "Ana", 1050, 30));

        empresa.agregarEmpleado(
                new ArquitectoSoftware("A01",
                        "Jose", 1800, 4));

        empresa.mostrarEmpleados();

        System.out.println(
                "Total de Bonos: $"
                        + empresa.calcularTotalBonos());
    }
}