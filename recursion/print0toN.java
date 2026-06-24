package recursion;

import java.util.Scanner;

public class print0toN {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int n = sc.nextInt();

        print(n);
    }

    public static void print(int n){ //print number 0 to n increasing order
        if(n==0) return;
        print(n-1);
        System.out.println(n);
    }

    // public static void print(int n){ // print number n to 0 decreasing order
    //     if(n==0) return;
    //     System.out.println(n);
    //     print(n-1);  
    // }
}
