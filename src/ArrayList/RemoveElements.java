package ArrayList;
import java.util.*;

//Write a method that takes an ArrayList<String> and removes all strings that have length less than 3.
public class RemoveElements{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        ArrayList<String> l3= new ArrayList<>();
        for(int i=0;i<5;i++){
           String str = sc.nextLine();
           l3.add(str);
        }
        for(int i=0;i<l3.size();i++){
            String s= l3.get(i);
            if(s.length()<3){
                l3.remove(i);
                i--;

            }
        }
        System.out.println(l3);

    }
}

