package Elementary_Sheet04;

import java.util.*;

public class NonPrime_IndexSum {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int input2=sc.nextInt();    //size of array
        int input1[]=new int[input2];
        for(int i=0;i<input2;i++){
            input1[i]=sc.nextInt();
        }

        //convert array to ArrayList

        ArrayList<Integer>list=new ArrayList<>();
        for(int i=0;i<input2;i++){
            list.add(input1[i]);
        }
        for(int i=0;i<list.size();i++){
            boolean isPrime=true;
            for(int j=2;j<i;j++){
                if(i%j==0){
                    isPrime=false;
                    break;
                }
            }
            if(isPrime){
                list.set(i,0);
            }
        }
        int sum=input1[0]+input1[1];       //yeh add non kiye than it's index will be considered as prime =>  ok babu!
        for(int x:list){
            sum+=x;
        }
        System.out.println("Total sum of Non-Prime index is:"+sum);

    }
}
