import java.util.*;
public class CountVowel {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int vow=0;
        int con=0;
        int sp=0;
        int dig=0;
        s=s.toLowerCase();
        for(int i=0;i<s.length();i++){
            char  ch = s.charAt(i);

            if(ch>='a' && ch<='z' && (ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')){
                vow++;

            }
            else if(ch>='a' && ch<='z' ){
                con++;
            }
            else if(ch-'0'>=0 && ch-'0'<=9){
                dig++;
            }
            else {
                sp++;
            }
        }
        System.out.println("Total vowel:"+vow);
        System.out.println("Total conson:"+con);
        System.out.println("Total digit:"+dig);
        System.out.println("Total space:"+sp);
    }
}
