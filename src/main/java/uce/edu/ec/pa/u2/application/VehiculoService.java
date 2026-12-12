package uce.edu.ec.pa.u2.application;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.u2.domains.model.Vehiculo;
import uce.edu.ec.pa.u2.infraestructure.persistence.interceptores.AuditoriaAnot;
import uce.edu.ec.pa.u2.infraestructure.persistence.repository.VehiculoRepositoryImpl;

@ApplicationScoped
@Transactional
public class VehiculoService {
    @Inject
    private VehiculoRepositoryImpl repo;

    @AuditoriaAnot
    public void registrar(Vehiculo vehiculo) {
        vehiculo.setFechaRegistro(LocalDate.now());
        this.repo.create(vehiculo);
        System.out.println("[VehiculoService] El vehiculo se ha registrado correctamente");
    }

    @AuditoriaAnot
    public Optional<Vehiculo> consultar(Integer id) {
        return this.repo.read(id);
    }

    @AuditoriaAnot
    public void actualizar(Vehiculo vehiculo) {
        this.repo.update(vehiculo);
        System.out.println("[VehiculoService] El vehiculo se ha actualizado correctamente");

    }

    @AuditoriaAnot
    public void eliminar(Integer id) {
        this.repo.delete(id);
        System.out.println("[VehiculoService] El vehiculo se ha eliminado correctamente");
    }

    @AuditoriaAnot
    public Vehiculo consultarPlaca(String placa) {
        Optional<Vehiculo> obj = this.repo.readByPlaca(placa);
        Vehiculo v = obj.isEmpty() ? null : obj.get();
        return v;
    }

    @AuditoriaAnot
    public List<Vehiculo> consultarPrecioMayor(Double precio) {
        return this.repo.readPrecioMayor(precio);
    }

    @AuditoriaAnot
    public List<Vehiculo> consultarFiltros(String marcaP, String modeloP, Integer anioP, Double precioP) {
        return this.repo.readFiltros(marcaP, modeloP, anioP, precioP);

    }
}
