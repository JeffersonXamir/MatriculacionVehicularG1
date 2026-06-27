
package service;


public class ServiceLocator {
    
    private static final DuenioService duenioService = new DuenioService();
    private static final VehiculoService vehiculoService = new VehiculoService(duenioService);
    private static final MatriculaService matriculaService = new MatriculaService(vehiculoService);
 
    private ServiceLocator() {}
 
    public static DuenioService getDuenioService() {
        return duenioService;
    }

    public static VehiculoService getVehiculoService() {
        return vehiculoService;
    }

    public static MatriculaService getMatriculaService() {
        return matriculaService;
    }
}
