package HashMap;

import java.util.*;

public class Anagram_String {
    public  static boolean isAnagram(String s,String t){
        if(s.length()!=t.length()){
            return false;
        }
        HashMap<Character,Integer>map=new HashMap<>();
        for(char ch:s.toCharArray()){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        for(char x:t.toCharArray()){
            if(!map.containsKey(x)) return false;
            if(map.containsValue(x)){
                map.put(x,map.getOrDefault(x,0)-1);
                if(map.get(x)<0){
                    return false;
                }
            }
        }
        return true;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Striing s;");
        String s = sc.nextLine();
        System.out.println("Enter the String t:");
        String t = sc.nextLine();

        System.out.println(isAnagram(s,t));
    }

}
