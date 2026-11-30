package fruitapplication;

import java.sql.SQLException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        Scanner sc = new Scanner(System.in);
        Bag b1 = new Bag();
        boolean flag  = true;
        while(flag){
            System.out.println(".......Welcome.........");
            System.out.println("1.Add fruit\n2search Fruit\n3remove fruit\n4List of Fruit\n5 exit");

            System.out.println("chose the option");
            int opt = sc.nextInt();
            switch (opt){
                case 1:
                {
                    b1.addfruit();
                }
                break;
                case 2:{
                    b1.searchfruit();
                }
                break;
                case 3:{
                    b1.removefruit();
                }
                break;
                case 4:{
                    b1.listoffruit();
                }
                break;
                case 5:{
                    System.out.println("click \n1.continue\n2.stop");
                    int n = sc.nextInt();
                    if(n == 2) flag = false;
                    break;
                }
                default:
                    System.out.println("not found");
            }
        }
    }
}
