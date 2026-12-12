package uce.edu.ec.pa.u2.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import uce.edu.ec.pa.u2.domains.model.Vehiculo;
import uce.edu.ec.pa.u2.domains.repository.VehiculoRepository;

@ApplicationScoped
public class VehiculoRepositoryImpl implements VehiculoRepository {
    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Vehiculo vehiculo) {
        this.entityManager.persist(vehiculo);
    }

    @Override
    public Optional<Vehiculo> read(Integer id) {
        return Optional.ofNullable(this.entityManager.find(Vehiculo.class, id));

    }

    @Override
    public void update(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @Override
    public void delete(Integer id) {
        this.entityManager.remove(read(id).get());
    }

    @Override
    public Optional<Vehiculo> readByPlaca(String placa) {
        TypedQuery<Vehiculo> query = this.entityManager.createQuery("Select v from Vehiculo v where v.placa=:placaV",
                Vehiculo.class);
        query.setParameter("placaV", placa);
        Optional<Vehiculo> vehOpt = Optional.ofNullable(query.getResultList().get(0));
        return vehOpt;

    }

    @Override
    public List<Vehiculo> readPrecioMayor(Double precio) {
        Query query = this.entityManager.createNativeQuery("Select * from vehiculos v where v.veh_precio > :precio ",
                Vehiculo.class);
        query.setParameter("precio", precio);
        return query.getResultList();
    }

    @Override
    public List<Vehiculo> readFiltros(String marcaP, String modeloP, Integer anioP, Double precioP) {
        CriteriaBuilder myBuilder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Vehiculo> myQuery = myBuilder.createQuery(Vehiculo.class);

        Root<Vehiculo> entidad = myQuery.from(Vehiculo.class);
        List<Predicate> condiciones = new ArrayList<>();
        if (marcaP != null) {
            condiciones.add(myBuilder.equal(entidad.get("marca"), marcaP));
        }

        if (modeloP != null) {
            condiciones.add(myBuilder.like(entidad.get("modelo"), modeloP));
        }

        if (anioP != null) {
            condiciones.add(myBuilder.greaterThanOrEqualTo(entidad.get("anioFabricacion"), anioP));
        }

        if (precioP != null) {
            condiciones.add(myBuilder.lessThanOrEqualTo(entidad.get("precio"), precioP));
        }

        myQuery.select(entidad).where(condiciones);
        TypedQuery<Vehiculo> query = this.entityManager.createQuery(myQuery);

        return query.getResultList();
    }

}
