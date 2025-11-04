import java.util.Scanner;

class BirthDateTime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int year = SafeInput.getRangedInt(scanner, "Enter the year of birth ", 1950, 2015);
        int month = SafeInput.getRangedInt(scanner, "Enter the month of birth (1-12) ", 1, 12);

        int maxDaysInMonth;
        switch (month) {
            case 2:
                maxDaysInMonth = 29;
                break;
            case 4: case 6: case 9: case 11:
                maxDaysInMonth = 30;
                break;
            default:
                maxDaysInMonth = 31;
        }

        int day = SafeInput.getRangedInt(scanner, "Enter the day of birth ", 1, maxDaysInMonth);
        int hours = SafeInput.getRangedInt(scanner, "Enter the hour of birth (1-24) ", 1, 24);
        int minutes = SafeInput.getRangedInt(scanner, "Enter the minute of birth (1-59) ", 1, 59);

        System.out.println("\nDate and Time of Birth:");
        System.out.println("Year: " + year);
        System.out.println("Month: " + month);
        System.out.println("Day: " + day);
        System.out.println("Hour: " + hours);
        System.out.println("Minute: " + minutes);

        scanner.close();
    }
}
