package String;

import java.util.Scanner;

public class Basics {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s1 = "abc";
        String s2= new String("xyz");
        System.out.println(s1);
           s1.concat("def");
        System.out.println(s1);
        s1=s1.concat("def");
        System.out.println(s1);
    }
}
