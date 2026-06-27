package service;

import model.Duenio;
import util.Resultado;
import util.Validador;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class DuenioService {

    private final List<Duenio> duenios = new ArrayList<>();

    public Resultado<Duenio> registrarDuenio(String cedula, String nombres, String telefono,
                                             String correo, String direccion) {
        if (!Validador.esCedulaValida(cedula)) {
            return Resultado.error("La cedula debe tener 10 digitos numericos.");
        }
        if (!Validador.noEsVacio(nombres)) {
            return Resultado.error("Los nombres son obligatorios.");
        }
        if (!Validador.esCorreoValido(correo)) {
            return Resultado.error("El correo no tiene un formato valido.");
        }
        if (buscarPorCedula(cedula) != null) {
            return Resultado.error("Ya existe un duenio con la cedula: " + cedula);
        }

        Duenio duenio = new Duenio(cedula.trim(), nombres.trim(), telefono.trim(), correo.trim(), direccion.trim());
        duenios.add(duenio);
        return Resultado.ok("Duenio registrado correctamente.", duenio);
    }

    public Duenio buscarPorCedula(String cedula) {
        if (cedula == null) {
            return null;
        }
        return duenios.stream()
                .filter(d -> d.getCedula().equals(cedula.trim()))
                .findFirst()
                .orElse(null);
    }

    public List<Duenio> listarTodos() {
        return duenios.stream()
                .sorted(Comparator.comparing(Duenio::getNombres))
                .toList();
    }
}
