import java.util.Scanner;

public class ZellersCongruence {

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter the year: ");
        int year = keyboard.nextInt();

        System.out.print("Enter the month (1-12): ");
        int month = keyboard.nextInt();

        System.out.print("Enter the day of the month (1-31): ");
        int q = keyboard.nextInt();

        int m = month;

        // Adjust months for January and February
        if (month == 1) {
            m = 13;
            year--;
        }
        if (month == 2) {
            m = 14;
            year--;
        }

        int K = year % 100;   // Year of the century
        int J = year / 100;   // Zero-based century

        // Zeller's Congruence formula
        int h = (q + (13 * (m + 1)) / 5 + K + K / 4 + J / 4 + (5 * J)) % 7;

        // Determine and print the day of the week
        System.out.print("The day of the week is ");
        if (h == 0) {
            System.out.println("Saturday");
        } else if (h == 1) {
            System.out.println("Sunday");
        } else if (h == 2) {
            System.out.println("Monday");
        } else if (h == 3) {
            System.out.println("Tuesday");
        } else if (h == 4) {
            System.out.println("Wednesday");
        } else if (h == 5) {
            System.out.println("Thursday");
        } else if (h == 6) {
            System.out.println("Friday");
        }

        keyboard.close();
    }
}
