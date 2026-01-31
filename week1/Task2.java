import java.io.*;
import java.util.*;

class UserMainCode {
    public long nthFibonacci(int input1) {
        if (input1 <= 0) return 0;
        if (input1 == 1) return 1;
        long a = 0;
        long b = 1;
        long c = 0;
        for (int i = 2; i <= input1; i++) {
            c = a + b;
            a = b;
            b = c;
        }
        return b;
    }

    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter n (non-negative integer): ");
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input.");
            sc.close();
            return;
        }
        int n = sc.nextInt();
        UserMainCode umc = new UserMainCode();
        System.out.println(umc.nthFibonacci(n));
        sc.close();
    }
}


