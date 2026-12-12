package uce.edu.ec.pa.u2.infraestructure.persistence.interceptores;

import java.time.LocalDateTime;

import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import uce.edu.ec.pa.u2.domains.model.Auditoria;
import uce.edu.ec.pa.u2.infraestructure.persistence.repository.AuditoriaRepositoryImpl;

@AuditoriaAnot
@Interceptor
public class AuditoriaInterceptor {

    @Inject
    private AuditoriaRepositoryImpl repo;

    @AroundInvoke
    public Object interceptor(InvocationContext contex) throws Exception {
        Auditoria aud = new Auditoria();
        aud.setFechaEjecucion(LocalDateTime.now());
        long init = System.currentTimeMillis();
        Object result = contex.proceed();
        long fin = System.currentTimeMillis() - init;
        aud.setTiempo(fin);
        aud.setMetodo(contex.getMethod().getName());
        this.repo.create(aud);
        return result;
    }
}
