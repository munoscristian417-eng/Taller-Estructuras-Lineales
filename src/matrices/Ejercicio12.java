
public class Ejercicio12 {

    public static void main(String[] args) {

        int n = 3;
        int[][] m = new int[n][n];
        int suma = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                m[i][j] = (int) (Math.random() * 101) - 50;
            }
        }

        for (int i = 0; i < n; i++) {
            suma += m[i][n - 1 - i];
        }

        System.out.println("Suma: " + suma);
    }
}
