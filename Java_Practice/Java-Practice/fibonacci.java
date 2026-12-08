public class fibonacci {
    public static void main(String[] args){
        int num = 5;
        int a = 0;
        int b = 1;
        int temp;
        for(int i = 0;i<num;i++){
            System.out.println(a+" ");
            temp = a+b;
            a = b;
            b = temp;
        }
        System.out.println();

    }
}
