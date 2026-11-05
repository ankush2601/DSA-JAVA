package ArrayList;

import java.util.*;

public class ComparatorInDes {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter the five String:");
        String arr[]=new String[5];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextLine();
        }
        HashMap<String,Integer>map=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            if(map.containsKey(arr[i])){
                map.put(arr[i],map.get(arr[i])+1);
            }
            else{
                map.put(arr[i],1);
            }
        }
        ArrayList<String>list=new ArrayList<>(map.keySet());
        Collections.sort(list,(a,b)->{
            if(map.get(a)==map.get(b))
                return a.compareTo(b);
            else return map.get(b)-map.get(a);
                }
                );

        for(String x:list){
            System.out.println(x);
        }

    }
}
