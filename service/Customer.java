package service;

import java.util.ArrayList;

class Customerd{
    String email;
    String first;
    String last;
    Customerd(String email,String first,String last){
      this.email=email;
      this.first=first;
      this.last=last;
    }
}
public class Customer {
    public static ArrayList<Customerd> customerList=new ArrayList<>();
    public static void createAccountData(String email,String first,String last){
     customerList.add(new Customerd(email,first,last));
    }
    public static void customerDetails(){
    for(Customerd a:customerList){
        System.out.println("email Address: "+a.email);
        System.out.println("First Name: "+a.first);
         System.out.println("Last Name: "+a.last);
         System.out.println("------------------------------");
    }
    }
}
