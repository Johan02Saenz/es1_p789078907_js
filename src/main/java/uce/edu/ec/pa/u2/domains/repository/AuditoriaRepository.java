package uce.edu.ec.pa.u2.domains.repository;

import java.util.Optional;

import uce.edu.ec.pa.u2.domains.model.Auditoria;


public interface AuditoriaRepository {

    public void create(Auditoria auditoria);

    public Optional<Auditoria> read(Integer id);

    public void update(Auditoria auditoria);

    public void delete(Integer id);

}
