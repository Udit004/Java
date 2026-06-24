import java.util.*;

public class factorial {

    private static int fact(int num){
        if(num == 0 || num == 1){
            return 1;
        } else {
            return num*fact(num-1);
        }
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num;
        int result;

        System.out.println("enter you number:");
        num = sc.nextInt();

        result = fact(num);

        System.out.println("factorial of the number" + num + " is " + result);


    }
}