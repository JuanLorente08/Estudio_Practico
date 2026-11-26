// Poner pocion que haga que el personaje se mueva sin hacer caso al codigo
// Definir variable
// Cuando pase por esa casrilla bucle for
// Que
import java.util.Random;
import java.util.Scanner;

public class ActividadRepaso {
    static int MAX_FIL_YODA = 10;
    static int MAX_COL_YODA = 10;
    static int MAX_FIL_DM = 10;
    static int MAX_COL_DM = 10;
    static int vidas = 10;
    static int ContadorFinal = 0;
    static char YODA = 'Y';
    static char LIBRE = 'L';
    static char fin = 'F';
    static char MURO = 'M';
    static char VADER = 'V';
    static char POCIMA = 'P';
    static char Pocima2 = '@';

    static void imprimir_Tablero(char[][] tableroYoda){
        for (int i = 0; i < MAX_FIL_YODA; i++) {
            for (int j = 0; j < MAX_COL_YODA; j++) {
                System.out.print(tableroYoda[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        char[][] tableroYoda = new char[MAX_FIL_YODA][MAX_COL_YODA];

        for (int i = 0; i < MAX_FIL_YODA; i++) {
            for (int j = 0; j < MAX_COL_YODA; j++) {
                tableroYoda[i][j] = LIBRE;
            }
        }
        tableroYoda[9][9] = fin;

        // Posición aleatoria del Yoda
        Random aleat = new Random();
        int filaAl = -1;
        int colAl = -1;
        int filaOficialYoda = -1;
        int columnaOficialYoda = -1;
        for (int i = 0; i < 1; i++) {
            do{
                filaAl = aleat.nextInt(MAX_FIL_YODA);
                colAl = aleat.nextInt(MAX_COL_YODA);
            }while(tableroYoda[filaAl][colAl]!=LIBRE);
            tableroYoda[filaAl][colAl] = YODA;
        }
        // OFICIALIZO LAS POSICIONES DE MI YODA
        filaOficialYoda = filaAl;
        columnaOficialYoda = colAl;

        // Muro
        for (int i = 0; i < 10; i++) {
            do{
                filaAl = aleat.nextInt(MAX_FIL_YODA);
                colAl = aleat.nextInt(MAX_COL_YODA);
            }while(tableroYoda[filaAl][colAl]!=LIBRE);
            tableroYoda[filaAl][colAl] = MURO;
        }
        // Vader
        for (int i = 0; i < 7; i++) {
            do{
                filaAl = aleat.nextInt(MAX_FIL_YODA);
                colAl = aleat.nextInt(MAX_COL_YODA);
            }while(tableroYoda[filaAl][colAl]!=LIBRE);
            tableroYoda[filaAl][colAl] = VADER;
        }
        // Pocima
        for (int i = 0; i < 5; i++) {
            do{
                filaAl = aleat.nextInt(MAX_FIL_YODA);
                colAl = aleat.nextInt(MAX_COL_YODA);
            }while(tableroYoda[filaAl][colAl]!=LIBRE);
            tableroYoda[filaAl][colAl] = POCIMA;
        }

        // Poscima con el efecto de volverse loco
        for (int i = 0; i < 1; i++) {
            do{
                filaAl = aleat.nextInt(MAX_FIL_YODA);
                colAl = aleat.nextInt(MAX_COL_YODA);
            }while(tableroYoda[filaAl][colAl]!=LIBRE);
            tableroYoda[filaAl][colAl] = Pocima2;
        }
        imprimir_Tablero(tableroYoda);

        // EMPIEZA EL JUEGO !!!
        Scanner lector = new Scanner(System.in);
        do {
            System.out.println("EMPIEZA EL JUEGO!!");
            System.out.println("Te mueves en WASD");
            System.out.println("Dime una letra de movimiento !!");
            char mov = lector.next().charAt(0);
            int filaAnteriorYoda = filaOficialYoda;
            int colAnteriorYoda = columnaOficialYoda;
            switch (mov){ // W, A, S o D
                case 'W':
                    filaOficialYoda = filaOficialYoda - 1;
                    break;
                case 'A':
                    columnaOficialYoda = columnaOficialYoda - 1;
                    break;
                case 'S':
                    filaOficialYoda = filaOficialYoda + 1;
                    break;
                case 'D':
                    columnaOficialYoda = columnaOficialYoda + 1;
                    break;
            }
            // Y SI YODA SE SALE DEL TABLERO ??????????????????
            if(
                    filaOficialYoda < 0 ||
                            filaOficialYoda > 9 ||
                            columnaOficialYoda < 0 ||
                            columnaOficialYoda > 9
            ){
                System.out.println("EHHHHHHHH!!!!!!!!!!!!");
                System.out.println("LÍMITE DE TABLERO!!!!!!");
                filaOficialYoda = filaAnteriorYoda;
                columnaOficialYoda = colAnteriorYoda;
            }else{
                if(tableroYoda[filaOficialYoda][columnaOficialYoda] == MURO){
                    System.out.println("NO PUEDES PASAR!!!!!");
                    filaOficialYoda = filaAnteriorYoda;
                    columnaOficialYoda = colAnteriorYoda;
                }else if(tableroYoda[filaOficialYoda][columnaOficialYoda] == POCIMA){
                    tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
                    tableroYoda[filaAnteriorYoda][colAnteriorYoda] = LIBRE;
                    vidas++;
                }else if(tableroYoda[filaOficialYoda][columnaOficialYoda] == VADER){
                    tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
                    tableroYoda[filaAnteriorYoda][colAnteriorYoda] = LIBRE;
                    vidas--;
                }else if(tableroYoda[filaOficialYoda][columnaOficialYoda] == LIBRE){
                    tableroYoda[filaOficialYoda][columnaOficialYoda] = YODA;
                    tableroYoda[filaAnteriorYoda][colAnteriorYoda] = LIBRE;
                }else if(tableroYoda[filaOficialYoda][columnaOficialYoda] == fin){
                    ContadorFinal++;
                } else if (tableroYoda[filaOficialYoda][columnaOficialYoda] == Pocima2) {
                    // Que se repita durante 5 turnos
                    System.out.println("El programa se ha vueto loco durante 5 turnos aprovechalo");
                    for (int i = 0; i < 5; i++) {
                        switch (mov){ // W, A, S o D
                            case 'W':
                                filaOficialYoda = filaOficialYoda + 1;
                                break;
                            case 'A':
                                columnaOficialYoda = columnaOficialYoda + 1;
                                break;
                            case 'S':
                                filaOficialYoda = filaOficialYoda - 1;
                                break;
                            case 'D':
                                columnaOficialYoda = columnaOficialYoda + 1;
                                columnaOficialYoda = columnaOficialYoda - 1;
                                break;
                            case 'I': // Especie de inventario
                                System.out.println("Te quedan " + vidas + " vidas");
                                break;
                        }
                    }
                }

            }
            imprimir_Tablero(tableroYoda);

        }while(vidas>0 || ContadorFinal == 1);
    }
}
