package String;

import java.util.*;

public class Substring {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the String:");
        String s = sc.next();

        ArrayList<String> subString = subString(s);
        System.out.println(subString(s));

        //print only those substring which contains the a,b,c atleast one time
        System.out.println(fre(subString));


    }
    public static ArrayList subString(String t){
        ArrayList<String> list = new ArrayList<>();
        for(int i = 0; i < t.length(); i++){
            for(int j = i; j < t.length(); j++){
                String str = "";
                for(int k = i; k <= j; k++){
                    str += t.charAt(k);
                }
                list.add(str);
            }
        }
        return list;
    }
    public static int fre(ArrayList list){
        Iterator<String> it  = list.iterator();
        int count = 0;

        while(it.hasNext()){
            String st = it.next();
            boolean isPre = false;

            if(st.indexOf('a') != -1 && st.indexOf('b') != -1 && st.indexOf('c') != -1) {
                isPre = true;
                if (isPre == true) {
                    count++;
                }
            }
        }
        return count;
    }
}

