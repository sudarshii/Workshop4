package week4;

import java.io.FileReader;
import java.io.IOException;

public class Q10 {
    static void readFile(String name) throws IOException {
        try (FileReader r = new FileReader(name)) {
            System.out.println("First char: " + (char) r.read());
        }
    }

    public static void main(String[] args) {
        try {
            readFile("nofile.txt");
        } catch (IOException e) {
            System.out.println("Handled in main: " + e.getMessage());
        }
    }
}