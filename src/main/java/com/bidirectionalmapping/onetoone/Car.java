package com.bidirectionalmapping.onetoone;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity(name = "BiDirectionalCar")
@Table(name = "CarBi")
public class Car {
    @Id
    Integer id;
    String name;

    @OneToOne
    Engine e;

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

    public Engine getE() {
        return e;
    }

    public void setE(Engine e) {
        this.e = e;
    }
    public Car(){}

}
