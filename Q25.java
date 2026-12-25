package week4;

public class Q25 {
    // throw: actually throws one exception object, inside a method body
    static void checkAge(int age) {
        if (age < 18) throw new ArithmeticException("Not eligible");
    }

    // throws: declares in the signature what a method may pass to its caller
    static void connect() throws InterruptedException {
        Thread.sleep(100);
        System.out.println("Connected");
    }

    public static void main(String[] args) {
        try {
            connect();
            checkAge(15);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}
