package uce.edu.ec.pa.u2.domains.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculos")
public class Vehiculo {
    @Id
    @SequenceGenerator(name = "seq_veh", sequenceName = "seq_veh", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_veh")
    @Column(name = "veh_id")
    private Integer id;
    @Column(name = "veh_placa")
    private String placa;
    @Column(name = "veh_marca")
    private String marca;
    @Column(name = "veh_precio")
    private Double precio;
    @Column(name = "veh_modelo")
    private String modelo;
    @Column(name = "veh_anio_fabricacion")
    private Integer anioFabricacion;
    @Column(name = "veh_fecha_registro")
    private LocalDate fechaRegistro;

    public Vehiculo() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(Integer anioFabricacion) {
        this.anioFabricacion = anioFabricacion;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public String toString() {
        return "Vehiculo [id=" + id + ", placa=" + placa + ", marca=" + marca + ", precio=" + precio + ", modelo="
                + modelo + ", anioFabricacion=" + anioFabricacion + ", fechaRegistro=" + fechaRegistro + "]";
    }
    

}
