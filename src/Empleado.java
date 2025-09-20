public abstract class Empleado {
    protected String nombre;
    protected double salario;
    protected double bono;
    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public String getNombre(){
        return nombre;
    }

    public double getSalario(){
        return salario;
    }

    public abstract double calcularBono();
}
