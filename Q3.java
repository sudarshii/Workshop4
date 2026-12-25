package week4;

import java.io.IOException;

public class Q3 {
    static void show(Throwable t) {
        System.out.print(t.getClass().getSimpleName());
        for (Class<?> c = t.getClass().getSuperclass(); c != null; c = c.getSuperclass()) {
            System.out.print(" -> " + c.getSimpleName());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        show(new StackOverflowError());             
        show(new IOException());                    
        show(new ArithmeticException());            
        show(new ArrayIndexOutOfBoundsException()); 
    }
}