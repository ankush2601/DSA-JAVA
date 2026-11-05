package JavaSheets;

import java.util.*;

public class Length_String_Single_digit {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int size=sc.nextInt();
        String arr[]=new String[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.next();
        }

        int sum=0;
        //	throw new UnsupportedOperationException("getCodeThroughStrings(String input1)");
        for(int i=0;i<arr.length;i++){
            String s = arr[i].trim();


            sum+=s.length();

        }
        int temp=sum;
        if(temp<10)
        {    System.out.println(sum);
        }
        else{

            while(temp>=10){
                int sum1=0;
                while(temp>0){
                    sum1+=temp%10;
                    temp/=10;
                }
                temp=sum1;
                System.out.println(sum1);
            }

        }

    }

}
