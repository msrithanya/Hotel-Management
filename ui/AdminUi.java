package ui;

import java.util.Scanner;

import service.Customer;
import service.Room;

public class AdminUi {
   static Scanner s=new Scanner(System.in);
public static void showAdminUi(){
  while(true){
System.out.println("----------------------------------------");
      System.out.println("1:View all Customer");
       System.out.println("2:view all Reservations");
        System.out.println("3:view rooms");
        System.out.println("4:Add rooms");
        System.out.println("5:Back to main");
          System.out.println("----------------------------------------");
        System.out.print("enter Your Option:");
        int input=s.nextInt();
        switch(input){
            case 1:
            Customer.customerDetails();
            break;
            case 2:
            Room.viewReservation();
            break;
            case 3:
            Room.viewRoom();
            break;
            case 4:
            addRoom();
            break;
            case 5:
            return;
            default:
            System.out.println("enter valid Number");
         
    }
  }
}
public static void addRoom(){
   char c='y';
   while(c=='y'){
       System.out.println("Enter Room Number");
       int num=s.nextInt();
       System.out.println("Enter price per Night");
       int price=s.nextInt();
       System.out.println("Room Type 1 bed or 2 bed");
       int roomType=s.nextInt();
       s.nextLine();
        Room.addRoomDetails(num, price, roomType);
       System.out.println("Could u like to add Another Room ");
       c=s.nextLine().charAt(0);
   }
}
}
