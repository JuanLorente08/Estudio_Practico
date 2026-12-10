import java.util.Random;
import java.util.Scanner;

/*
Tablero inifinito
Portales
 */
public class Examen_chaty_repaso {
    static int filamax = 10;
    static int colmax = 10;
    static int vidas = 5;
    static int contllaves = 0;

    static char libre = '*';
    static char fin = 'F';
    static char mago = 'M';
    static char muro = '#';
    static char enemigos = 'E';
    static char vidasPociones = 'V';
    static char llaves = 'L';
    static char portales = 'P';

    public static void main(String[] args) {
        //Defino el tablero o la matriz
        char[][] matriz = new char[filamax][colmax];

        //Relleno de libre
        for (int i = 0; i < filamax; i++) {
            for (int j = 0; j < colmax; j++) {
                matriz[i][j] = libre;
            }
        }

        //Posiciono la posicion del final
        matriz[filamax - 1][colmax - 1] = fin;

        //Posiciono al mago aleatoriamente
        Random alea = new Random();
        int filaAl = -1;
        int colAl = -1;
        int filaOficialMago = -1;
        int colOficialMago = -1;
        for (int i = 0; i < 1; i++) {
            do {
                filaAl = alea.nextInt(filamax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = mago;
        }
        filaOficialMago = filaAl;
        colOficialMago = colAl;

        //12 muros aleatorios
        for (int i = 0; i < 12; i++) {
            do {
                filaAl = alea.nextInt(filamax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = muro;
        }

        // 8 enemigos
        for (int i = 0; i < 8; i++) {
            do {
                filaAl = alea.nextInt(filamax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = enemigos;
        }

        //5 vidas
        for (int i = 0; i < 5; i++) {
            do {
                filaAl = alea.nextInt(filamax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = vidasPociones;
        }

        // 3 llaves
        for (int i = 0; i < 3; i++) {
            do {
                filaAl = alea.nextInt(filamax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = llaves;
        }

        //Portales
        int filaport1 = 0;
        int colport1 = 0;
        int filaport2 = 0;
        int colport2 = 0;
        for (int i = 0; i < 2; i++) {
            do {
                filaAl = alea.nextInt(filamax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = portales;
            if (i == 0) {
                filaport1 = filaAl;
                colport1 = colAl;
            } else {
                filaport2 = filaAl;
                colport2 = colAl;
            }
        }

        for (int i = 0; i < filamax; i++) {
            for (int j = 0; j < colmax; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        Scanner lector = new Scanner(System.in);
        int filaAnterior = -1;
        int colAnterior = -1;
        do {
            filaAnterior = filaOficialMago;
            colAnterior = colOficialMago;
            System.out.print("Dime tu proximo movimiento: ");
            char mov = lector.next().charAt(0);
            if (mov == 'W') {
                filaOficialMago--;
            } else if (mov == 'A') {
                colOficialMago--;
            } else if (mov == 'S') {
                filaOficialMago++;
            } else if (mov == 'D') {
                colOficialMago++;
            }

            if (filaOficialMago < 0){
                filaOficialMago = filamax -1;
                matriz[filaAnterior][colAnterior] = libre;
            } else if (filaOficialMago >= filamax){
                filaOficialMago = 0;
                matriz[filaAnterior][colAnterior] = libre;
            } else if (colOficialMago < 0){
                colOficialMago = colmax -1;
                matriz[filaAnterior][colAnterior] = libre;
            } else if (colOficialMago >= colmax){
                colOficialMago = 0;
                matriz[filaAnterior][colAnterior] = libre;
            }
                if (matriz[filaOficialMago][colOficialMago] == libre) {
                    matriz[filaOficialMago][colOficialMago] = mago;
                    matriz[filaAnterior][colAnterior] = libre;
                } else if (matriz[filaOficialMago][colOficialMago] == enemigos) {
                    vidas--;
                    System.out.println("Te han quitado una vida");
                    matriz[filaOficialMago][colOficialMago] = mago;
                    matriz[filaAnterior][colAnterior] = libre;
                } else if (matriz[filaOficialMago][colOficialMago] == vidasPociones) {
                    vidas = vidas + 2;
                    System.out.println("Has recuperado 2 vidas");
                    matriz[filaOficialMago][colOficialMago] = mago;
                    matriz[filaAnterior][colAnterior] = libre;
                } else if (matriz[filaOficialMago][colOficialMago] == muro) {
                    System.out.println("Te has topado con un muro y no puedes pasar tendras que rodear");
                    filaOficialMago = filaAnterior;
                    colOficialMago = colAnterior;
                } else if (matriz[filaOficialMago][colOficialMago] == llaves) {
                    contllaves++;
                    System.out.println("Muy bien has encontrado una llave");
                    System.out.println("Ahora tienes " + llaves + " llaves");
                    matriz[filaOficialMago][colOficialMago] = mago;
                    matriz[filaAnterior][colAnterior] = libre;
                    if (contllaves == 3) {
                        System.out.println("Ya puedes ir al final");
                    } else {
                        int restollaves = 3 - contllaves;
                        System.out.println("Te quedan " + restollaves + " por encontrar");
                    }
                } else if (matriz[filaOficialMago][colOficialMago] == fin) {
                    if (contllaves == 3) {
                        System.out.println("Enorabuena has acabado el juego");
                        matriz[filaOficialMago][colOficialMago] = mago;
                        matriz[filaAnterior][colAnterior] = libre;
                        System.exit(0);
                    } else {
                        System.out.println("Aun te quedan llaves por encontrar");
                        filaOficialMago = filaAnterior;
                        colOficialMago = colAnterior;
                    }
                } else if (filaOficialMago == filaport1 && colOficialMago == colport1) {
                    System.out.println("Te has topado con un portal el cual ta va a teletransportar");
                    filaOficialMago = filaport2;
                    colOficialMago = colport2;
                    matriz[filaOficialMago][colOficialMago] = mago;
                    matriz[filaAnterior][colAnterior] = libre;
                    matriz[filaport1][colport1] = libre;
                } else if (filaOficialMago == filaport2 && colOficialMago == colport2) {
                    System.out.println("Te has topado con un portal el cual ta va a teletransportar");
                    filaOficialMago = filaport1;
                    colOficialMago = colport1;
                    matriz[filaOficialMago][colOficialMago] = mago;
                    matriz[filaAnterior][colAnterior] = libre;
                    matriz[filaport2][colport2] = libre;
                }
                for (int i = 0; i < filamax; i++) {
                    for (int j = 0; j < colmax; j++) {
                        System.out.print(matriz[i][j] + " ");
                    }
                    System.out.println();
                }
                System.out.println("Tienes " + vidas + " vidas");


        } while (vidas > 0) ;
        System.out.println("Has perdido");
        System.exit(0);
    }
}
