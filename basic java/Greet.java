import java.util.*;

public class Greet {
    public static void main(String []args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please Enter your name:");
        String name = sc.next();
        System.out.println("Hello " + name + ", Good morning");
    }
}
