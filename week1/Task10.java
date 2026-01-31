import java.util.Scanner;

public class Task10 {
    public static String secondWordUpper(String str) {
        if (str == null) return "LESS";
        String[] words = str.trim().split("\\s+");
        if (words.length < 2) return "LESS";
        return words[1].toUpperCase();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter lines of text:");
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            System.out.printf("Input: \"%s\" -> %s%n", line, secondWordUpper(line));
        }
        sc.close();
    }
}


