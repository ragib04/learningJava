package service;

public class Employe{
    private int id;
    private String name;
    private int age;
    private int salary;

    public Employe(int id, String name, int salary, int age){
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.age = age;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getSalary(){
        return salary;
    }
    public int getAge(){
        return age;
    }
    public void setId(int id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;

    }
    public void setSalary(int salary){
        this.salary = salary;
    }
    public void setAge(int age){
        this.age = age;
    }
}
