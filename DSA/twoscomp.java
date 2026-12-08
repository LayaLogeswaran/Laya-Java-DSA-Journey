
public class twoscomp {
    public static void main(String[] args) {
        int num = 5;

        int ones = ~num;
        int twos = ones + 1;

        System.out.println("Original Number: " + num);
        System.out.println("1's Complement: " + ones);
        System.out.println("2's Complement: " + twos);
    }
}
