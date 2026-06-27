
package util;

public class Validador {
    
    // RF1: correo con formato válido
    public static boolean esCorreoValido(String correo) {
        if (correo == null || correo.trim().isEmpty()) return false;
        return correo.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$");
    }
 
    // Cédula ecuatoriana: 10 dígitos numéricos
    public static boolean esCedulaValida(String cedula) {
        if (cedula == null) return false;
        return cedula.matches("\\d{10}");
    }

    public static boolean esPlacaValida(String placa) {
        if (placa == null) return false;
        return placa.trim().toUpperCase().matches("[A-Z]{3}\\d{4}");
    }
 
    // Campo obligatorio no vacío
    public static boolean noEsVacio(String valor) {
        return valor != null && !valor.trim().isEmpty();
    }
 
    public static boolean esMontoValido(double monto) {
        return monto > 0;
    }
}
