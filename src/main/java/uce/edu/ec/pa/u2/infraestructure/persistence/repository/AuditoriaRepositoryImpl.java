package uce.edu.ec.pa.u2.infraestructure.persistence.repository;

import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import uce.edu.ec.pa.u2.domains.model.Auditoria;
import uce.edu.ec.pa.u2.domains.model.Vehiculo;
import uce.edu.ec.pa.u2.domains.repository.AuditoriaRepository;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Auditoria auditoria) {
        this.entityManager.persist(auditoria);
    }

    @Override
    public Optional<Auditoria> read(Integer id) {
        return Optional.ofNullable(this.entityManager.find(Auditoria.class, id));

    }

    @Override
    public void update(Auditoria auditoria) {
        this.entityManager.merge(auditoria);
    }

    @Override
    public void delete(Integer id) {
         this.entityManager.remove(read(id).get());
    }

}
