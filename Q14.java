package week4;

public class Q14 {
    public static void main(String[] args) {
        String[] data = {"0", "xyz"};
        for (String s : data) {
            try {
                System.out.println(50 / Integer.parseInt(s));
            } catch (ArithmeticException | NumberFormatException e) {
                System.out.println("Caught " + e.getClass().getSimpleName());
            }
        }
    }
}