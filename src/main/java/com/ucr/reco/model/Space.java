package com.ucr.reco.model;

import jakarta.persistence.*;

@Entity//le dice a JPA que esta clase es una tabla en la Base Datos

@Table(name = "tb-space")//define el nombre de la tabla

public class Space {
    @Id// le dice a JPA que ese campo es la llave primaria
    // le dice que el id se genera automáticamente
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String location;
    private String type;
    private Double price;

    public Space() {
    }

    public Space(Integer id, String name, String location, String type, Double price) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.type = type;
        this.price = price;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
