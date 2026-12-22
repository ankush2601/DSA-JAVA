package HashSet;

import java.util.HashSet;
import java.util.Scanner;

public class LongestSubstring {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String s = sc.nextLine();

        System.out.println("Required substring is:"+longSubString(s));  //substring function calling
        System.out.println("Length of the longest substring is: "+len_Of_SubString(s));
        System.out.println("Length of the longest substring is: "+lengthOfLongestSubstring(s) );
    }
    public static String longSubString(String s){
        int left=0;
        int max=0;
        HashSet<Character>set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(set.contains(ch)){
                set.remove(ch);
                left++;
            }
            set.add(ch);
        }
        String ans ="";
        for(char x:set){
            ans+=x;
        }
        return ans;
    }
    public static int len_Of_SubString(String s){
        int left=0;
        int max=0;
        HashSet<Character>set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(set.contains(ch)){
                set.remove(ch);
                left++;

            }

            set.add(ch);
        }

        String str="";
        for(int a:set){
            str+=a;

        }
        int n=s.length();
        return set.size();


    }
    public static int lengthOfLongestSubstring(String s) {
        HashSet<Character> seen = new HashSet<>();
        int left = 0;
        int maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            while(seen.contains(s.charAt(right))){
                seen.remove(s.charAt(left));
                left++;
            }

            seen.add(s.charAt(right));
            for(char a:seen){                                               //loop
                System.out.print(a+" ");
            }
            System.out.println();
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}

