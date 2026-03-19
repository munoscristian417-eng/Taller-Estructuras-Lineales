
public class Ejercicio13 {

    public static void main(String[] args) {

        int n = 3;
        int[][] m = new int[n][n];
        boolean sim = true;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                m[i][j] = (int) (Math.random() * 10);
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (m[i][j] != m[j][i]) {
                    sim = false;
                }
            }
        }

        System.out.println("Simetrica: " + sim);
    }
}
