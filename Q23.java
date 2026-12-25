package week4;

public class Q23 {
    static class InvalidNameException extends Exception {
        InvalidNameException(String m) { super(m); }
    }
    static class InvalidMarksException extends Exception {
        InvalidMarksException(String m) { super(m); }
    }

    static void register(String name, int marks)
            throws InvalidNameException, InvalidMarksException {
        if (name.trim().isEmpty()) throw new InvalidNameException("Name cannot be empty");
        if (marks < 0 || marks > 100) throw new InvalidMarksException("Marks out of range: " + marks);
        System.out.println(name + " registered");
    }

    static void attempt(String name, int marks) {
        try {
            register(name, marks);
        } catch (InvalidNameException e) {
            System.out.println("Name error: " + e.getMessage());
        } catch (InvalidMarksException e) {
            System.out.println("Marks error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        attempt("Ram", 80);
        attempt("", 50);
        attempt("Sita", 150);
    }
}
