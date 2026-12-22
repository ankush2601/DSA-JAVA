package ArrayList;
import java.util.*;
//
//import java.util.ArrayList;
//import java.util.Scanner;
//
//public class PrintArrayList {
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        ArrayList<Integer> a= new ArrayList<>();
//        a.add(5);
//        a.add(10);
//        a.add((15));
//        a.add(20);
//        System.out.println(a);
//
//        for(int i=0;i<a.size();i++){
//            System.out.print(a.get(i)+" ");
//        }
//    }
//}


//Write a method that takes an ArrayList<Integer> and returns a new ArrayList<Integer> containing only the even numbers from the original list.
//
//public class PrintArrayList{
//    public static void  evenEle(ArrayList<Integer> l2){
//        System.out.println("Even elements in the ArrayList are given below:");
//        for(int i=1;i<l2.size();i++){
//            if(l2.get(i)%2==0){
//                System.out.print(i+" ");
//            }
//        }
//    }
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        ArrayList<Integer> l2= new ArrayList<>();
//        for(int i=1;i<=10;i++){
//            l2.add(i * 2);
//        }
//        evenEle(l2);
//    }
//}



////Write a method that takes an ArrayList<String> and removes all strings that have length less than 3.
//public class PrintArrayList{
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        ArrayList<String> l3= new ArrayList<>();
//        for(int i=0;i<5;i++){
//           String str = sc.nextLine();
//           l3.add(str);
//        }
//        for(int i=0;i<l3.size();i++){
//            String s= l3.get(i);
//            if(s.length()<3){
//                l3.remove(i);
//            }
//        }
//        System.out.println(l3);
//
//    }
//}




//Given an ArrayList<Integer>, write a method to reverse the list in-place (without creating a second list).

//public class PrintArrayList{
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        ArrayList<Integer> list = new ArrayList<>();
//        for(int i=0;i<10;i++){
//            int ele=sc.nextInt();
//            list.add(ele);
//        }
//        System.out.println(list);
//        int left=0;
//        int right=list.size()-1;
//        while(left<right){
//            int temp = list.get(left);
//            list.set(left,list.get(right));
//            list.set(right,temp);
//            left++;
//            right--;
//        }
//        System.out.println(list);
//     }
//}




//Write a method that takes an ArrayList<String> and returns a sorted ArrayList<String> in alphabetical order.
//
//public class PrintArrayList{
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        ArrayList<String> ls= new ArrayList<>();
//        for(int i=0;i<5;i++){
//            String s=sc.nextLine();
//            ls.add(s);
//        }
//        System.out.println("ArrayList Before sorting"+ls);
//        Collections.sort(ls);
//
//        System.out.println("ArrayList after sortin:"+ls);
//    }
//}



//Write a method that takes two ArrayList<Integer>s and returns a new ArrayList<Integer>
// that contains only the elements common to both lists (i.e., intersection) — no duplicates.
//
//
//
//public class PrintArrayList {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        ArrayList<Integer> l1 = new ArrayList<>();
//        ArrayList<Integer> l2 = new ArrayList<>();
//        for (int i = 0; i < 5; i++) {
//            int e = sc.nextInt();
//            l1.add(e);
//            l2.add(e * i);
//        }
//        ArrayList<Integer>l3=new ArrayList<>();
//        for(int i=0;i<l1.size();i++){
//            l3.add(l1.get(i));
//            l3.set(l2.size()-1+i,l2.get(i));
//        }
//        System.out.println(l3);
//    }
//}

//Write a method that takes an ArrayList<Integer> and an integer k, and returns true
// if there are two different elements in the list whose sum is k.
//public class PrintArrayList{
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the target:");
//        int tar = sc.nextInt();
//        ArrayList<Integer>list=new ArrayList<>();
//        for(int i=0;i<5;i++){
//            list.add(i);
//        }
//        System.out.println(list);
//        for(int i=0;i<list.size();i++){
//            for(int j=i;j<list.size();j++){
//                if((list.get(i)+list.get(j)==tar && i!=j)){
//                    System.out.println(list.get(i)+" "+list.get(j));
//                }
//            }
//        }
//    }
//}



//Given an ArrayList<String>, write a method that returns an ArrayList<String> where each string is replaced by
// its length (i.e., convert each string to the string representation of its length).








//Write a method that takes an ArrayList<Integer> and shifts every element one position to the right,
// with the last element moving to the first position (cyclic rotation).
////
//public class PrintArrayList{
//    public static void main(String[] args){
//        Scanner sc = new Scanner(System.in);
//        ArrayList<Integer> list = new ArrayList<>();
//        for(int i=0;i<5;i++){
//            list.add(i);
//
//        }
//        System.out.println("List before the rotation"+list);
//        System.out.println("how many times you want to rotate:");
//
//        int k= sc.nextInt();
//        while(k!=0){
//        int temp = list.get(list.size()-1);
//        for(int i=list.size()-1;i>=1;i--){
//            list.set(i,list.get(i-1));
//        }
//        list.set(0,temp);
//        k--;
//        System.out.println(list);
//    }
//    }
//}
//

//Write a method that takes an ArrayList<Integer> and removes all duplicate elements
// (so each value appears only once), preserving the original order of first occurrence.



//Given an ArrayList<Integer>, write a method to split it into two ArrayList<Integer>s:
// one containing the first half of elements and the other the second half (if list size is odd, the extra
// element goes into the first half).