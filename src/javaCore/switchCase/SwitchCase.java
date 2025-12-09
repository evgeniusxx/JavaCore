package javaCore.switchCase;

import java.util.Scanner;

public class SwitchCase {
    public static void main(String[] args) {
        printCase();
    }

    static void printCase() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the day of the week: ");
        String day = scanner.nextLine();

        switch (day.toLowerCase()) {
            case "monday", "tuesday", "wednesday", "thursday", "friday" -> System.out.println("It's a weekday");
            case "saturday", "sunday" -> System.out.println("It's the weekend");
            default -> System.out.printf("%s is not a day", day);
        }
    }
}