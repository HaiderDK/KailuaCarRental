package util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

// class for all scanner methods
public class ConsoleInput {
    private final Scanner sc = new Scanner(System.in);


    // string input
    public String line(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }


    // int input
    public int intValue(String prompt) {
        while (true) {
            try {
                String s = line(prompt);
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    // null
    public Integer intOrNull(String prompt) {
        String s = line(prompt + " (leave empty for NULL): ");
        if (s.isBlank()) return null;
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return intOrNull(prompt);
        }
    }


    // date input
    public LocalDate date(String prompt) {
        while (true) {
            String s = line(prompt + " (yyyy-MM-dd): ");
            try {
                return LocalDate.parse(s);
            } catch (Exception e) {
                System.out.println("Bad date format.");
            }
        }
    }


    // date and time input
    public LocalDateTime dateTime(String prompt) {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        while (true) {
            String s = line(prompt + " (yyyy-MM-dd HH:mm:ss): ");
            try {
                return LocalDateTime.parse(s, f);
            } catch (Exception e) {
                System.out.println("Bad datetime format.");
            }
        }
    }
}
