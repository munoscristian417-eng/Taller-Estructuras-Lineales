
public class Ejercicio11 {

    public static void main(String[] args) {

        int[][] m = new int[3][3];
        int buscar = 5;
        boolean enc = false;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                m[i][j] = (int) (Math.random() * 10);
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (m[i][j] == buscar) {
                    System.out.println("Encontrado en " + i + "," + j);
                    enc = true;
                    break;
                }
            }
        }

        if (!enc) {
            System.out.println("No encontrado");
        }
    }
}
