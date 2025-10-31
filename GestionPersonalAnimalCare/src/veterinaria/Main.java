package veterinaria;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Persona[] personal = new Persona[3];

        // Ingreso de datos del Veterinario
        System.out.println("=== INGRESO DE DATOS DEL VETERINARIO ===");
        System.out.print("Nombre: ");
        String nombreVeterinario = scanner.nextLine();
        System.out.print("Identificación: ");
        String idVeterinario = scanner.nextLine();
        System.out.print("Edad: ");
        int edadVeterinario = scanner.nextInt();
        scanner.nextLine(); // Limpiar buffer
        System.out.print("Especialidad: ");
        String especialidad = scanner.nextLine();
        System.out.print("Salario Base: ");
        double salarioBase = scanner.nextDouble();
        scanner.nextLine(); // Limpiar buffer

        personal[0] = new veterinaria(nombreVeterinario, idVeterinario, edadVeterinario, especialidad, salarioBase);

        // Ingreso de datos del Asistente
        System.out.println("\n=== INGRESO DE DATOS DEL ASISTENTE ===");
        System.out.print("Nombre: ");
        String nombreAsistente = scanner.nextLine();
        System.out.print("Identificación: ");
        String idAsistente = scanner.nextLine();
        System.out.print("Edad: ");
        int edadAsistente = scanner.nextInt();
        System.out.print("Turnos Trabajados: ");
        int turnosTrabajados = scanner.nextInt();
        System.out.print("Pago por Turno: ");
        double pagoPorTurno = scanner.nextDouble();
        scanner.nextLine(); // Limpiar buffer

        personal[1] = new veterinaria(nombreAsistente, idAsistente, edadAsistente, turnosTrabajados, pagoPorTurno);

        // Ingreso de datos del Pasante
        System.out.println("\n=== INGRESO DE DATOS DEL PASASTE ===");
        System.out.print("Nombre: ");
        String nombrePasante = scanner.nextLine();
        System.out.print("Identificación: ");
        String idPasante = scanner.nextLine();
        System.out.print("Edad: ");
        int edadPasante = scanner.nextInt();
        System.out.print("Horas de Práctica: ");
        int horasPractica = scanner.nextInt();

        personal[2] = new Pasante(nombrePasante, idPasante, edadPasante, horasPractica);

        scanner.close();

        // Mostrar información del personal
        System.out.println("\n=== INFORMACIÓN DEL PERSONAL ===");
        for (Persona persona : personal) {
            System.out.println("Tipo: " + persona.getClass().getSimpleName());
            System.out.println("Descripción: " + persona.describir());
            System.out.println("Pago: $" + persona.calcularPago());
            System.out.println("------------------------");
        }

        // Probar métodos específicos
        System.out.println("\n=== PRUEBA DE MÉTODOS ESPECÍFICOS ===");

        // Veterinario
        veterinaria veterinario = (veterinaria) personal[0];
        veterinario.atenderMascota("Max");
        System.out.println(veterinario.generarReporte());

        System.out.println("------------------------");

        // Asistente
        veterinaria asistente= (asistente) personal[1];
        asistente.prepararEquipo();

        System.out.println("------------------------");

        // Pasante (no tiene métodos específicos adicionales)
        Pasante pasante = (Pasante) personal[2];
        System.out.println("Pasante: " + pasante.getNombre() + " completó " + pasante.getHorasDePractica() + " horas de práctica.");
    }
}