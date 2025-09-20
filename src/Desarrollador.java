public class Desarrollador extends Empleado{

    public Desarrollador(String nombre, double salario){
        super(nombre, salario);
    }

    public double calcularBono(){
        return salario*0.10;
    }
}
