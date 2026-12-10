public class Ordenacion_numeros {
    public static void main(String[] args) {
        int[] primitiva = {26, 25, 42, 31};
        System.out.println("El array inicial es: ");

        for (int i = 0; i < primitiva.length; i++) {
            System.out.print(primitiva[i] + " ");
        }
        System.out.println();
        int[][] bingo = {
                {26, 25, 42, 31},
                {26, 25, 42, 31},
                {26, 25, 42, 31}
        };

        for (int i = 0; i < primitiva.length; i++) {
            // Editado: empezamos en i + 1 para comparar con los siguientes números.
            for (int j = i + 1; j < primitiva.length; j++) {
                if (primitiva[i] > primitiva[j]) {
                    // Editado: guardamos el número de la posición i antes de intercambiar.
                    int aux = primitiva[i];
                    primitiva[i] = primitiva[j];
                    primitiva[j] = aux;
                }
            }
        }

        System.out.println("El array ordenadro quedaria: ");
        for (int i = 0; i < primitiva.length; i++) {
            System.out.print(primitiva[i] + " ");
        }
    }
}