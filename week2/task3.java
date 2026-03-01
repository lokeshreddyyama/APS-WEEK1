import java.util.*;

class Result {
   
    public static void miniMaxSum(List<Integer> arr) {
        long totalSum = 0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.size(); i++) {
            int val = arr.get(i);
            totalSum += val; // [cite: 55]
            if (val < min) min = val;
            if (val > max) max = val;
        }
        long minSum = totalSum - max;
        long maxSum = totalSum - min;

        System.out.println(minSum + " " + maxSum); // [cite: 61]
    }
}
public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Integer> arr = new ArrayList<>();

        for (int i = 0; i < 5; i++) {
            arr.add(scanner.nextInt());
        }
        
        Result.miniMaxSum(arr);
        scanner.close();
    }
}
