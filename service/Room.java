package service;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;
class Roomc{
    public int roomNo;
    public int price;
    public int bed;
    Roomc(int roomNo,int price,int bed){
     this.roomNo=roomNo;
     this.price=price;
     this.bed=bed;
    }
    public static void dis(Roomc a){
         System.out.println("Room No : "+a.roomNo);
            System.out.println("Price Per Night : "+a.price);
            System.out.println("Room Type : "+a.bed+" bed");
    }
}
class Reserve{
    public String email;
    public String checkIn;
    public String checkOut;
    public int roomNo;
    Reserve(String email,String checkIn,String checkOut,int roomNo){
        this.email=email;
        this.checkIn=checkIn;
        this.checkOut=checkOut;
        this.roomNo=roomNo;
    }
    public static void displayReservation(Reserve a){
         System.out.println("Reserved by :"+a.email);
         System.out.println("ChechIn Date :"+a.checkIn);
         System.out.println("CheckOut Date:"+a.checkOut);
         System.out.println("Room Number :"+a.roomNo);
    }
}

public class Room {
    public static ArrayList<Roomc> availroomList=new ArrayList<>();
    public static ArrayList<Reserve> reservationList=new ArrayList<>();
    public static ArrayList<Roomc> freeRooms=new ArrayList<>();
    static Scanner s=new Scanner(System.in);
    public static void reserveRoomData(String email,String checkIn,String checkOut,int roomNo){
    reservationList.add(new Reserve(email, checkIn, checkOut, roomNo));
    for(Roomc a:freeRooms){
         if(a.roomNo==roomNo){
            freeRooms.remove(a);
         }
    }
    System.out.println("Room "+roomNo+" has been reserved Successfully!!!!");
    }
    public static void viewReservation(){
        for(Reserve a:reservationList){
Reserve.displayReservation(a);
        }
    }
    public static void viewRoom(){
        for(Roomc a:availroomList){
           Roomc.dis(a);
        }
     
    }
    public static void viewCustomerReservation(String mail){
       
       for(Reserve a:reservationList){
        if(a.email.equals(mail)){
            Reserve.displayReservation(a);
            return;
        }
       }
       System.out.println("you didn't make any reservations");
    }
    public static void addRoomDetails(int num,int price,int roomType){
           availroomList.add(new Roomc(num,price,roomType));
           freeRooms.add(new Roomc(num,price,roomType));
    }
     public static void displayFreeRooms(String cid,String cod){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        for(Reserve a: reservationList){

             LocalDate date1 = LocalDate.parse(cid, formatter);
              LocalDate date2 = LocalDate.parse(a.checkOut, formatter);
              if(date2.isBefore(date1)){
               for(Roomc b:availroomList){
                if(a.roomNo==b.roomNo){
                    freeRooms.add(b);
                }
               }
              }
        }
        for(Roomc a:freeRooms){
           System.out.println("Room No : "+a.roomNo);
            System.out.println("Price Per Night : "+a.price);
            System.out.println("Room Type : "+a.bed+" bed");
        }
    }
}
