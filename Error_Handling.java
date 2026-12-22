import java.util.*;
public class Error_Handling {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

                try {
                    System.out.println("Inside try block");
                    int a = 10;
                    int b = 0;
                    int c = a / b;  
                    System.out.println("This line will not run if exception above");
                }
                catch (Exception e) {
                    System.out.println(e.getMessage());
                    e.printStackTrace();
                }
                finally {
                    System.out.println("Final");
                }

                //System.out.println("After try-catch-finally");
            }



}
