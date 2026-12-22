package Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class Non_RepeatingChar {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String s = sc.next();
        isUnique(s);




    }
    public static void isUnique(String s){
        Queue<Character> q = new LinkedList<>();
        int fre[] = new int[26];
        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            q.add(ch);
            fre[ch - 'a']++;   //update when we reach to same character
            while (!q.isEmpty() && fre[q.peek() - 'a'] > 1) {
                q.poll();
            }
            if (q.isEmpty()) {
                System.out.println(-1 + " ");
                continue;
            }
            System.out.println(q.peek() + " ");
        }
    }
}
