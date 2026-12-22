package HashMap;
import java.util.*;
public class Basics_Syntax {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        HashMap<String ,String > map= new HashMap<>();
        for(int i=0;i<size;i++){
            map.put(sc.next(),sc.nextLine());
        }

        System.out.println(map);
        System.out.println("Print using the loop");

        for(String x:map.keySet()){
            System.out.println(x+" "+map.get(x));
        }
        if(map.containsKey("China")){
            System.out.println(map.get("Chaina"));
        }
    }




}
