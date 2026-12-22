package Oops;

public class Non_Parameterized__constructor {
public static void main(String[] args) {
    Student1 s1 = new Student1();
    Student1 s2 = new Student1("Ankush");
    System.out.println(s2.name);
    Student1 s3 = new Student1(12);
    System.out.println(s3.roll);
    Student s4 = new Student("Yash",54);
    System.out.println("My name is:"+s4.name+".My roll number is: "+ s4.roll);

    
    }
}
class Student1{
    String name;
    int roll;

    Student1() {                                                      //Non-Parameterized
        System.out.println("Non-Parameterized constructor...");
    }

    Student1(String name){
        this.name=name;

    }
    Student1(int roll){
        this.roll=roll;
    }
    Student1(String name ,int roll){
        this.name = name;
        this.roll = roll;
    }
}
