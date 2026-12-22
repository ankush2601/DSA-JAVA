package HashMap;
//sort according to frequency if fre same then by  using lexiographically

//  input: s="i love my india love"
// output: ["love","i","india","my"]

import java.util.*;

public class FreEachWord {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String:");
        String s=sc.nextLine();
        String[] arr=s.trim().split(" ");
        System.out.println("String is:"+s);

        HashMap<String,Integer>map=new HashMap<>();
//
//        for(String str:arr){
//            if(map.containsKey(str)==true){
//                map.put(str,map.get(str,0)+1);
//            }


        for(int  i=0;i< arr.length;i++){

                map.put(arr[i],map.getOrDefault(arr[i],0)+1);

        }
        System.out.println(map);
        //arraylist of key
        ArrayList<String>list=new ArrayList<>(map.keySet());

        //sorting according to the lexiographically and frequency respectively

        Collections.sort(list,(a,b)->{
            if(map.get(a).equals(map.get(b))){
                return a.compareTo(b);
            }
            else{
                return map.get(b)-map.get(a);
            }
        });
       ArrayList<String>li=new ArrayList<>();
        for(String x:list){
            li.add(x);

        }

                System.out.println(li);
    }
}
