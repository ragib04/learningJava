package com.mapping;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Engine {
    @Id
    int eid;
    String type;
    int cc;
    Engine(int id, String type, int cc){
        eid= id;
        this.type = type;
        this.cc = cc;

    }
    public Engine() {
    }
    public int getEid() {
        return eid;
    }

    public void setEid(int eid) {
        this.eid = eid;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getCc() {
        return cc;
    }

    public void setCc(int cc) {
        this.cc = cc;
    }
}
