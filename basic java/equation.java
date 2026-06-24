import java.util.Scanner;

public class equation  {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the value of initial velocity: ");
        float u = sc.nextFloat();
        System.out.print("enter the value of time requied in second: ");
        long t = sc.nextLong();
        System.out.print("enter the value of acceleration: ");
        float a = sc.nextFloat();
        float s = (float)((u*t)+(0.5*(a*t*t)));
        System.out.println("the distance coverd is " + s);
    }
}