package recursion;

import java.util.Scanner;

public class reverseOfNumber {
    static int sum = 0;
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int reverse = findReverse(n);
        System.out.println("revers of "+n+" is "+reverse);
    }

    public static int findReverse(int n){
        if(n == 0) return sum;
        int last = n%10;
        sum = sum * 10 + last;
        return findReverse(n/10); 
    }
}
