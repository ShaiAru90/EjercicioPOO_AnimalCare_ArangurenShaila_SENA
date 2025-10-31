Package veterinaria;

public class asistente extends persona {
    private int turnosTrabajados;
    private double pagoPorTurno;

    public asistente(String nombre, String identificacion, int edad, int turnosTrabajados, double pagoPorTurno) {
        prepararEquipo(nombre, identificacion, edad);
        this.turnosTrabajados = turnosTrabajados;
        this.pagoPorTurno = pagoPorTurno;
    }

    public int getTurnosTrabajados() {
        return turnosTrabajados;
    }

    public void setTurnosTrabajados(int turnosTrabajados) {
        this.turnosTrabajados = turnosTrabajados;
    }

    public double getPagoPorTurno() {
        return pagoPorTurno;
    }

    public void setPagoPorTurno(double pagoPorTurno) {
        this.pagoPorTurno = pagoPorTurno;
    }

    @Override
    public String describir() {
        return "Soy un asistente veterinario.";
    }

    @Override
    public double calcularPago() {
        return turnosTrabajados * pagoPorTurno;
    }

    public void prepararEquipo(String nombre, String identificacion, int edad) {
        System.out.println("El asistente preparó el equipo médico.");
    }
}

private abstract class persona {
    public abstract String describir();

    public abstract double calcularPago();
}

public void main() {
}


