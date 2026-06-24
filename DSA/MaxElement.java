
import java.util.Scanner;

class MaxElement {
    
    public static int maxElementNo(int[] arr){
        int n = arr.length;
        int max = arr[0]; // Initialize max with the first element
        for(int i=0; i<n; i++){
            if(max < arr[i]){
                max = arr[i];
            }
        }
        return max;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
        
        
        int result = maxElementNo(arr);
        System.out.println("Max element is :" + result);
    }
}