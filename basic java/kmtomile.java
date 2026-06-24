import java.util.*;

public class kmtomile {
    public static void main(String []args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter distance in kilometer:");
        float km = sc.nextFloat();
        float mile = km*0.621371f;
        System.out.println("Distance in miles: "+ mile);
    }
}
