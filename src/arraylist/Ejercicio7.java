
public class Ejercicio7 {

    public static void main(String[] args) {

        ArrayList<Integer> lista = new ArrayList<>();

        for (int i = 1; i <= 20; i++) {
            lista.add(i * 2);
        }

        int nuevo = 15;

        int pos = 0;
        while (pos < lista.size() && lista.get(pos) < nuevo) {
            pos++;
        }

        lista.add(pos, nuevo);
        lista.remove(Integer.valueOf(nuevo));

        System.out.println(lista);
    }
}
