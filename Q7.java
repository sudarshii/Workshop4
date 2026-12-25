package week4;

public class Q7 {
    public static void main(String[] args) {
        String[] inputs = {"5", "0", "abc"};
        for (String in : inputs) {
            try {
                System.out.println("100 / " + in + " = " + 100 / Integer.parseInt(in));
            } catch (ArithmeticException e) {
                System.out.println("Cannot divide by zero");
            } catch (NumberFormatException e) {
                System.out.println("Not a number: " + in);
            } catch (Exception e) { // general catch must come last
                System.out.println("Other error: " + e);
            }
        }
    }
}