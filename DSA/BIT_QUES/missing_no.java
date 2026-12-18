package DSA.BIT_QUES;

class missing_no {
    public static void main(String[] args) {

        int[] arr = {0, 1, 3, 4};

        int n = arr.length;

        int result = 0;

        for (int i = 0; i <= n; i++) {

            result = result ^ i;
        }

        for (int i = 0; i < n; i++) {

            result = result ^ arr[i];
        }

        System.out.println(result);
    }
}