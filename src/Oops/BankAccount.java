package Oops;

import java.util.Scanner;

class Bank {
     String name;
     int acc;
     int money;
     Bank(String name,int acc,int money){
         this.acc=acc;
         this.name=name;
         this.money=money;

     }
     Bank(String name ,int acc){
         this.name=name;
         this.acc=acc;
     }
}

public class BankAccount{
     public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         Bank b = new Bank("Ankush ",23);

//         b.name="Ankush chauhan";
//         b.acc=12345;
//         b.money=1200;
System.out.println(b.name);
         Bank b2=new Bank("Radha",23,21341244);


     }
}
