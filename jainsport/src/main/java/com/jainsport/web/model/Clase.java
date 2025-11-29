package com.jainsport.web.model;

import jakarta.persistence.*;

@Entity
@Table(name = "clases")
public class Clase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String dia;

    @Column(nullable = false)
    private String hora;

    @Column(nullable = false)
    private String tipo;

    @Column(nullable = false)
    private String instructor;

    @Column(nullable = false)
    private String duracion;

    @Column(nullable = false)
    private Integer cuposDisponibles;

    @Column(nullable = false)
    private Integer cuposTotal;

    public Clase() {}

    public Clase(String dia, String hora, String tipo, String instructor, String duracion, 
                 Integer cuposDisponibles, Integer cuposTotal) {
        this.dia = dia;
        this.hora = hora;
        this.tipo = tipo;
        this.instructor = instructor;
        this.duracion = duracion;
        this.cuposDisponibles = cuposDisponibles;
        this.cuposTotal = cuposTotal;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getInstructor() {
        return instructor;
    }

    public void setInstructor(String instructor) {
        this.instructor = instructor;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public Integer getCuposDisponibles() {
        return cuposDisponibles;
    }

    public void setCuposDisponibles(Integer cuposDisponibles) {
        this.cuposDisponibles = cuposDisponibles;
    }

    public Integer getCuposTotal() {
        return cuposTotal;
    }

    public void setCuposTotal(Integer cuposTotal) {
        this.cuposTotal = cuposTotal;
    }
}