package Array;

import java.util.HashMap;

public class TwoSum {
    static int[] findElement(int[] arr, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int remain = 0;

        for(int i=0; i<arr.length; i++){
            remain = k - arr[i];
            if(map.containsKey(remain)) {
                return new int[] {i,map.get(remain)};
            } else {
                map.put(arr[i] ,i);
            }

        }
        return new int[] {};
    }
    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;
        int[] ans = findElement(arr,target);
        for(int i=0; i<ans.length; i++) {
            System.out.println(ans[i]);
        }
    }
}
