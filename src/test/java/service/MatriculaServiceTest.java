package service;

import model.Matricula;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import util.Resultado;

import java.time.Year;

import static org.junit.jupiter.api.Assertions.*;

class MatriculaServiceTest {

    private MatriculaService matriculaService;

    @BeforeEach
    void setUp() {
        DuenioService duenioService = new DuenioService();
        duenioService.registrarDuenio("0912345678", "Ana Perez", "0991234567", "ana@mail.com", "Guayaquil");
        VehiculoService vehiculoService = new VehiculoService(duenioService);
        vehiculoService.registrarVehiculo("GBA1234", "Toyota", "Corolla", 2022, "automovil", 18000, "0912345678");
        matriculaService = new MatriculaService(vehiculoService);
    }

    @Test
    void registraMatriculaPendienteConTotalCalculado() {
        Resultado<Matricula> resultado = matriculaService.registrarMatricula("GBA1234", Year.now().getValue());

        assertTrue(resultado.isExito());
        assertEquals("PENDIENTE", resultado.getDato().getEstado());
        assertEquals(205.0, resultado.getDato().calcularTotal());
    }

    @Test
    void rechazaMatriculaDuplicadaParaMismaPlacaYPeriodo() {
        int periodo = Year.now().getValue();
        matriculaService.registrarMatricula("GBA1234", periodo);

        Resultado<Matricula> resultado = matriculaService.registrarMatricula("GBA1234", periodo);

        assertFalse(resultado.isExito());
    }

    @Test
    void pagaMatriculaCuandoMontoCoincideConSaldo() {
        Resultado<Matricula> registro = matriculaService.registrarMatricula("GBA1234", Year.now().getValue());
        Matricula matricula = registro.getDato();

        Resultado<Matricula> pago = matriculaService.pagarMatricula(
                matricula.getNumero(), matricula.getSaldoPendiente());

        assertTrue(pago.isExito());
        assertTrue(matricula.estaPagado());
        assertEquals(0, matricula.getSaldoPendiente());
    }

    @Test
    void rechazaPagoMayorAlSaldoPendiente() {
        Resultado<Matricula> registro = matriculaService.registrarMatricula("GBA1234", Year.now().getValue());
        Matricula matricula = registro.getDato();

        Resultado<Matricula> pago = matriculaService.pagarMatricula(
                matricula.getNumero(), matricula.getSaldoPendiente() + 1);

        assertFalse(pago.isExito());
    }
}
