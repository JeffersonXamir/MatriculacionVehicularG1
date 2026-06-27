# Sistema de Matriculacion Vehicular

Aplicacion Java para registrar duenios, vehiculos, matriculas y pagos de matricula vehicular.

## Operaciones implementadas

- Registro del duenio del vehiculo.
- Consulta de datos del duenio.
- Registro de vehiculo y matricula.
- Consulta de matricula por placa.
- Pago de matricula.

## Pilares de POO usados

- Encapsulamiento: atributos privados y acceso mediante metodos publicos.
- Abstraccion: servicios separados para duenios, vehiculos y matriculas.
- Herencia: `Duenio` hereda de la clase abstracta `Persona`.
- Polimorfismo: `Matricula` implementa la interfaz `Pagable`.

## Testing

Las pruebas unitarias estan en `src/test/java/service` y cubren:

- Registro y validacion de duenios.
- Registro de vehiculos asociados a duenios.
- Registro de matriculas.
- Prevencion de matriculas duplicadas.
- Pago correcto y rechazo de pagos invalidos.

Para ejecutar con Maven:

```bash
mvn test
```

## Ejecucion

Clase principal:

```text
com.mycompany.sistemamatriculacionvehicularg1.SistemaMatriculacionVehicularG1
```

Con Maven:

```bash
mvn exec:java
```
