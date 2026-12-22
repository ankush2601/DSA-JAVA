package SlidingWindow;
import java.util.*;
public class LongestSubString_withAtMost_KDistinct_character {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.next();
        int k = sc.nextInt();       //string must have k distinct character
        int n = s.length();


        //BRUTE FORCE APPROACH

//        int max = 0;
//        for(int i = 0; i < n; i++){
//            HashMap<Character,Integer> map = new HashMap<>();
//            for(int j = i; j < n; j++){
//                map.put(s.charAt(j),map.getOrDefault(s.charAt(j),0)+1);
//                if(map.size()>k){
//                    break;
//                }
//                if(map.size() <= k){
//                    max = Math.max(max,j-i+1);
//                }
//            }
//        }
//        System.out.println(max);



        //OPTIMAL APPROACH

        int l = 0, r=0,max=0;
        HashMap<Character,Integer>map = new HashMap<>();
        while(r<n){
            map.put(s.charAt(r),map.getOrDefault(s.charAt(r),0)+1);
            if(map.size()>k){                                   //we can use while loop till size<=k and inc l only
                map.put(s.charAt(l),map.getOrDefault(s.charAt(l),0)-1);
                l++;
                r++;
            }
            if(map.size()<=k){
                max=Math.max(max,r-l+1);
            }
            r++;
        }
        System.out.println(max);
    }
}