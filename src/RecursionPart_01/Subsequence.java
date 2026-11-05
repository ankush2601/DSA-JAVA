package RecursionPart_01;
import java.util.*;
public class Subsequence {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int[] arr={1,2,3};
        ArrayList<Integer>list=new ArrayList<>();
        ArrayList<ArrayList<Integer>> flist = new ArrayList<>();
        f(0,arr,flist,list);
        for (int i=0;i<flist.size();i++) {
            System.out.println(flist.get(i)+" ");
        }
    }
    public static void f(int ind,int arr[],ArrayList<ArrayList<Integer>> fl,ArrayList<Integer>l){
        //base case
        int n = arr.length;
        if(ind >= n){
            fl.add(new ArrayList<>(l));
            return;
        }
        l.add(arr[ind]);
        f(ind+1,arr,fl,l);
        l.remove(l.size()-1);
        f(ind+1,arr,fl,l);
    }
}
