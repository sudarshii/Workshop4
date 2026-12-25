package week4;

public class Q1 {
    static void recurse() { recurse(); }

    public static void main(String[] args) {
        // Exception: a problem the program can reasonably handle
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("Exception handled: " + e.getMessage());
        }
        // Error: a serious JVM problem, normally NOT caught (caught here only to demonstrate)
        try {
            recurse();
        } catch (StackOverflowError e) {
            System.out.println("Error occurred: StackOverflowError");
        }
    }
}