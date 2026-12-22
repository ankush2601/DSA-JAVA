package Oops;

public class Oops_Inheritance {
    public static void main(String[] args){
     Fish1 s = new Fish1();
     s.eat();
     Animal1 a=new Animal1();
     a.eat();
    }

}

class Animal1{
    String color;
    void eat(){
        System.out.println("eats");
    }
    void breathes(){
        System.out.println("breathes");
    }
}
//Derived class
class Fish1 extends Animal1 {
    int fins;
    void swims(){
        System.out.println("Swims in water");
    }
}



