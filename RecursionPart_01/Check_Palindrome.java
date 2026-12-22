package RecursionPart_01;

import java.util.Scanner;
public class Check_Palindrome{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
boolean ans=isPal(s,0);
        if(ans==true){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }
    }
    public static boolean isPal(String s,int i){
        //base case
        int n=s.length();
      if(i>=n/2){
          return true;
      }
      if(s.charAt(i)!=s.charAt(n-i-1)){
          return false;
      }
      return isPal(s, i+1);
    }
}
