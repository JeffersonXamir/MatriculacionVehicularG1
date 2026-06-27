
package util;

public class Resultado<T> {
    
    private final boolean exito;
    private final String mensaje;
    private final T dato;
 
    private Resultado(boolean exito, String mensaje, T dato) {
        this.exito = exito;
        this.mensaje = mensaje;
        this.dato = dato;
    }
 
    public static <T> Resultado<T> ok(String mensaje, T dato) {
        return new Resultado<>(true, mensaje, dato);
    }
 
    public static <T> Resultado<T> ok(String mensaje) {
        return new Resultado<>(true, mensaje, null);
    }
 
    public static <T> Resultado<T> error(String mensaje) {
        return new Resultado<>(false, mensaje, null);
    }
 
    public boolean isExito()   { return exito; }
    public String getMensaje() { return mensaje; }
    public T getDato()         { return dato; }
}
