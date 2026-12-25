package week4;

import java.io.*;
import java.util.Scanner;

public class Q22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter filename: ");
        String name = sc.nextLine().trim();
        try (BufferedReader br = new BufferedReader(new FileReader(name))) {
            String line;
            while ((line = br.readLine()) != null) System.out.println(line);
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + name);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }
}