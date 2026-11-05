import java.util.*;
public class VowelFirst {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        String str = sc.nextLine();
        String vow = "";
        String cons="";
        //str.toLowerCase();

        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U'){
                vow+=ch;

            }
            else{
                cons+=ch;
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(vow);
        sb.append(cons);
        String newStr = sb.toString();
        System.out.println(newStr);
    }

}
