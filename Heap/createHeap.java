package Heap;

import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Scanner;

public class createHeap {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        Scanner sc = new Scanner(System.in);
        System.out.println("enter no of element: ");
        int n = sc.nextInt();
        System.out.println("enter your number: ");
        for(int i=0; i<n; i++){
            pq.offer(sc.nextInt());
        }

        System.out.println(pq);
        System.out.println("max element " + pq.peek());
    }
}