
import java.util.ArrayList;

public class Ejercicio6 {

    public static void main(String[] args) {

        ArrayList<Integer> lista = new ArrayList<>();
        int num;

        do {
            num = (int) (Math.random() * 21) - 10;
            lista.add(num);
        } while (num != 10);

        int suma = 0;
        for (int n : lista) {
            suma += n;
        }

        System.out.println(lista);
        System.out.println("Suma: " + suma);
        System.out.println("Media: " + (double) suma / lista.size());
    }
}
