# Sistema de Gestión de Empleados

## Información General
Este proyecto implementa un sistema simple de gestión de empleados en Java. Permite crear empleados con nombre, cargo y salario, aumentar salarios por porcentaje y mostrar la lista de empleados.

## Datos de Autoría y Versión
- **Autor**: [Tu Nombre]
- **Versión**: 1.0
- **Fecha**: Marzo 2026
- **Descripción de Versión**: Versión inicial con funcionalidades básicas de gestión de empleados, validaciones y tests.

## Explicación del Código
El proyecto consta de las siguientes clases principales:

### Empleado
- Representa a un empleado individual.
- Atributos: nombre (String), cargo (Cargo), salario (double).
- Métodos: constructor con validaciones, getters, setters con validaciones, toString.

### Empleados
- Gestiona una colección de empleados.
- Atributos: lista (ArrayList<Empleado>).
- Métodos: agregarEmpleado, aumentarSalario, mostrarEmpleados.

### SistemaGestionEmpleados
- Clase principal con el método main.
- Crea empleados de ejemplo, solicita porcentaje de aumento y muestra resultados.

### Cargo
- Enum con los posibles cargos: DESARROLLADOR, DISENADORA, GERENTE.

### Constantes
- Clase con constantes para textos fijos en la aplicación.

## Tests
Se incluye un análisis de testing de caja negra en `TESTING.md` y una clase de tests `EmpleadoTest.java` con JUnit 5 que cubre casos válidos e inválidos para la clase Empleado.

### Ejecución
Para ejecutar la aplicación:
```
javac *.java
java SistemaGestionEmpleados
```

Para ejecutar los tests (requiere JUnit 5 en el classpath):
```
javac -cp .:junit-platform-console-standalone-1.9.2.jar *.java
java -cp .:junit-platform-console-standalone-1.9.2.jar org.junit.platform.console.ConsoleLauncher --class-path . --select-class EmpleadoTest
```
