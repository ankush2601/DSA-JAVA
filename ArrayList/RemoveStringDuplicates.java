package ArrayList;
import java.util.*;
public class RemoveStringDuplicates {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        ArrayList<String>l=new ArrayList<>();
        for(int i=0;i<n;i++){
            l.add(sc.next());
        }
        String s=sc.nextLine();
        //convert the arraylist into the hashset for removing duplicates
        HashSet<String>hs=new HashSet<>(l);
        System.out.println(hs);

        //convert back to ArrayList
        List<String>l5=new ArrayList<>(hs);

        //sort alphabetically
        Collections.sort(l5);
        for(String S:l5){
            System.out.println(S);

        }

    }
}
