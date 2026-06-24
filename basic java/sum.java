import java.util.*;


public class sum {
    public static void main(String[] args) {
        int a,b,c,sum;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter three numbers to sum:");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        sum = a + b + c;
        System.out.println("the sum is:" + sum);
    }
}
