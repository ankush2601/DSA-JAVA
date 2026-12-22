package Queue;

import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class Interleave_2Halves {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Queue<Integer> q =  new LinkedList<>();  //this is original Queue 1 2 3 4 5 6 7 8 9 10
        for(int i = 0; i < 10; i++){
            q.offer(sc.nextInt());    //insertion
        }
        Queue<Integer> f = new LinkedList<>();  //add elements from q till size/2;
        int mid = q.size()/2;
        for(int i = 0; i < mid; i++){
            f.add(q.remove());        //f => 1 2 3 4 5   and q=>6 7 8 9 10
        }

        while(!f.isEmpty()){
            q.add(f.remove());
            q.add(q.remove());
        }
        while(!q.isEmpty()){             //q=> 1 6 2 7 3 8 4 9 5 10
            System.out.print(q.peek()+" ");
            q.remove();
        }
    }
}
