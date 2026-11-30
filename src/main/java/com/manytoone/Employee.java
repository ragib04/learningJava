package com.manytoone;

import com.onetomany.Department;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity()
@Table(name = "tab")
public class Employee {
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Id
    int id;
    String name;
    int sal;

    public String getName() {
        return name;
    }
    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "dept_id")
    private Dept d;

    public Dept getD() {
        return d;
    }

    public void setD(Dept d) {
        this.d = d;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSal() {
        return sal;
    }

    public void setSal(int sal) {
        this.sal = sal;
    }



}
