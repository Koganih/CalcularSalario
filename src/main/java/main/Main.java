package main;

public class Main {
    public static void main(String[] args) {
        Empresa empresa = new Empresa();

        Empleado emp1 = new Empleado("Luis", 500);
        Empleado emp2 = new Empleado("Ana", 300);
        Empleado emp3 = new Empleado("Carlos", 700);

        empresa.agregarEmpleado(emp1);
        empresa.agregarEmpleado(emp2);
        empresa.agregarEmpleado(emp3);

        empresa.mostrarEmpleados();

        System.out.println("Total de salarios de la empresa: " + empresa.calcularTotalSalarios());
    }
}