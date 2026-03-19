
public class Ejercicio2 {

    public static void main(String[] args) {

        int[] pares = new int[100];

        for (int i = 0; i < 100; i++) {
            pares[i] = (i + 1) * 2;
        }

        for (int n : pares) {
            System.out.print(n + " ");
        }

        System.out.println("\n");

        for (int i = 0; i < 100; i++) {
            if (i % 10 == 0) {
                System.out.println("\nLinea " + (i / 10 + 1));
            }
            System.out.print(pares[i] + " ");
        }
    }
}
