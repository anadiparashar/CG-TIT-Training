import java.util.Scanner;
public class NextDate {
    public static void main(String []args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        String[] parts = input.split("-");

        int day = Integer.parseInt(parts[0]);
        int month = Integer.parseInt(parts[1]);
        int year = Integer.parseInt(parts[2]);

        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        int daysInMonth;

        if(month == 2){
            daysInMonth = isLeap ? 29 : 28;
        } else if(month == 4 || month == 6 || month == 9 || month == 11){
            daysInMonth = 30;
        } else {
            daysInMonth = 31;
        }
        day++;
        if(day > daysInMonth){
            day = 1;
            month++;
            if(month > 12){
                month = 1;
                year++;
            }
        }
        System.out.println("Next Date: " + day + "-" + month + "-" + year);
        sc.close();
    }   
}
