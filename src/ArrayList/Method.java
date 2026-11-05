package ArrayList;
import java.util.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Method {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> l1 = new ArrayList<>();
        l1.add(1);
        l1.add(2);
        l1.add(3);
        l1.add(4);
        l1.add(0,10);
        System.out.println(l1);
        l1.set(1 ,20);
        l1.add(78);
        System.out.println(l1);

        ArrayList<Integer>l3=new ArrayList<>();
    }

}
