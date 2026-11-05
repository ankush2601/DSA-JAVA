import java.util.*;
public class Weight_String {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        for(char ch='a';ch<='z';ch++){
            int ch2 =(int)ch-(int)'a'+1;

            System.out.print(ch+":"+(int)ch2+", ");


        }
        System.out.println();
        String s = "i am ankush";
        String ar[] = s.split(" ");
        for(int i=0;i<ar.length;i++){
            System.out.print(ar[i]+" ");
        }
    }

}
