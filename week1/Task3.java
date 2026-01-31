public class Task3 {
    public static int isPalinNum(int input1) {
        int temp = input1;
        int rev = 0;
        while (input1 > 0) {
            rev = rev * 10 + input1 % 10;
            input1 /= 10;
        }
        if (rev != temp) return 1;
        return 2;
    }

    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter an integer: ");
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int res = isPalinNum(n);
            if (res == 2) {
                System.out.println(n + " is a palindrome.");
            } else {
                System.out.println(n + " is not a palindrome.");
            }
        } else {
            System.out.println("No integer input.");
        }
        sc.close();
    }
}

