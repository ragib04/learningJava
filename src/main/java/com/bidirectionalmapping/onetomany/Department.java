package com.bidirectionalmapping.onetomany;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;

@Entity(name = "BidirectionalDepartment")
@Table(name = "deptbid")
public class Department {
    @Id 
    int id;
    String name;
    public Department(){}
    @OneToMany (mappedBy = "d")
    List<Employe> emp;


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Employe> getEmp() {
        return emp;
    }

    public void setEmp(List<Employe> emp) {
        this.emp = emp;
    }

}
