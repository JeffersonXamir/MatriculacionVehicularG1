package service;

import model.Duenio;
import model.Vehiculo;
import util.Resultado;
import util.Validador;

import java.time.Year;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class VehiculoService {

    private final List<Vehiculo> vehiculos = new ArrayList<>();
    private final DuenioService duenioService;

    public VehiculoService(DuenioService duenioService) {
        this.duenioService = duenioService;
    }

    public Resultado<Vehiculo> registrarVehiculo(String placa, String marca, String modelo, int anio,
                                                 String tipo, double avaluo, String cedulaDuenio) {
        if (!Validador.esPlacaValida(placa)) {
            return Resultado.error("La placa debe tener el formato ABC1234.");
        }
        if (!Validador.noEsVacio(marca) || !Validador.noEsVacio(modelo)) {
            return Resultado.error("La marca y el modelo son obligatorios.");
        }
        if (anio < 1900 || anio > Year.now().getValue() + 1) {
            return Resultado.error("El anio del vehiculo no es valido.");
        }
        if (avaluo <= 0) {
            return Resultado.error("El avaluo debe ser mayor que cero.");
        }
        if (buscarPorPlaca(placa) != null) {
            return Resultado.error("Ya existe un vehiculo con la placa: " + placa.toUpperCase());
        }

        Duenio duenio = duenioService.buscarPorCedula(cedulaDuenio);
        if (duenio == null) {
            return Resultado.error("No existe un duenio registrado con la cedula: " + cedulaDuenio);
        }

        Vehiculo vehiculo = new Vehiculo(placa.trim(), marca.trim(), modelo.trim(), anio,
                tipo.trim(), avaluo, duenio);
        vehiculos.add(vehiculo);
        return Resultado.ok("Vehiculo registrado correctamente.", vehiculo);
    }

    public Vehiculo buscarPorPlaca(String placa) {
        if (placa == null) {
            return null;
        }
        String placaNormalizada = placa.trim().toUpperCase();
        return vehiculos.stream()
                .filter(v -> v.getPlaca().equals(placaNormalizada))
                .findFirst()
                .orElse(null);
    }

    public List<Vehiculo> listarTodos() {
        return vehiculos.stream()
                .sorted(Comparator.comparing(Vehiculo::getPlaca))
                .toList();
    }
}
