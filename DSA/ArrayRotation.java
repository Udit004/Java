import java.util.Scanner;

public class ArrayRotation {

    public static int[] rightRotate(int[] arr) {
        int last = arr[arr.length-1];
        int n = arr.length;
        for (int i = n-1; i>0; i--) {
            arr[i] = arr[i-1];
        }
        arr[0] = last;
        return arr;
    }
    public static int[] leftRotate(int[] arr) {
        int first = arr[0];
        int n = arr.length;
        for (int i = 0; i<n-1; i++) {
            arr[i] = arr[i+1];
        }
        arr[n-1] = first;
        return arr;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
//        int[] rightResult = rightRotate(arr);
//        for(int i=0; i<n; i++){
//            System.out.print(rightResult[i] + " ");
//        }
//        System.out.println();
        int[] leftResult = leftRotate(arr);

        for(int i=0; i<n; i++){
            System.out.print(leftResult[i] + " ");
        }
        sc.close();
    }
}
