package week4;

public class Q24 {
    public static void main(String[] args) {
        String[] orders = {"100", "250", "bad", "50"};
        int total = 0, failed = 0;
        for (String order : orders) {
            try {
                total += Integer.parseInt(order);
                System.out.println("Processed " + order);
            } catch (NumberFormatException e) {
                failed++;
                System.out.println("Skipped invalid order: " + order);
            }
        }
        // one bad record did not crash the program
        System.out.println("Total = " + total + ", Failed = " + failed);
    }
}
