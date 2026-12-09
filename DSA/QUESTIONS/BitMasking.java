package DSA.QUESTIONS;

public class BitMasking {
    public static void main(String[] args) {
        int n = 5; 
        int i = 1; 
        
        System.out.println("Before toggling: " + n);
        n = n ^ (1 << i); 
        System.out.println("After toggling: " + n);
    }
}
