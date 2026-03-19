
import java.util.*;

public class Ejercicio9 {

    public static void main(String[] args) {

        ArrayList<Integer> lista = new ArrayList<>();

        for (int i = 0; i < 20; i++) {
            lista.add((int) (Math.random() * 100) + 1);
        }

        Collections.sort(lista);
        System.out.println(lista);

        Collections.sort(lista, Collections.reverseOrder());
        System.out.println(lista);
    }
}
