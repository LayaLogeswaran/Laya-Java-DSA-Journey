package DSA.QUESTIONS;

public class Toggle_ithBit {
    public static void main(String[] args) {
        int n = 5; // Example number
        int i = 1; // Bit position to toggle (0-based index)
        
        System.out.println("Before toggling: " + n);
        n = n ^ (1 << i); // Toggle the ith bit using XOR
        System.out.println("After toggling: " + n);
    }
    
}
