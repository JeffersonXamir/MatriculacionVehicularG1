package model;

public class Vehiculo {

    private final String placa;
    private String marca;
    private String modelo;
    private int anio;
    private String tipo;
    private double avaluo;
    private Duenio duenio;

    public Vehiculo(String placa, String marca, String modelo, int anio, String tipo, double avaluo, Duenio duenio) {
        this.placa = placa.toUpperCase();
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.tipo = tipo;
        this.avaluo = avaluo;
        this.duenio = duenio;
    }

    public String getPlaca() {
        return placa;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnio() {
        return anio;
    }

    public String getTipo() {
        return tipo;
    }

    public double getAvaluo() {
        return avaluo;
    }

    public Duenio getDuenio() {
        return duenio;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setAvaluo(double avaluo) {
        this.avaluo = avaluo;
    }

    public void setDuenio(Duenio duenio) {
        this.duenio = duenio;
    }

    @Override
    public String toString() {
        return String.format("%s | %s %s %d | Tipo: %s | Avaluo: %.2f | Duenio: %s",
                placa, marca, modelo, anio, tipo, avaluo, duenio.getNombres());
    }
}
