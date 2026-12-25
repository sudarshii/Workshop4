package week4;

public class Q17 {
    // extends Exception -> checked
    static class InsufficientBalanceException extends Exception {
        InsufficientBalanceException(String msg) { super(msg); }
    }

    static void withdraw(double balance, double amount) throws InsufficientBalanceException {
        if (amount > balance) throw new InsufficientBalanceException("Insufficient balance");
        System.out.println("Withdrawn: " + amount);
    }

    public static void main(String[] args) {
        try { // compiler requires this
            withdraw(500, 1000);
        } catch (InsufficientBalanceException e) {
            System.out.println("Checked: " + e.getMessage());
        }
        try { // optional for unchecked exceptions
            String s = null;
            s.length();
        } catch (NullPointerException e) {
            System.out.println("Unchecked: NullPointerException");
        }
    }
}