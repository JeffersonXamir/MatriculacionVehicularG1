package model;

public abstract class Persona {

    private final String cedula;
    private String nombres;
    private String telefono;
    private String correo;

    protected Persona(String cedula, String nombres, String telefono, String correo) {
        this.cedula = cedula;
        this.nombres = nombres;
        this.telefono = telefono;
        this.correo = correo;
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombres() {
        return nombres;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public abstract String getTipoPersona();
}
