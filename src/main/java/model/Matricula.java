package model;

import java.time.LocalDate;

public class Matricula implements Pagable {

    private final int numero;
    private final Vehiculo vehiculo;
    private final int periodo;
    private final LocalDate fechaRegistro;
    private final double valorBase;
    private final double impuestoRodaje;
    private double montoPagado;
    private String estado;

    public Matricula(int numero, Vehiculo vehiculo, int periodo, LocalDate fechaRegistro,
                     double valorBase, double impuestoRodaje) {
        this.numero = numero;
        this.vehiculo = vehiculo;
        this.periodo = periodo;
        this.fechaRegistro = fechaRegistro;
        this.valorBase = valorBase;
        this.impuestoRodaje = impuestoRodaje;
        this.montoPagado = 0;
        this.estado = "PENDIENTE";
    }

    public int getNumero() {
        return numero;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public int getPeriodo() {
        return periodo;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public double getValorBase() {
        return valorBase;
    }

    public double getImpuestoRodaje() {
        return impuestoRodaje;
    }

    public double getMontoPagado() {
        return montoPagado;
    }

    public String getEstado() {
        return estado;
    }

    @Override
    public double calcularTotal() {
        return valorBase + impuestoRodaje;
    }

    public double getSaldoPendiente() {
        return Math.max(0, calcularTotal() - montoPagado);
    }

    @Override
    public void pagar(double monto) {
        montoPagado += monto;
        if (montoPagado >= calcularTotal()) {
            estado = "PAGADA";
        }
    }

    @Override
    public boolean estaPagado() {
        return "PAGADA".equals(estado);
    }

    @Override
    public String toString() {
        return String.format("Matricula #%d | Placa: %s | Periodo: %d | Total: %.2f | Pagado: %.2f | Estado: %s",
                numero, vehiculo.getPlaca(), periodo, calcularTotal(), montoPagado, estado);
    }
}
