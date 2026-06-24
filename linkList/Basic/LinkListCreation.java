package linkList.Basic;

import java.util.*;

public class LinkListCreation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<Integer> list = new LinkedList<>();
        System.out.print("Enter no of node in linkList: ");
        int n = sc.nextInt();
        System.out.println("Enter value of nodes: ");
        for(int i=0; i<n; i++){
            System.out.print("value of "+(i+1));
            int value = sc.nextInt();
            list.add(value);
        }

        Collections.sort(list);

        System.out.println(list);

    }
}
