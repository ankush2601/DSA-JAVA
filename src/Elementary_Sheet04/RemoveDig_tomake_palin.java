package Elementary_Sheet04;

import java.util.Scanner;
// Check which number should be removed so that it become palindrome
public class RemoveDig_tomake_palin {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = sc.nextInt();

        // convert int->string
        String s = String.valueOf(num);
        int left=0;
        int right =s.length()-1;
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                if(s.charAt(left+1)==s.charAt(right)){
                    System.out.println(s.charAt(left)-'0');
                }
                else{
                    System.out.println(s.charAt(right)-'0');
                }
            }
            left++;
            right--;
          //  System.out.println("This is already a Palindrome number.");
        }
    }
}
