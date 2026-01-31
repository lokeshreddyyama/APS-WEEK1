import java.util.*;

public class Task6 {
    static int sumOfPowerDigits(int n) {
        int temp = Math.abs(n);
        int digits = Integer.toString(temp).length();
        int sum = 0;
        int t = temp;
        do {
            int d = t % 10;
            int pow = 1;
            for (int i = 0; i < digits; i++) pow *= d;
            sum += pow;
            t /= 10;
        } while (t > 0);
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int n = sc.nextInt();
        System.out.println(sumOfPowerDigits(n));
    }
}
