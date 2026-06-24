import java.util.*;

public class MaxElement {
    public static void main(String[] args) {
        int[] arr = { 8, 6, 3, 5, 2, 9, 1 };
        int max = arr[0];
        int secondMax = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(arr[i]>max){
                secondMax = max;
                max = arr[i];
            }
        }
        System.out.println("Maximum element in the array is: " + max);
        System.out.println("Second maximum element in the array is: " + secondMax);
    }
}
