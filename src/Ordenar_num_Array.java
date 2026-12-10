public class Ordenar_num_Array {
    public static void main(String[] args) {
        int[] primitiva = {26, 25, 42, 31};
        System.out.println("El array inicial es: ");

        for (int i = 0; i < primitiva.length; i++) {
            System.out.print(primitiva[i] + " ");
        }
        System.out.println();

        for (int i = 0; i < primitiva.length; i++) {
            for (int j = i + 1; j < primitiva.length; j++) {
                if (primitiva[i] > primitiva[j]) {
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