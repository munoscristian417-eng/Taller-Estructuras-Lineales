
public class Ejercicio15 {

    public static void main(String[] args) {

        int[][] m = new int[3][3];

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                m[i][j] = (int) (Math.random() * 10);
            }
        }

        int[] temp = m[0];
        m[0] = m[1];
        m[1] = temp;

        System.out.println("Filas intercambiadas");
    }
}
