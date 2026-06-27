package service;

import model.Duenio;
import org.junit.jupiter.api.Test;
import util.Resultado;

import static org.junit.jupiter.api.Assertions.*;

class DuenioServiceTest {

    @Test
    void registraDuenioConDatosValidos() {
        DuenioService service = new DuenioService();

        Resultado<Duenio> resultado = service.registrarDuenio(
                "0912345678", "Ana Perez", "0991234567", "ana@mail.com", "Guayaquil");

        assertTrue(resultado.isExito());
        assertEquals("0912345678", resultado.getDato().getCedula());
        assertEquals("Ana Perez", service.buscarPorCedula("0912345678").getNombres());
    }

    @Test
    void rechazaCedulaDuplicada() {
        DuenioService service = new DuenioService();
        service.registrarDuenio("0912345678", "Ana Perez", "0991234567", "ana@mail.com", "Guayaquil");

        Resultado<Duenio> resultado = service.registrarDuenio(
                "0912345678", "Carlos Mora", "0987654321", "carlos@mail.com", "Quito");

        assertFalse(resultado.isExito());
        assertTrue(resultado.getMensaje().contains("Ya existe"));
    }

    @Test
    void rechazaCorreoInvalido() {
        DuenioService service = new DuenioService();

        Resultado<Duenio> resultado = service.registrarDuenio(
                "0912345678", "Ana Perez", "0991234567", "correo-invalido", "Guayaquil");

        assertFalse(resultado.isExito());
    }
}
