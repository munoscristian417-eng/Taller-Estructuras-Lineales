
public class Ejercicio4 {

    public static void main(String[] args) {

        int[] arr = new int[25];

        for (int i = 0; i < 25; i++) {
            arr[i] = (int) (Math.random() * 101) - 50;
        }

        int min = arr[0], max = arr[0];

        for (int n : arr) {
            if (n < min) {
                min = n;
            }
            if (n > max) {
                max = n;
            }
        }

        System.out.println("Menor: " + min);
        System.out.println("Mayor: " + max);
    }
}
