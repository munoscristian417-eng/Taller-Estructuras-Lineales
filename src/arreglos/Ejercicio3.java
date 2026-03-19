
public class Ejercicio3 {

    public static void main(String[] args) {

        int n = 5;
        int[] nums = new int[n];
        long[] fact = new long[n];

        for (int i = 0; i < n; i++) {
            nums[i] = (int) (Math.random() * 10) + 1;
            fact[i] = factorial(nums[i]);
        }

        for (int x : nums) {
            System.out.print(x + " ");
        }
        System.out.println();
        for (long f : fact) {
            System.out.print(f + " ");
        }
    }

    static long factorial(int n) {
        long f = 1;
        for (int i = 1; i <= n; i++) {
            f *= i;
        }
        return f;
    }
}
