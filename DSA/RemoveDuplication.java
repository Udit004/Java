import java.util.ArrayList;
import java.util.Scanner;

public class RemoveDuplication {
    public static int removeDuplication(int[] arr){
        int i=0;
        for(int j=1; j<arr.length; j++){
            if(arr[j] != arr[i]) {
                i++;
                arr[i] = arr[j];
            }
        }
        return i+1;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        int result = removeDuplication(arr);
        for(int j=0; j<result; j++){
            System.out.print(arr[j] + " ");
        }

    }
}
