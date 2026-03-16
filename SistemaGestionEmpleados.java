import java.util.Scanner; 

/**
 * Clase principal del sistema de gestión de empleados.
 * Contiene el método main que ejecuta la aplicación.
 */
public class SistemaGestionEmpleados {

    /**
     * Método principal que inicia la aplicación.
     * Crea empleados de ejemplo, solicita un porcentaje de aumento de salario,
     * aplica el aumento y muestra la lista actualizada.
     *
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        Empleados empleados = new Empleados();
        empleados.agregarEmpleado(new Empleado("Juan Pérez", Cargo.DESARROLLADOR, 50000));
        empleados.agregarEmpleado(new Empleado("María García", Cargo.DISENADORA, 45000));
        empleados.agregarEmpleado(new Empleado("Pedro López", Cargo.GERENTE, 60000));

        Scanner scanner = new Scanner(System.in);
        System.out.print(Constantes.PROMPT_PORCENTAJE);
        double porcentaje = scanner.nextDouble();

        empleados.aumentarSalario(porcentaje);
        
        empleados.mostrarEmpleados();

        scanner.close();
    }
}
