import java.util.ArrayList;

/**
 * Clase que gestiona una colección de empleados.
 * Proporciona métodos para agregar empleados, aumentar salarios y mostrar la lista.
 */
public class Empleados {
    /** Lista de empleados gestionados por esta clase. */
    private ArrayList<Empleado> lista;

    /**
     * Constructor de la clase Empleados.
     * Inicializa la lista de empleados como una lista vacía.
     */
    public Empleados() {
        this.lista = new ArrayList<>();
    }

    /**
     * Agrega un empleado a la lista.
     *
     * @param empleado el empleado a agregar
     */
    public void agregarEmpleado(Empleado empleado) {
        lista.add(empleado);
    }

    /**
     * Aumenta el salario de todos los empleados en la lista por un porcentaje dado.
     *
     * @param porcentaje el porcentaje de aumento (ej. 10 para 10%)
     */
    public void aumentarSalario(double porcentaje) {
        for (Empleado empleado : lista) {
            double nuevoSalario = empleado.getSalario() * (1 + porcentaje / 100);
            empleado.setSalario(nuevoSalario);
        }
    }

    /**
     * Muestra la lista de empleados en la consola.
     */
    public void mostrarEmpleados() {
        System.out.println(Constantes.LISTA_EMPLEADOS);
        for (Empleado empleado : lista) {
            System.out.println(empleado);
        }
    }
}