package week4;

import java.io.FileReader;
import java.io.IOException;

public class Q5 {
    public static void main(String[] args) {
        // Checked: the compiler forces us to handle it
        try (FileReader r = new FileReader("missing.txt")) {
            r.read();
        } catch (IOException e) {
            System.out.println("Checked: " + e.getClass().getSimpleName());
        }
        // Unchecked: compiler does not force handling; happens at runtime
        try {
            int[] a = new int[1];
            a[2] = 10;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Unchecked: " + e.getClass().getSimpleName());
        }
    }
}