package week4;

import java.util.Scanner;

public class Q18 {
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String msg) { super(msg); }
    }

    static void validate(int age) throws InvalidAgeException {
        if (age < 18) throw new InvalidAgeException("Age must be 18 or above");
        System.out.println("Age is valid");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        try {
            validate(Integer.parseInt(sc.nextLine().trim()));
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Please enter a whole number.");
        }
    }
}