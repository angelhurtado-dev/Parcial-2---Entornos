import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmpleadoTest {

    // Casos Válidos
    @Test
    void testCasoValidoV1() {
        Empleado emp = new Empleado("Juan Pérez", Cargo.DESARROLLADOR, 50000.0);
        assertEquals("Juan Pérez", emp.getNombre());
        assertEquals(Cargo.DESARROLLADOR, emp.getCargo());
        assertEquals(50000.0, emp.getSalario());
    }

    @Test
    void testCasoValidoV2() {
        Empleado emp = new Empleado("María García", Cargo.DISENADORA, 45000.0);
        assertEquals("María García", emp.getNombre());
        assertEquals(Cargo.DISENADORA, emp.getCargo());
        assertEquals(45000.0, emp.getSalario());
    }

    @Test
    void testCasoValidoV3() {
        Empleado emp = new Empleado("Pedro López", Cargo.GERENTE, 60000.0);
        assertEquals("Pedro López", emp.getNombre());
        assertEquals(Cargo.GERENTE, emp.getCargo());
        assertEquals(60000.0, emp.getSalario());
    }

    @Test
    void testCasoValidoV4() {
        Empleado emp = new Empleado("Ana Ruiz", Cargo.DESARROLLADOR, 1000.0);
        assertEquals("Ana Ruiz", emp.getNombre());
        assertEquals(Cargo.DESARROLLADOR, emp.getCargo());
        assertEquals(1000.0, emp.getSalario());
    }

    @Test
    void testCasoValidoV5() {
        Empleado emp = new Empleado("Carlos Martín", Cargo.DISENADORA, 1000.01);
        assertEquals("Carlos Martín", emp.getNombre());
        assertEquals(Cargo.DISENADORA, emp.getCargo());
        assertEquals(1000.01, emp.getSalario());
    }

    // Casos Inválidos
    @Test
    void testCasoInvalidoI1() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Empleado(null, Cargo.DESARROLLADOR, 50000.0);
        });
        assertTrue(exception.getMessage().contains("Nombre inválido"));
    }

    @Test
    void testCasoInvalidoI2() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Empleado("", Cargo.DESARROLLADOR, 50000.0);
        });
        assertTrue(exception.getMessage().contains("Nombre inválido"));
    }

    @Test
    void testCasoInvalidoI3() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Empleado("   ", Cargo.DESARROLLADOR, 50000.0);
        });
        assertTrue(exception.getMessage().contains("Nombre inválido"));
    }

    @Test
    void testCasoInvalidoI4() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Empleado("Juan", Cargo.DESARROLLADOR, 50000.0);
        });
        assertTrue(exception.getMessage().contains("Nombre inválido"));
    }

    @Test
    void testCasoInvalidoI5() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Empleado("Juan Pérez", null, 50000.0);
        });
        assertTrue(exception.getMessage().contains("Cargo inválido"));
    }

    @Test
    void testCasoInvalidoI6() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Empleado("Juan Pérez", Cargo.DESARROLLADOR, -1.0);
        });
        assertTrue(exception.getMessage().contains("Salario inválido"));
    }

    @Test
    void testCasoInvalidoI7() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Empleado("Juan Pérez", Cargo.DESARROLLADOR, 0.0);
        });
        assertTrue(exception.getMessage().contains("Salario inválido"));
    }

    @Test
    void testCasoInvalidoI8() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Empleado("Juan Pérez", Cargo.DESARROLLADOR, 999.99);
        });
        assertTrue(exception.getMessage().contains("Salario inválido"));
    }

    @Test
    void testCasoInvalidoI9() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            new Empleado("Juan Pérez", Cargo.DESARROLLADOR, 999.0);
        });
        assertTrue(exception.getMessage().contains("Salario inválido"));
    }
}