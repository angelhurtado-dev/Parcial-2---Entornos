/**
 * Enum que representa los posibles cargos profesionales en la empresa.
 * Cada valor tiene un nombre de visualización asociado.
 */
public enum Cargo {
    /** Desarrollador de software. */
    DESARROLLADOR("Desarrollador"),
    /** Diseñadora gráfica. */
    DISENADORA("Diseñadora"),
    /** Gerente de proyecto. */
    GERENTE("Gerente");

    /** Nombre de visualización del cargo. */
    private final String displayName;

    /**
     * Constructor del enum Cargo.
     *
     * @param displayName el nombre de visualización del cargo
     */
    Cargo(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Obtiene el nombre de visualización del cargo.
     *
     * @return el nombre de visualización
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Devuelve el nombre de visualización como representación en cadena.
     *
     * @return el nombre de visualización
     */
    @Override
    public String toString() {
        return displayName;
    }
}