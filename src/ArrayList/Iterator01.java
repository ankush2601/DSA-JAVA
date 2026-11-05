package ArrayList;
import java.util.*;
//import java.util.Scanner;

public class Iterator01 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<Integer>list=new ArrayList<>();
        for(int i=0;i<n;i++){

            list.add(sc.nextInt());

        }


        Iterator<Integer> it=list.iterator();
        while(it.hasNext()){
            System.out.print(it.next()+" ");
        }



    }
}
