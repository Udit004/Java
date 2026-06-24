import java.util.*;

class duplicationCount {

    static void countDuplicates(int []arr, int n) {
        HashMap<Integer, Integer> countMap = new HashMap<>();
        for( int num: arr) {
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry: countMap.entrySet()) {
            if(entry.getValue() > 0) {
                System.out.println("element " + entry.getKey() + " appears " + entry.getValue() + " times");
            }
        }
    }

    public static void main (String[] args) {
        int []arr = {1, 2, 3, 2, 4, 5, 1, 6, 3, 2, 5};
        int n = arr.length;
        countDuplicates(arr, n);
    }
}