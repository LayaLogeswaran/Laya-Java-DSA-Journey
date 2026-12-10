package DSA.QUESTIONS;

public class hamdis {
    public static void main(String[] args) {
        int A = 10;
        int B = 12;

        int count = 0;
        int XOR = A ^ B;

        while (XOR != 0) {
            XOR = XOR & (XOR - 1);
            count++;
        }

        System.out.println("Hamming distance: " + count);
    }
}