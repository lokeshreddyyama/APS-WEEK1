import java.util.*;
class UserMainCode {
    public int countPrimesInRange(int input1, int input2) {
        int start = Math.min(input1, input2);
        int end = Math.max(input1, input2);
        if (end < 2) return 0; 
        if (start < 2) start = 2;
        int count = 0;
        for (int n = start; n <= end; n++) {
            boolean isPrime = true;
            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) { isPrime = false; break; }
            }
            if (isPrime) count++;
        }
        return count;
    }
}

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int a = sc.nextInt();
        if (!sc.hasNextInt()) return;
        int b = sc.nextInt();
        UserMainCode umc = new UserMainCode();
        System.out.println(umc.countPrimesInRange(a, b));
    }
}
