package DSA.QUESTIONS;
public class SumWithoutPlus {
    public static int getSum(int a, int b) {
        while (b != 0) {
            int sum = a ^ b;
            int carry = (a & b) << 1;
            a = sum;
            b = carry;
        }
        return a;
    }
    public static void main(String[] args) {
        int a = 5;
        int b = 3;

        System.out.println(getSum(a, b));
    }
}
