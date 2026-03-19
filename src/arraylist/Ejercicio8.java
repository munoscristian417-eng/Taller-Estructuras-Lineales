
import java.util.ArrayList;

public class Ejercicio8 {

    public static void main(String[] args) {

        ArrayList<Integer> lista = new ArrayList<>();

        for (int i = 0; i < 100; i++) {
            lista.add((int) (Math.random() * 20) + 1);
        }

        int[] f = new int[21];

        for (int n : lista) {
            f[n]++;
        }

        for (int i = 1; i <= 20; i++) {
            System.out.println(i + ": " + f[i]);
        }
    }
}
