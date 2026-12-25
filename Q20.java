package week4;

public class Q20 {
    static void load() throws Exception {
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            throw new Exception("Failed to load data", e); // keep the cause
        }
    }

    public static void main(String[] args) {
        try {
            load();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Cause: " + e.getCause());
        }
    }
}
