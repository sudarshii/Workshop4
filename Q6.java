package week4;

import java.util.Scanner;

public class Q6 {
    static class NegativeNumberException extends Exception {
        NegativeNumberException(String msg) { super(msg); }
    }

    static void check(int n) throws NegativeNumberException {
        if (n < 0) throw new NegativeNumberException("Negative number: " + n);
        System.out.println("Valid number: " + n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        try {
            check(Integer.parseInt(sc.nextLine().trim()));
        } catch (NegativeNumberException e) {
            System.out.println(e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("That is not an integer.");
        }
    }
}