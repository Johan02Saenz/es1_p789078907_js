package uce.edu.ec.pa.u2.domains.repository;

import java.util.List;
import java.util.Optional;

import uce.edu.ec.pa.u2.domains.model.Vehiculo;

public interface VehiculoRepository {

    public void create(Vehiculo vehiculo);

    public Optional<Vehiculo> read(Integer id);

    public void update(Vehiculo vehiculo);

    public void delete(Integer id);

    public Optional<Vehiculo> readByPlaca(String placa);

    public List<Vehiculo> readPrecioMayor(Double precio);

    public List<Vehiculo> readFiltros(String marca, String modelo, Integer anio, Double precio);
}
