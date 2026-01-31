public class Task1 {
    public static int EvenOddDigitsSum(int input1, String input2) {
        int sum = 0;
        while (input1 > 0) {
            int d = input1 % 10;
            if (input2.equals("even") && d % 2 == 0) sum += d;
            if (input2.equals("odd") && d % 2 != 0) sum += d;
            input1 /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        while (true) {
            System.out.print("Enter an integer (or 'exit' to quit): ");
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("exit")) break;
            int number;
            try {
                number = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer. Please try again.");
                continue;
            }

            System.out.print("Enter 'even' or 'odd': ");
            String mode = sc.nextLine().trim().toLowerCase();
            if (!mode.equals("even") && !mode.equals("odd")) {
                System.out.println("Invalid choice. Please enter 'even' or 'odd'.");
                continue;
            }

            System.out.println("Result: " + EvenOddDigitsSum(number, mode));
        }
        sc.close();
        System.out.println("Goodbye.");
    }
}
