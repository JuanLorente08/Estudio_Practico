public class Ordenacion_numeros {
    public static void main (String[]args ){
        int[] primitiva = {26, 25, 42, 31};
        int[][] bingo ={
                {26, 25, 42, 31},
                {26, 25, 42, 31},
                {26, 25, 42, 31}
        };
        for (int i = 0; i < primitiva.length; i++) {
            for (int j = 0; j < primitiva.length; j++) {
                if(primitiva[i] > primitiva[j]){
                    int aux = primitiva[0];
                    primitiva[i] = primitiva[j];
                    primitiva[j] = aux;
                }
            }
        }
    }
}
