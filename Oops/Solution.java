package Oops;

import javax.swing.plaf.basic.BasicInternalFrameTitlePane;
import java.util.Scanner;
//
// class Student{
//    int age ;
//    String name;
//    int roll;
//
//
//}
//public class Solution {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        Student s = new Student();
//        s.name="Ankush Chauhan";
//        System.out.println(s.name);
//        s.age=20;
//        System.out.println("My age is: "+s.age);
//    }
//
//}





//use of getter and setter
class Pen{
    private String color;
    int tip;

    String getColor(){
        return this.color;
    }
    int gettip(){
        return this.tip;
    }
    void setColor(String newcolor){
        this.color=newcolor;
    }
    void setTip(int newTip){
        this.tip=newTip;
    }

}
public class Solution{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Pen p=new Pen();
        p.tip=3;
        p.setColor("Blue");
        System.out.println(p.getColor());

      p.setTip(324);
      System.out.println(p.gettip());
//        p.setTip(45);
    }
}