import java.io.*;
import java.util.*;
import java.util.function.*;

interface PerformOperation {
    boolean check(int a);
}

class MyMath {

    public static boolean checker(PerformOperation p, int num) {
        return p.check(num);
    }

    PerformOperation isOdd() {
        return n -> n % 2 != 0;
    }

    PerformOperation isPrime() {
        return n -> {
            if (n <= 1) return false;
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) return false;
            }
            return true;
        };
    }

    PerformOperation isPalindrome() {
        return n -> {
            String s = String.valueOf(n);
            return s.equals(new StringBuilder(s).reverse().toString());
        };
    }
}

public class Solution {
    public static void main(String[] args) throws Exception {
        MyMath ob = new MyMath();
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine());

        while (T-- > 0) {
            String[] parts = br.readLine().split(" ");
            int ch = Integer.parseInt(parts[0]);
            int num = Integer.parseInt(parts[1]);

            PerformOperation op;
            boolean ret = false;

            if (ch == 1) {
                op = ob.isOdd();
                ret = MyMath.checker(op, num);
                System.out.println(ret ? "ODD" : "EVEN");
            } 
            else if (ch == 2) {
                op = ob.isPrime();
                ret = MyMath.checker(op, num);
                System.out.println(ret ? "PRIME" : "COMPOSITE");
            } 
            else if (ch == 3) {
                op = ob.isPalindrome();
                ret = MyMath.checker(op, num);
                System.out.println(ret ? "PALINDROME" : "NOT PALINDROME");
            }
        }
    }
}
