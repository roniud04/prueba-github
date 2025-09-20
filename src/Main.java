import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        int numEmpl = 1;

        ArrayList<Empleado> empleados = new ArrayList<>();
        empleados.add(new Gerente("Roni", 7000)); //Crear y agregar empleados
        empleados.add(new Gerente("Itan", 5500));
        empleados.add(new Desarrollador("Zoe", 5500));
        empleados.add(new Desarrollador("Pedro", 3500));
        empleados.add(new Desarrollador("Mustafa", 3500));
        empleados.add(new Desarrollador("Carmela", 3500));

        for (Empleado e : empleados) { //imprimir el bono de cada empleado
            System.out.println("Empleado " + numEmpl++ + "| " + e.getNombre() + "| Salario: " + e.getSalario() + "| Bono: " + e.calcularBono());
        }
    }
}