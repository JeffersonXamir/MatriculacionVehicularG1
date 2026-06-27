package service;

import model.Matricula;
import model.Vehiculo;
import util.Resultado;
import util.Validador;

import java.time.LocalDate;
import java.time.Year;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MatriculaService {

    private final List<Matricula> matriculas = new ArrayList<>();
    private final VehiculoService vehiculoService;
    private int secuencia = 1;

    public MatriculaService(VehiculoService vehiculoService) {
        this.vehiculoService = vehiculoService;
    }

    public Resultado<Matricula> registrarMatricula(String placa, int periodo) {
        if (periodo < Year.now().getValue() - 1 || periodo > Year.now().getValue() + 1) {
            return Resultado.error("El periodo de matricula no es valido.");
        }

        Vehiculo vehiculo = vehiculoService.buscarPorPlaca(placa);
        if (vehiculo == null) {
            return Resultado.error("No existe un vehiculo registrado con la placa: " + placa);
        }
        if (buscarPorPlacaYPeriodo(placa, periodo) != null) {
            return Resultado.error("Ya existe matricula para esa placa y periodo.");
        }

        double valorBase = calcularValorBase(vehiculo);
        double impuestoRodaje = calcularImpuestoRodaje(vehiculo);
        Matricula matricula = new Matricula(secuencia++, vehiculo, periodo, LocalDate.now(),
                valorBase, impuestoRodaje);
        matriculas.add(matricula);
        return Resultado.ok("Matricula registrada correctamente.", matricula);
    }

    public Resultado<Matricula> pagarMatricula(int numeroMatricula, double monto) {
        Matricula matricula = buscarPorNumero(numeroMatricula);
        if (matricula == null) {
            return Resultado.error("No existe una matricula con el numero: " + numeroMatricula);
        }
        if (matricula.estaPagado()) {
            return Resultado.error("La matricula ya se encuentra pagada.");
        }
        if (!Validador.esMontoValido(monto)) {
            return Resultado.error("El monto de pago debe ser mayor que cero.");
        }
        if (monto > matricula.getSaldoPendiente()) {
            return Resultado.error("El monto supera el saldo pendiente.");
        }

        matricula.pagar(monto);
        return Resultado.ok("Pago registrado correctamente.", matricula);
    }

    public Matricula buscarPorNumero(int numero) {
        return matriculas.stream()
                .filter(m -> m.getNumero() == numero)
                .findFirst()
                .orElse(null);
    }

    public Matricula buscarPorPlacaYPeriodo(String placa, int periodo) {
        if (placa == null) {
            return null;
        }
        String placaNormalizada = placa.trim().toUpperCase();
        return matriculas.stream()
                .filter(m -> m.getVehiculo().getPlaca().equals(placaNormalizada) && m.getPeriodo() == periodo)
                .findFirst()
                .orElse(null);
    }

    public List<Matricula> consultarPorPlaca(String placa) {
        if (placa == null) {
            return List.of();
        }
        String placaNormalizada = placa.trim().toUpperCase();
        return matriculas.stream()
                .filter(m -> m.getVehiculo().getPlaca().equals(placaNormalizada))
                .sorted(Comparator.comparing(Matricula::getPeriodo).reversed())
                .toList();
    }

    public List<Matricula> listarTodas() {
        return matriculas.stream()
                .sorted(Comparator.comparing(Matricula::getNumero))
                .toList();
    }

    private double calcularValorBase(Vehiculo vehiculo) {
        return Math.max(50.0, vehiculo.getAvaluo() * 0.01);
    }

    private double calcularImpuestoRodaje(Vehiculo vehiculo) {
        return "motocicleta".equalsIgnoreCase(vehiculo.getTipo()) ? 10.0 : 25.0;
    }
}
