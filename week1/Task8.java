import java.util.Scanner;

public class Task8 {
    public static int mostFrequentDigit(int n) {
        n = Math.abs(n);
        int[] freq = new int[10];
        if (n == 0) {
            freq[0] = 1;
        }

        while (n > 0) {
            freq[n % 10]++;
            n /= 10;
        }

        int max = 0, digit = 0;
        for (int i = 0; i < 10; i++) {
            if (freq[i] > max) {
                max = freq[i];
                digit = i;
            }
        }
        return digit;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter integers ");
        System.out.print("Input: ");
        boolean any = false;
        while (sc.hasNext()) {
            if (sc.hasNextInt()) {
                int t = sc.nextInt();
                System.out.printf("mostFrequentDigit(%d) = %d%n", t, mostFrequentDigit(t));
                any = true;
            } else {
                String tok = sc.next();
                System.out.printf("Skipping invalid token: %s%n", tok);
            }
        }
        if (!any) {
            System.out.println("No valid integers entered. Exiting.");
        }
        sc.close();
    }
}

