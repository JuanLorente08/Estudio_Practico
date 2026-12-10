public class Ordenacion_numeros {
    public static void main (String[]args ){
        for (int i = 0; i < primitiva.lenght; i++) {
            for (int j = 0; j < primitiva.lenght; j++) {
                if(primitiva[i] > primitiva[j]){
                    int aux = primitiva[0];
                    primitiva[i] = primitiva[j];
                    primitiva[j] = aux;
                }
            }
        }
    }
}
