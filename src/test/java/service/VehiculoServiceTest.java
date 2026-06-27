package service;

import model.Vehiculo;
import org.junit.jupiter.api.Test;
import util.Resultado;

import static org.junit.jupiter.api.Assertions.*;

class VehiculoServiceTest {

    @Test
    void registraVehiculoAsociadoAUnDuenio() {
        DuenioService duenioService = new DuenioService();
        duenioService.registrarDuenio("0912345678", "Ana Perez", "0991234567", "ana@mail.com", "Guayaquil");
        VehiculoService vehiculoService = new VehiculoService(duenioService);

        Resultado<Vehiculo> resultado = vehiculoService.registrarVehiculo(
                "GBA1234", "Toyota", "Corolla", 2022, "automovil", 18000, "0912345678");

        assertTrue(resultado.isExito());
        assertEquals("GBA1234", resultado.getDato().getPlaca());
        assertEquals("Ana Perez", resultado.getDato().getDuenio().getNombres());
    }

    @Test
    void rechazaVehiculoSinDuenioRegistrado() {
        VehiculoService vehiculoService = new VehiculoService(new DuenioService());

        Resultado<Vehiculo> resultado = vehiculoService.registrarVehiculo(
                "GBA1234", "Toyota", "Corolla", 2022, "automovil", 18000, "0912345678");

        assertFalse(resultado.isExito());
        assertTrue(resultado.getMensaje().contains("No existe"));
    }
}
