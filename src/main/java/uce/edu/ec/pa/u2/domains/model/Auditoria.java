package uce.edu.ec.pa.u2.domains.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "auditorias")
public class Auditoria {

    @Id
    @SequenceGenerator(name = "seq_aud", sequenceName = "seq_aud", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_aud")
    @Column(name = "aud_id")
    private Integer id;
    @Column(name = "aud_metodo")
    private String metodo;
    @Column(name = "aud_fecha_hora_ejecucion")
    private LocalDateTime fechaEjecucion;
    @Column(name = "aud_tiempo_ejecucion")
    private Long tiempo;
    public Auditoria() {
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getMetodo() {
        return metodo;
    }
    public void setMetodo(String metodo) {
        this.metodo = metodo;
    }
    public LocalDateTime getFechaEjecucion() {
        return fechaEjecucion;
    }
    public void setFechaEjecucion(LocalDateTime fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }
    public Long getTiempo() {
        return tiempo;
    }
    public void setTiempo(Long tiempo) {
        this.tiempo = tiempo;
    }
    @Override
    public String toString() {
        return "Auditoria [id=" + id + ", metodo=" + metodo + ", fechaEjecucion=" + fechaEjecucion + ", tiempo="
                + tiempo + "]";
    }



    

}
