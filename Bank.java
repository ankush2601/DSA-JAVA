import java.util.*;
public class Bank{
    public static void main(String[] args){
BankAcc b1 = new BankAcc("Ankush","57100120202",100000);
    System.out.println(b1.getAccountHolderName());
        System.out.println(b1.getAccountNumber());
        System.out.println(b1.getBalance());
        b1.checkBalance();                               // balance check krlo
        System.out.println("Get balance: "+b1.getBalance());
        b1.setBalance(1200);                                 // balance 1200 set kar diya
        System.out.println("Get balance: "+b1.getBalance());     //Get Balance: 1200

        b1.setAccountHolderName("Yash Yadav");                   //name set ho gya
        System.out.println("Get balance: "+b1.getAccountHolderName());   //name print bhi ho gya

    }
}

class BankAcc{
   private String accountHolderName;
   private String accountNumber;
   private double balance;


   //Constructor
    public BankAcc(String accountHolderName,String accountNumber,double balace){
        this.accountHolderName=accountHolderName;
        this.balance=balace;
        this.accountNumber=accountNumber;
    }
    //Getters
    public String getAccountHolderName(){
        return accountHolderName;
    }
    public String getAccountNumber(){
        return accountNumber;
    }
    public double getBalance(){
        return balance;
    }


    //setters
    public void setBalance(double balance ){
        if(balance>=0){
            this.balance=balance;
        }
        else{
            System.out.println("Invalid balance.");
        }
    }
    public void setAccountHolderName(String accountHolderName){
        this.accountHolderName=accountHolderName;
    }


    //method to deposite moneyyy
    public void deposit(double amount){
        if (amount > 0){
            balance+=amount;
            System.out.println("Successfully deposite:"+ amount);
            System.out.println("Current Balance:"+balance);
        }
        else{
            System.out.println("Invaid deposite amount");
        }

    }

    //method to withdral
    public void withdraw(double amount){
        if(amount>0){
            balance-=amount;
            System.out.println(amount+" is successfully debited.");
            System.out.println("Net Balance is:"+balance);
        }
        else{
            System.out.println("Invalid withdrawl amount..");
        }


    }
    //method to check balance
    public void checkBalance(){
        System.out.println("Balnc:"+balance);
    }





}
