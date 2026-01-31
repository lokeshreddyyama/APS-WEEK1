import java.util.Scanner;

public class Task7 {
    public static int uniqueDigitCount(int n) {
        n = Math.abs(n);
        if (n == 0) return 1;

        boolean[] seen = new boolean[10];
        int count = 0;

        while (n > 0) {
            int d = n % 10;
            if (!seen[d]) {
                seen[d] = true;
                count++;
            }
            n /= 10;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter integers ");
        System.out.print("Input: ");
        boolean any = false;
        while (sc.hasNext()) {
            if (sc.hasNextInt()) {
                int t = sc.nextInt();
                System.out.printf("uniqueDigitCount(%d) = %d%n", t, uniqueDigitCount(t));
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
