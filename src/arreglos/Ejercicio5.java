
public class Ejercicio5 {

    public static void main(String[] args) {

        int[] a = new int[20];
        int[] b = new int[20];

        for (int i = 0; i < 20; i++) {
            a[i] = (int) (Math.random() * 100);
            b[i] = invertir(a[i]);
        }

        for (int x : a) {
            System.out.print(x + " ");
        }
        System.out.println();
        for (int x : b) {
            System.out.print(x + " ");
        }
    }

    static int invertir(int n) {
        int inv = 0;
        while (n > 0) {
            inv = inv * 10 + n % 10;
            n /= 10;
        }
        return inv;
    }
}
