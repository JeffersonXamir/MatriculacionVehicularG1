
package com.mycompany.sistemamatriculacionvehicularg1;

import model.Duenio;
import model.Matricula;
import service.DuenioService;
import service.MatriculaService;
import service.ServiceLocator;
import service.VehiculoService;
import util.Resultado;

import java.time.Year;
import java.util.List;
import java.util.Scanner;

public class SistemaMatriculacionVehicularG1 {

    private final Scanner scanner = new Scanner(System.in);
    private final DuenioService duenioService = ServiceLocator.getDuenioService();
    private final VehiculoService vehiculoService = ServiceLocator.getVehiculoService();
    private final MatriculaService matriculaService = ServiceLocator.getMatriculaService();

    public static void main(String[] args) {
        new SistemaMatriculacionVehicularG1().iniciar();
    }

    private void iniciar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");
            switch (opcion) {
                case 1 -> registrarDuenio();
                case 2 -> consultarDuenio();
                case 3 -> registrarVehiculoYMatricula();
                case 4 -> consultarMatricula();
                case 5 -> pagarMatricula();
                case 0 -> System.out.println("Aplicacion finalizada.");
                default -> System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private void mostrarMenu() {
        System.out.println();
        System.out.println("=== Sistema de Matriculacion Vehicular ===");
        System.out.println("1. Registrar duenio del vehiculo");
        System.out.println("2. Consultar datos del duenio");
        System.out.println("3. Registrar vehiculo y matricula");
        System.out.println("4. Consultar matricula");
        System.out.println("5. Pagar matricula");
        System.out.println("0. Salir");
    }

    private void registrarDuenio() {
        String cedula = leerTexto("Cedula: ");
        String nombres = leerTexto("Nombres: ");
        String telefono = leerTexto("Telefono: ");
        String correo = leerTexto("Correo: ");
        String direccion = leerTexto("Direccion: ");

        Resultado<Duenio> resultado = duenioService.registrarDuenio(cedula, nombres, telefono, correo, direccion);
        imprimirResultado(resultado);
    }

    private void consultarDuenio() {
        String cedula = leerTexto("Cedula del duenio: ");
        Duenio duenio = duenioService.buscarPorCedula(cedula);
        if (duenio == null) {
            System.out.println("No se encontro un duenio con esa cedula.");
            return;
        }
        System.out.println(duenio);
        vehiculoService.listarTodos().stream()
                .filter(v -> v.getDuenio().getCedula().equals(duenio.getCedula()))
                .forEach(v -> System.out.println("Vehiculo: " + v));
    }

    private void registrarVehiculoYMatricula() {
        String cedula = leerTexto("Cedula del duenio ya registrado: ");
        if (duenioService.buscarPorCedula(cedula) == null) {
            System.out.println("Debe registrar primero al duenio.");
            return;
        }

        String placa = leerTexto("Placa (ABC1234): ");
        String marca = leerTexto("Marca: ");
        String modelo = leerTexto("Modelo: ");
        int anio = leerEntero("Anio: ");
        String tipo = leerTexto("Tipo (automovil, camioneta, motocicleta): ");
        double avaluo = leerDecimal("Avaluo: ");

        var resultadoVehiculo = vehiculoService.registrarVehiculo(placa, marca, modelo, anio, tipo, avaluo, cedula);
        if (!resultadoVehiculo.isExito()) {
            imprimirResultado(resultadoVehiculo);
            return;
        }
        imprimirResultado(resultadoVehiculo);

        int periodo = leerEntero("Periodo de matricula [" + Year.now().getValue() + "]: ");
        Resultado<Matricula> resultadoMatricula = matriculaService.registrarMatricula(placa, periodo);
        imprimirResultado(resultadoMatricula);
        if (resultadoMatricula.isExito()) {
            System.out.printf("Total a pagar: %.2f%n", resultadoMatricula.getDato().calcularTotal());
        }
    }

    private void consultarMatricula() {
        String placa = leerTexto("Placa: ");
        List<Matricula> matriculas = matriculaService.consultarPorPlaca(placa);
        if (matriculas.isEmpty()) {
            System.out.println("No existen matriculas para esa placa.");
            return;
        }
        matriculas.forEach(System.out::println);
    }

    private void pagarMatricula() {
        int numero = leerEntero("Numero de matricula: ");
        Matricula matricula = matriculaService.buscarPorNumero(numero);
        if (matricula == null) {
            System.out.println("No existe una matricula con ese numero.");
            return;
        }
        System.out.printf("Saldo pendiente: %.2f%n", matricula.getSaldoPendiente());
        double monto = leerDecimal("Monto a pagar: ");
        Resultado<Matricula> resultado = matriculaService.pagarMatricula(numero, monto);
        imprimirResultado(resultado);
        if (resultado.isExito()) {
            System.out.println(resultado.getDato());
        }
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine().trim();
    }

    private int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(leerTexto(mensaje));
            } catch (NumberFormatException ex) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    private double leerDecimal(String mensaje) {
        while (true) {
            try {
                return Double.parseDouble(leerTexto(mensaje));
            } catch (NumberFormatException ex) {
                System.out.println("Ingrese un numero decimal valido.");
            }
        }
    }

    private void imprimirResultado(Resultado<?> resultado) {
        System.out.println(resultado.getMensaje());
    }
}
