package com.mapping;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Car {
    @Id
    int cid;
    String name;
    @OneToOne
    Engine e;
public Car(){
}
    public Car(int cid, String name, Engine e){
        this.cid = cid;
        this.name = name;
        this.e = e;
    }
    public int getCid() {
        return cid;
    }

    public void setCid(int cid) {
        this.cid = cid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public Engine getEngine() {
        return e;
    }

    public void setEngine(Engine engine) {
        this.e = engine;
    }

}
