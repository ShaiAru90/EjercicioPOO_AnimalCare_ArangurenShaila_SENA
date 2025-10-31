package veterinaria;

public class veterinaria extends Persona implements Reportable {
    private String especialidad;
    private double salarioBase;

    public veterinaria(String nombre, String identificacion, int edad, String especialidad, double salarioBase) {
        super(nombre, identificacion, edad);
        this.especialidad = especialidad;
        this.salarioBase = salarioBase;
    }

    public veterinaria(String nombre, String identificacion, int edad) {
        super(nombre, identificacion, edad);
    }

    public veterinaria(String nombreAsistente, String idAsistente, int edadAsistente, int turnosTrabajados, double pagoPorTurno) {
        super();
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    @Override
    public String describir() {
        return "Soy un veterinario especializado en " + especialidad + ".";
    }

    @Override
    public double calcularPago() {
        return salarioBase * 1.10; // 10% adicional por experiencia
    }

    public void atenderMascota(String nombreMascota) {
        System.out.println("El veterinario atendió a " + nombreMascota + ".");
    }

    @Override
    public String generarReporte() {
        return "Reporte del Veterinario:\n" +
                "Nombre: " + nombre + "\n" +
                "Especialidad: " + especialidad + "\n" +
                "Salario Base: $" + salarioBase + "\n" +
                "Pago Calculado: $" + calcularPago();
    }
}


