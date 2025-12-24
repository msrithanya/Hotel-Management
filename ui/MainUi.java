package ui;
import service.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
public class MainUi {
    static Scanner s=new Scanner(System.in);
    Room roomobj =new Room();
    
    Customer cusobj=new Customer();
    public static void showMainmenu(){
        while(true){
System.out.println("----------------------------------------");
      System.out.println("1:Reserve or Find Room");
       System.out.println("2:See Reservations");
        System.out.println("3:Create Account");
        System.out.println("4:Admin Login");
        System.out.println("5:Exit");
        System.out.println("----------------------------------------");
        System.out.print("enter Your Option:");
        int input=s.nextInt();
        switch(input){
            case 1:
            reserveRoom();
            break;
            case 2:
             s.nextLine();
            viewMyReservation();
            break;
            case 3:
             s.nextLine();
            createAccount();
            break;
            case 4:
            AdminUi.showAdminUi();
            break;
            case 5:
             System.out.println("Exiting program. Goodbye!");
            System.exit(0);
            default:
            System.out.println("Enter Valid Input");    
        }
        }
    }
     
    public static  String createAccount(){
       System.out.println("Enter Your mailId");
       String mail=s.nextLine();
       System.out.println("Enter Your First Name");
       String first=s.nextLine();
       System.out.println("Enter Your Last Name");
       String last=s.nextLine();
       Customer.createAccountData(mail,first,last);
       return mail;
    }
    public static void reserveRoom(){
          s.nextLine();
          String email = null;
          if(Room.availroomList.size()!=0){
             DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
 System.out.println("enter check-in date(dd-mm-yyyy)");
       String cid=s.nextLine();
       try {
            LocalDate date = LocalDate.parse(cid, formatter);
            System.out.println("Valid Date: " + date);

        } catch (DateTimeParseException e) {
            System.out.println("Invalid Date!");
            return;
        }
       System.out.println("enter check-out date(dd-mm-yyyy)");
       String cod=s.nextLine();
       Room.viewRoom();
        try {
            LocalDate date = LocalDate.parse(cod, formatter);
            System.out.println("Valid Date: " + date);


        } catch (DateTimeParseException e) {
            System.out.println("Invalid Date!");
            return;
        }
       System.out.println("would u like to reserve room(y/n)");
       char c=s.nextLine().charAt(0);
       if(c=='y'){
           System.out.println("do u have Account(y/n)");
           char c2=s.nextLine().charAt(0);
           if(c2=='y'){
            System.out.println("enter your mailID");
             email=s.nextLine();
           }
           else{
            email=createAccount();
           }
       }
       else{
            return;
       }
       System.out.println("what roomNo you want to reserve");
       int roomno=s.nextInt();
       Room.reserveRoomData(email,cid,cod,roomno);
          }
          else{
            System.out.println("Admin needs to add room to Reserve");
          }
      
    }
    public static void viewMyReservation(){

        System.out.println("enter you mailid");
        String mail=s.nextLine();
        Room.viewCustomerReservation(mail);
    }
    }

