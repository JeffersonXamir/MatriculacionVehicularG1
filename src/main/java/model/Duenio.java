package model;

public class Duenio extends Persona {

    private String direccion;

    public Duenio(String cedula, String nombres, String telefono, String correo, String direccion) {
        super(cedula, nombres, telefono, correo);
        this.direccion = direccion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    @Override
    public String getTipoPersona() {
        return "Duenio de vehiculo";
    }

    @Override
    public String toString() {
        return String.format("%s | Cedula: %s | Telefono: %s | Correo: %s | Direccion: %s",
                getNombres(), getCedula(), getTelefono(), getCorreo(), direccion);
    }
}
