package MidTerm;

import java.util.HashMap;
import java.util.Scanner;

public class Valid_Anagram {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter First:");
        String s=sc.nextLine();
        System.out.println("Enter Second:");
        String t=sc.nextLine();
        HashMap<Character,Integer>map=new HashMap<>();
        boolean isP=false;
        for(char ch:s.toCharArray()){
            if(map.containsKey(ch)==true){
                map.put(ch,map.getOrDefault(ch,0)+1);
            }
            else{
                map.put(ch,1);
            }
        }
        for(char x:t.toCharArray()){
            if(map.containsKey(x)==false){
                isP=false;
                break;
            }
            //if(map.containsKey(x)==true) {
                map.put(x, map.getOrDefault(x, 0) - 1);
            //}
            if(map.get(x)<0){
                isP=true;
                break;
            }
            if(map.get(x)==0){
                isP=true;
                break;
            }
        }
        System.out.println(isP);
    }
}
