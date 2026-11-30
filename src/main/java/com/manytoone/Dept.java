package com.manytoone;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "dtab")
public class Dept {
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Id
    int id;
    String name;

    public Dept(){

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}
