package DSA.QUESTIONS;

public class hamwt {
    public static void main(String[] args) {
        int n = 13; // Example number
        int count = 0;
        
        while (n > 0) {
            count += n & 1; // Increment count if the least significant bit is 1
            n >>= 1; // Right shift n by 1 to check the next bit
        }
        
        System.out.println("Hamming weight (number of set bits): " + count);
    }
    
}
