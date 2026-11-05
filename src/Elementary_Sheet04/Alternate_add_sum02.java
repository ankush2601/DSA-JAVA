package Elementary_Sheet04;

import java.util.Scanner;

public class Alternate_add_sum02 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int input1=sc.nextInt();
        int input2=sc.nextInt();


        int sum = input1;
        int x = 1;
        int i=1;


        while(input1>=i) {
            if (input2 == 1) {
                if (x % 2 != 0)
                    sum -= (input1 - i);
                else
                    sum += (input1 - i);
            } else if (input2 == 2) {
                if (x % 2 != 0)
                    sum += (input1 - i);
                else
                    sum -= (input1 - i);
            }
            x++;
            i++;
            System.out.print(sum+" ");
        }


        System.out.println();
        System.out.println("Final ans is:"+sum);


    }

}
