package uce.edu.ec.pa.u2;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import uce.edu.ec.pa.u2.application.VehiculoService;
import uce.edu.ec.pa.u2.domains.model.Vehiculo;

@QuarkusMain
public class Main implements QuarkusApplication {

    @Inject
    private VehiculoService vehiculoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class, args);
    }

    @Override
    public int run(String... args) throws Exception {
        System.out.println("[Main] Funciono");
        System.out.println("----------------------------------------------------------------");
        Vehiculo v1 = new Vehiculo();
        v1.setMarca("chevrolet");
        v1.setPlaca("ppq4321");
        v1.setPrecio(30000.0);
        v1.setAnioFabricacion(2026);
        v1.setModelo("Camaro");
        this.vehiculoService.registrar(v1);
         System.out.println("Vehiculo encontrado por placa ppa4321" +
        this.vehiculoService.consultarPlaca("ppa4321").toString());
         this.vehiculoService.consultarPrecioMayor(10000.0).forEach(System.out::println);
        this.vehiculoService.consultarFiltros(null, null, null, null).forEach(System.out::println);
        System.out.println("----------------------------------------------------------------");
        this.vehiculoService.consultarFiltros(null, "alguno", 2023, null).forEach(System.out::println);
        System.out.println("----------------------------------------------------------------");
        this.vehiculoService.consultarFiltros("nissan", "alguno", 2023, 30000.0).forEach(System.out::println);

        return 0;
    }

}
