package fruitapplication;

public class Fruit {
    private String name;
   private String taste;

    public Fruit(String name, String taste){
        super();
        this.name = name;
        this.taste = taste;
    }
    public String getName(){
        return name;
    }
    public String getTaste(){
        return taste;
    }
   public void setName(String name, String taste){
        this.name = name;
        this.taste = taste;
    }

}
