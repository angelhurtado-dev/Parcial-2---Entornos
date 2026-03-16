# Análisis de Testing de Caja Negra para la Clase Empleado

## Criterios de Aceptación
- **Nombre**: No nulo, no vacío (después de trim), y debe contener al menos un espacio (más de una palabra).
- **Cargo**: No nulo, debe ser uno de los valores definidos en el enum Cargo (DESARROLLADOR, DISENADORA, GERENTE).
- **Salario**: No negativo, no inferior al salario mínimo establecido (1000.0).

## 1. Análisis de Parámetros

| Parámetro | Tipo      | Clases de Equivalencia Válidas | Clases de Equivalencia Inválidas | Valores Límite |
|-----------|-----------|-------------------------------|----------------------------------|----------------|
| nombre   | String   | - Cadenas no nulas, no vacías, con al menos un espacio | - null<br>- Cadenas vacías o solo espacios<br>- Cadenas sin espacios | - ""<br>- " "<br>- "Juan"<br>- "Juan Pérez" |
| cargo    | Cargo    | - Valores del enum: DESARROLLADOR, DISENADORA, GERENTE | - null | - N/A (enum limitado) |
| salario  | double   | - Valores >= 1000.0 | - Valores < 0<br>- Valores 0 <= x < 1000 | - -0.01<br>- 0<br>- 999.99<br>- 1000.0<br>- 1000.01 |

## 2. Casos de Prueba Válidos

| Caso | nombre | cargo | salario | Resultado Esperado |
|------|--------|-------|---------|-------------------|
| V1  | "Juan Pérez" | DESARROLLADOR | 50000.0 | Empleado creado correctamente |
| V2  | "María García" | DISENADORA | 45000.0 | Empleado creado correctamente |
| V3  | "Pedro López" | GERENTE | 60000.0 | Empleado creado correctamente |
| V4  | "Ana Ruiz" | DESARROLLADOR | 1000.0 | Empleado creado correctamente (salario mínimo) |
| V5  | "Carlos Martín" | DISENADORA | 1000.01 | Empleado creado correctamente |

## 3. Casos de Prueba Inválidos

| Caso | nombre | cargo | salario | Resultado Esperado |
|------|--------|-------|---------|-------------------|
| I1  | null | DESARROLLADOR | 50000.0 | IllegalArgumentException: "Nombre inválido..." |
| I2  | "" | DESARROLLADOR | 50000.0 | IllegalArgumentException: "Nombre inválido..." |
| I3  | "   " | DESARROLLADOR | 50000.0 | IllegalArgumentException: "Nombre inválido..." |
| I4  | "Juan" | DESARROLLADOR | 50000.0 | IllegalArgumentException: "Nombre inválido..." |
| I5  | "Juan Pérez" | null | 50000.0 | IllegalArgumentException: "Cargo inválido..." |
| I6  | "Juan Pérez" | DESARROLLADOR | -1.0 | IllegalArgumentException: "Salario inválido..." |
| I7  | "Juan Pérez" | DESARROLLADOR | 0.0 | IllegalArgumentException: "Salario inválido..." |
| I8  | "Juan Pérez" | DESARROLLADOR | 999.99 | IllegalArgumentException: "Salario inválido..." |
| I9  | "Juan Pérez" | DESARROLLADOR | 999.0 | IllegalArgumentException: "Salario inválido..." |</content>
<parameter name="filePath">d:\DATA2\ExamenEntornos2\TESTING.md