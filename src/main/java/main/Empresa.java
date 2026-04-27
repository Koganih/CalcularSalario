package main;

import java.util.ArrayList;
import java.util.List;

public class Empresa {
    List<Empleado> empleados;

    public Empresa() {
        empleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado emp) {
        empleados.add(emp);
    }

    public double calcularTotalSalarios() {
        double total = 0;
        for (Empleado e : empleados) {
            total += e.calcularSalarioTotal();
        }
        return total;
    }

    public void mostrarEmpleados() {
        for (Empleado e : empleados) {
            e.mostrarSalario();

            if (e.aplicaDescuento()) {
                System.out.println("Aplica descuento");
            } else {
                System.out.println("No aplica descuento");
            }

            System.out.println("Bono: " + e.calcularBono());
            System.out.println("Salario total: " + e.calcularSalarioTotal());
            System.out.println("-------------------------");
        }
    }
}