package Array;

public class MissingNumber {
    static int findMissingNumber(int[] arr){
        int n = arr.length;
        int totalSum = (n * (n+1)) / 2;
        int arrSum = arr[0];
        for(int i=1; i<n; i++) {
            arrSum += arr[i];
        }
        return totalSum - arrSum;
    }

    static int findMissingNumber2(int[] arr){
        int n = arr.length;
        int xor = 0;
        for(int i=0; i<n; i++) {
            xor = xor^i;
            xor = xor^arr[i];
        }
        xor = xor^n;
        return xor;
    }
    public static void main(String[] args) {
        int[] arr = {9, 6, 4, 2, 3, 5, 7, 0, 1};
        int ans = findMissingNumber2(arr);
        System.out.println("missing element: " + ans);
    }
}
