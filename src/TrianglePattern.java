import java.util.*;
public class TrianglePattern {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the rows:");
        int row = sc.nextInt();
        System.out.println("Enter the cols:");
       // int col= sc.nextInt();
        int c=10;
        for(int i=1;i<=row;i++){
            for(int j=row-i;j>0;j--){
                System.out.print("  ");
            }
            for(int j=0;j<i;j++){
                System.out.print(c+"");
                c++;

            }
            int t=c-1;
            for(int j=1;j<i;j++){
                t=t-1;
                System.out.print(t+"");

            }
            System.out.println();
        }
    }
}
