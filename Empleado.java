/**
 * Representa a un empleado en el sistema de gestión de empleados.
 * Contiene información básica como nombre, cargo y salario, con validaciones en el constructor y setters.
 */
class Empleado {
    /** Salario mínimo permitido para un empleado. */
    private static final double SALARIO_MINIMO = 1000.0;

    /** Nombre completo del empleado. Debe contener más de una palabra. */
    private String nombre;

    /** Cargo profesional del empleado. Debe ser uno de los valores definidos en el enum Cargo. */
    private Cargo cargo;

    /** Salario mensual del empleado. Debe ser no negativo y mayor o igual al salario mínimo. */
    private double salario;

    /**
     * Constructor de la clase Empleado.
     * Valida los parámetros antes de asignarlos.
     *
     * @param nombre el nombre completo del empleado (debe tener más de una palabra)
     * @param cargo el cargo del empleado (no puede ser nulo)
     * @param salario el salario del empleado (debe ser >= SALARIO_MINIMO y no negativo)
     * @throws IllegalArgumentException si alguno de los parámetros no cumple con los criterios de validación
     */
    public Empleado(String nombre, Cargo cargo, double salario) {
        if (nombre == null || nombre.trim().isEmpty() || !nombre.contains(" ")) {
            throw new IllegalArgumentException("Nombre inválido: debe tener más de una palabra y no estar vacío");
        }
        if (cargo == null) {
            throw new IllegalArgumentException("Cargo inválido: no puede ser nulo");
        }
        if (salario < 0 || salario < SALARIO_MINIMO) {
            throw new IllegalArgumentException("Salario inválido: no puede ser negativo ni inferior al salario mínimo de " + SALARIO_MINIMO);
        }
        this.nombre = nombre;
        this.cargo = cargo;
        this.salario = salario;
    }

    /**
     * Obtiene el nombre del empleado.
     *
     * @return el nombre completo del empleado
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el cargo del empleado.
     *
     * @return el cargo del empleado
     */
    public Cargo getCargo() {
        return cargo;
    }

    /**
     * Obtiene el salario del empleado.
     *
     * @return el salario del empleado
     */
    public double getSalario() {
        return salario;
    }

    /**
     * Establece el nombre del empleado.
     * Valida que el nombre sea válido antes de asignarlo.
     *
     * @param nombre el nuevo nombre del empleado
     * @throws IllegalArgumentException si el nombre no es válido
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty() || !nombre.contains(" ")) {
            throw new IllegalArgumentException("Nombre inválido: debe tener más de una palabra y no estar vacío");
        }
        this.nombre = nombre;
    }

    /**
     * Establece el cargo del empleado.
     * Valida que el cargo no sea nulo.
     *
     * @param cargo el nuevo cargo del empleado
     * @throws IllegalArgumentException si el cargo es nulo
     */
    public void setCargo(Cargo cargo) {
        if (cargo == null) {
            throw new IllegalArgumentException("Cargo inválido: no puede ser nulo");
        }
        this.cargo = cargo;
    }

    /**
     * Establece el salario del empleado.
     * Valida que el salario sea válido.
     *
     * @param salario el nuevo salario del empleado
     * @throws IllegalArgumentException si el salario no es válido
     */
    public void setSalario(double salario) {
        if (salario < 0 || salario < SALARIO_MINIMO) {
            throw new IllegalArgumentException("Salario inválido: no puede ser negativo ni inferior al salario mínimo de " + SALARIO_MINIMO);
        }
        this.salario = salario;
    }

    /**
     * Devuelve una representación en cadena del empleado.
     *
     * @return una cadena con la información del empleado
     */
    @Override
    public String toString() {
        return String.format(Constantes.EMPLEADO_FORMAT, nombre, cargo, salario);
    }
}
