import java.util.Calendar;
import java.util.Scanner;

class Result {
    public static String findDay(int month, int day, int year) {
        Calendar cal = Calendar.getInstance();
        cal.set(year, month - 1, day);
        
        int dayOfWeek = cal.get(Calendar.DAY_OF_WEEK);
        
        String[] days = {
            "SUNDAY", "MONDAY", "TUESDAY", "WEDNESDAY", 
            "THURSDAY", "FRIDAY", "SATURDAY"
        };
                return days[dayOfWeek - 1];
    }
}

public class Solution {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int month = scan.nextInt();
        int day = scan.nextInt();
        int year = scan.nextInt();
        scan.close();

        System.out.println(Result.findDay(month, day, year));
    }
}
