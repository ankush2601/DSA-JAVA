package Oops;

public class Constructors {
    public static void main(String[] args){
     Student s1 = new Student("Ankush Chauhan",12);
     System.out.println("My name is:"+s1.name);
        System.out.println("My roll number is:"+s1.roll);
    }
}

class Student{
    String name;
    int roll;
    Student(String s,int b) {
        System.out.println("GLA University");
         name=s;
        roll=b;
    }

}