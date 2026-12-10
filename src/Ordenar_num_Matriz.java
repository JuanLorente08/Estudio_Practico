public class Ordenar_num_Matriz {
    public static void main (String[]args){
        int[][] bingo = {
                {26, 25, 42, 31},
                {26, 25, 42, 31},
                {26, 25, 42, 31}
        };
        System.out.println("La matriz inicial es: ");
        for (int i = 0; i < bingo.length; i++) {
            for (int j = 0; j < bingo.length; j++) {
                System.out.print(bingo[i][j] + " ");
            }
            System.out.println();
        }

        for (int i = 0; i < bingo.length; i++) {
            for (int j = 0; j < bingo.length; j++) {
                for (int k = 0; k < bingo.length; k++) {
                    for (int l = 0; l < bingo.length; l++) {
                        if (bingo[i][j] > bingo[k][l]) {
                            //Esto es exacatemente igual que con el array pero esta vez con dos dimensiones
                            int aux = bingo[i][j];
                            bingo[i][j] = bingo[k][l];
                            bingo[k][l] = aux;
                        }
                    }
                }
            }
        }

        System.out.println();
        System.out.println("La matriz ordenada es: ");
        for (int i = 0; i < bingo.length; i++) {
            for (int j = 0; j < bingo.length; j++) {
                System.out.print(bingo[i][j] + " ");
            }
            System.out.println();
        }
    }
}
