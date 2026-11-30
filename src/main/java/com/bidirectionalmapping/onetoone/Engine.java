package com.bidirectionalmapping.onetoone;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity(name = "BiDirectionalEngine")
@Table(name = "engineebi")
public class Engine {
    @Id
    Integer id;
    int cc;
    String type;

    @OneToOne(mappedBy = "e")
    Car c;

    public Car getC() {
        return c;
    }

    public void setC(Car c) {
        this.c = c;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getCc() {
        return cc;
    }

    public void setCc(int cc) {
        this.cc = cc;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    public Engine(){

    }
}
