package week4;

import java.io.*;

public class Q21 {
    public static void main(String[] args) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader("sample.txt"));
            System.out.println(br.readLine());
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            try {
                if (br != null) br.close(); // a database Connection is closed the same way
                System.out.println("Cleanup done");
            } catch (IOException e) {
                System.out.println("Could not close file");
            }
        }
    }
}