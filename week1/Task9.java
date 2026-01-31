import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task9 {
    public static int sumNonPrimeIndex(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (!isPrime(i)) sum += arr[i];
        }
        return sum;
    }

    private static boolean isPrime(int n) {
        if (n < 2) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter integers for the array :");
        List<Integer> list = new ArrayList<>();
        while (sc.hasNext()) {
            if (sc.hasNextInt()) {
                list.add(sc.nextInt());
            } else {
                
                sc.next();
            }
        }
        sc.close();

        if (list.isEmpty()) {
            System.out.println("No integers entered. Exiting.");
            return;
        }

        int[] arr = new int[list.size()];
        for (int i = 0; i < arr.length; i++) arr[i] = list.get(i);

        System.out.println("Array: " + java.util.Arrays.toString(arr));
        System.out.println("Sum of elements at non-prime indices = " + sumNonPrimeIndex(arr));
    }
}
