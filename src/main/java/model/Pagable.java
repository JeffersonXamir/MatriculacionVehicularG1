package model;

public interface Pagable {

    double calcularTotal();

    void pagar(double monto);

    boolean estaPagado();
}
