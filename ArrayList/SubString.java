package ArrayList;

import java.util.Scanner;

public class SubString {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String str= sc.nextLine();
        String substr="";
        for(int i=0;i<str.length();i++){
           for(int j=i;j<str.length();j++){
               substr=str.substring(i,j+1);
               if(substr.length()>3) {
                   System.out.println(substr);
               }

            }

        }
    }
}
