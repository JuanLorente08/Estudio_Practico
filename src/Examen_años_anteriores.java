import java.util.Random;
import java.util.Scanner;

public class Examen_años_anteriores {

    static int filamax = 12;
    static int colmax = 12;
    static int vidasA = 5;
    static int vidasS = 5;
    static int contmobsA = 0;
    static int contmobsS = 0;
    static int escudoA = 0;
    static int escudoS = 0;
    static char PortalE = 'E';
    static char PortalT = 'T';
    static char libre = 'L';
    static char jugA = 'A';
    static char jugS = 'S';
    static char muro = '#';
    static char mobs = 'M';
    static char pociones = 'P';

    static void imprimir_matriz(char[][] matriz){
        for (int i = 0; i < filamax; i++) {
            for (int j = 0; j < colmax; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main (String[]args){
        char [][] matriz = new char [filamax][colmax];
        for (int i = 0; i < filamax; i++) {
            for (int j = 0; j < colmax; j++) {
                matriz[i][j] = libre;
            }
        }

        // Posiciono y oficializo las posiciones
        matriz[0][0] = jugA;
        int filOficialA = 0;
        int colOficialA = 0;
        matriz[11][11] = jugS;
        int filOficialS = 0;
        int colOficialS = 0;

        Random alea = new Random();
        int filaAl = -1;
        int colAl = -1;

        // Muro
        for (int i = 0; i < 10; i++) {
         do {
             filaAl = alea.nextInt(filamax);
             colAl = alea.nextInt(colmax);
         } while (matriz[filaAl][colAl] != libre);
         matriz[filaAl][colAl] = muro;
        }

        // Mobs enemigos
        for (int i = 0; i < 12; i++) {
            do {
                filaAl = alea.nextInt(filamax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = mobs;
        }

        //Pociones
        for (int i = 0; i < 4; i++) {
            do {
                filaAl = alea.nextInt(filamax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = pociones;
        }

        //Portales E
        int filE1 = 0;
        int colE1 = 0;
        int filE2 = 0;
        int colE2 = 0;
        for (int i = 0; i < 10; i++) {
            do {
                filaAl = alea.nextInt(filamax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = PortalE;
            if (i == 0){
                filE1 = filaAl;
                colE1 = colAl;
            } else if (i == 1) {
                filE2 = filaAl;
                colE2 = colAl;
            }
        }

        //Portales T
        int filT1 = 0;
        int colT1 = 0;
        int filT2 = 0;
        int colT2 = 0;
        for (int i = 0; i < 10; i++) {
            do {
                filaAl = alea.nextInt(filamax);
                colAl = alea.nextInt(colmax);
            } while (matriz[filaAl][colAl] != libre);
            matriz[filaAl][colAl] = PortalE;
            if (i == 0){
                filT1 = filaAl;
                colT1 = colAl;
            } else if (i == 1) {
                filT2 = filaAl;
                colT2 = colAl;
            }
        }
        imprimir_matriz(matriz);
        Scanner lector = new Scanner(System.in);
        int filAnteriorA = 0;
        int colAnteriorA = 0;
        int filAnteriorS = 0;
        int colAnteriorS = 0;

        // De momento solo para el jugador A
        do {
            filAnteriorA = filOficialA;
            colAnteriorA = colOficialA;
            System.out.print("Dime tu proximo movimiento: ");
            char mov = lector.next().charAt(0);

            if (mov == 'W'){
                filOficialA--;
            } else if (mov == 'A') {
                colOficialA--;
            } else if (mov == 'S') {
                filOficialA++;
            } else if (mov == 'D') {
                colOficialA++;
            }

            if (filOficialA < 0 || filOficialA > 11 || colOficialA < 0 || colOficialA > 11){
                if(filOficialA < 0){
                    filOficialA = filamax - 1;
                }
                else if(filOficialA >= filamax){
                    filOficialA = 0;
                }

                if(colOficialA < 0){
                    colOficialA = colmax - 1;
                }
                else if(colOficialA >= colmax){
                    colOficialA = 0;
                }
            } else {
                if (matriz[filOficialA][colOficialA] == libre){
                    matriz[filAnteriorA][colAnteriorA] = libre;
                    matriz[filOficialA][colOficialA] = jugA;
                }else if (matriz[filOficialA][colOficialA] == mobs){
                    if (escudoA > 0){
                        System.out.println("Escudo destruido");
                        escudoA--;
                    } else {
                        vidasA--;
                        System.out.println("Te has topado con un mob -1 vida");
                    }
                    contmobsA++;
                    System.out.println("Llevas " + contmobsA + " mobs comidos en total");
                    matriz[filAnteriorA][colAnteriorA] = libre;
                    matriz[filOficialA][colOficialA] = jugA;
                } else if (matriz[filOficialA][colOficialA] == pociones) {
                    vidasA = vidasA + 2;
                    System.out.println("Has encontrado una poción + 2 vidas");
                    matriz[filAnteriorA][colAnteriorA] = libre;
                    matriz[filOficialA][colOficialA] = jugA;
                } else if (matriz[filOficialA][colOficialA] == muro) {
                    filOficialA = filAnteriorA;
                    colOficialA = colAnteriorA;
                    System.out.println("Te has topado con un muro si quieres pasarlo tendras que rodearlo");
                } else if (filOficialA == filE1 && colOficialA == colE1) {
                    filOficialA = filE2;
                    colOficialA = colE2;
                    matriz[filAnteriorA][colAnteriorA] = libre;
                    escudoA++;
                    System.out.println("Se ha recargado el escudo");
                } else if (filOficialA == filE2 && colOficialA == colE2) {
                    filOficialA = filE1;
                    colOficialA = colE1;
                    matriz[filAnteriorA][colAnteriorA] = libre;
                    escudoA++;
                    System.out.println("Se ha recargado el escudo");
                } else if (filOficialA == filT1 && colOficialA == colT1) {
                    filOficialA = filT2;
                    colOficialA = colT2;
                    matriz[filAnteriorA][colAnteriorA] = libre;
                    System.out.println("Le has restado una vida al jugador S");
                    vidasS--;
                    if (vidasS == 0){
                        System.out.println("Ha ganado el jugador A");
                        System.exit(0);
                    }
                } else if (filOficialA == filT2 && colOficialA == colT2) {
                    filOficialA = filT1;
                    colOficialA = colT1;
                    matriz[filAnteriorA][colAnteriorA] = libre;
                    System.out.println("Le has restado una vida al jugador S");
                    vidasS--;
                    if (vidasS == 0){
                        System.out.println("Ha ganado el jugador A");
                        System.exit(0);
                    }
                }
            }
            imprimir_matriz(matriz);


            System.out.println("Quieres realizar otro movimiento??");
            System.out.print("Escrive S si es que si N si es que no");
            System.out.print("Dime tu proximo movimiento: ");
            char selecconA = lector.next().charAt(0);
            if (selecconA == 'S'){
                filAnteriorA = filOficialA;
                colAnteriorA = colAnteriorA;
                System.out.print("Dime tu proximo movimiento: ");
                char mov2 = lector.next().charAt(0);

                if (mov2 == 'W'){
                    filOficialA--;
                } else if (mov2 == 'A') {
                    colOficialA--;
                } else if (mov2 == 'S') {
                    filOficialA++;
                } else if (mov2 == 'D') {
                    colOficialA++;
                }

                if (filOficialA < 0 || filOficialA > 11 || colOficialA < 0 || colOficialA > 11){
                    if(filOficialA < 0){
                        filOficialA = filamax - 1;
                    }
                    else if(filOficialA >= filamax){
                        filOficialA = 0;
                    }

                    if(colOficialA < 0){
                        colOficialA = colmax - 1;
                    }
                    else if(colOficialA >= colmax){
                        colOficialA = 0;
                    }
                } else {
                    if (matriz[filOficialA][colOficialA] == libre){
                        matriz[filAnteriorA][colAnteriorA] = libre;
                        matriz[filOficialA][colOficialA] = jugA;
                    }else if (matriz[filOficialA][colOficialA] == mobs){
                        if (escudoA > 0){
                            System.out.println("Escudo destruido");
                            escudoA--;
                        } else {
                            vidasA--;
                            System.out.println("Te has topado con un mob -1 vida");
                        }
                        contmobsA++;
                        System.out.println("Llevas " + contmobsA + " mobs comidos en total");
                        matriz[filAnteriorA][colAnteriorA] = libre;
                        matriz[filOficialA][colOficialA] = jugA;
                    } else if (matriz[filOficialA][colOficialA] == pociones) {
                        vidasA = vidasA + 2;
                        System.out.println("Has encontrado una poción + 2 vidas");
                        matriz[filAnteriorA][colAnteriorA] = libre;
                        matriz[filOficialA][colOficialA] = jugA;
                    } else if (matriz[filOficialA][colOficialA] == muro) {
                        filOficialA = filAnteriorA;
                        colOficialA = colAnteriorA;
                        System.out.println("Te has topado con un muro si quieres pasarlo tendras que rodearlo");
                    } else if (filOficialA == filE1 && colOficialA == colE1) {
                        filOficialA = filE2;
                        colOficialA = colE2;
                        matriz[filAnteriorA][colAnteriorA] = libre;
                        escudoA++;
                        System.out.println("Se ha recargado el escudo");
                    } else if (filOficialA == filE2 && colOficialA == colE2) {
                        filOficialA = filE1;
                        colOficialA = colE1;
                        matriz[filAnteriorA][colAnteriorA] = libre;
                        escudoA++;
                        System.out.println("Se ha recargado el escudo");
                    } else if (filOficialA == filT1 && colOficialA == colT1) {
                        filOficialA = filT2;
                        colOficialA = colT2;
                        matriz[filAnteriorA][colAnteriorA] = libre;
                        System.out.println("Le has restado una vida al jugador S");
                        vidasS--;
                        if (vidasS == 0){
                            System.out.println("Ha ganado el jugador A");
                            System.exit(0);
                        }
                    } else if (filOficialA == filT2 && colOficialA == colT2) {
                        filOficialA = filT1;
                        colOficialA = colT1;
                        matriz[filAnteriorA][colAnteriorA] = libre;
                        System.out.println("Le has restado una vida al jugador S");
                        vidasS--;
                        if (vidasS == 0){
                            System.out.println("Ha ganado el jugador A");
                            System.exit(0);
                        }
                    }
                }
            } else if (selecconA == 'N') {
                System.out.println("Continua el jugador S");
            }
            imprimir_matriz(matriz);

            filAnteriorS = filOficialS;
            colAnteriorS = colOficialS;
            System.out.print("Dime tu proximo movimiento: ");
            char mov3 = lector.next().charAt(0);

            if (mov3 == 'W'){
                filOficialS--;
            } else if (mov3 == 'A') {
                colOficialS--;
            } else if (mov3 == 'S') {
                filOficialS++;
            } else if (mov3 == 'D') {
                colOficialS++;
            }

            if (filOficialS < 0 || filOficialS > 11 || colOficialS < 0 || colOficialS > 11){
                if(filOficialS < 0){
                    filOficialS = filamax - 1;
                }
                else if(filOficialS >= filamax){
                    filOficialS = 0;
                }

                if(colOficialS < 0){
                    colOficialS = colmax - 1;
                }
                else if(colOficialS >= colmax){
                    colOficialS = 0;
                }
            } else {
                if (matriz[filOficialS][colOficialS] == libre){
                    matriz[filAnteriorS][colAnteriorS] = libre;
                    matriz[filOficialS][colOficialS] = jugS;
                }else if (matriz[filOficialS][colOficialS] == mobs){
                    if (escudoS > 0){
                        System.out.println("Escudo destruido");
                        escudoS--;
                    } else {
                        vidasS--;
                        System.out.println("Te has topado con un mob -1 vida");
                    }
                    contmobsS++;
                    System.out.println("Llevas " + contmobsS + " mobs comidos en total");
                    matriz[filAnteriorS][colAnteriorS] = libre;
                    matriz[filOficialS][colOficialS] = jugS;
                } else if (matriz[filOficialS][colOficialS] == pociones) {
                    vidasS = vidasS + 2;
                    System.out.println("Has encontrado una poción + 2 vidas");
                    matriz[filAnteriorS][colAnteriorS] = libre;
                    matriz[filOficialS][colOficialS] = jugS;
                } else if (matriz[filOficialS][colOficialS] == muro) {
                    filOficialS = filAnteriorS;
                    colOficialS = colAnteriorS;
                    System.out.println("Te has topado con un muro si quieres pasarlo tendras que rodearlo");
                } else if (filOficialS == filE1 && colOficialS == colE1) {
                    filOficialS = filE2;
                    colOficialS = colE2;
                    matriz[filAnteriorS][colAnteriorS] = libre;
                    escudoS++;
                    System.out.println("Se ha recargado el escudo");
                } else if (filOficialS == filE2 && colOficialS == colE2) {
                    filOficialS = filE1;
                    colOficialS = colE1;
                    matriz[filAnteriorS][colAnteriorS] = libre;
                    escudoS++;
                    System.out.println("Se ha recargado el escudo");
                } else if (filOficialS == filT1 && colOficialS == colT1) {
                    filOficialS = filT2;
                    colOficialS = colT2;
                    matriz[filAnteriorS][colAnteriorS] = libre;
                    System.out.println("Le has restado una vida al jugador S");
                    vidasA--;
                    if (vidasA == 0){
                        System.out.println("Ha ganado el jugador A");
                        System.exit(0);
                    }
                } else if (filOficialS == filT2 && colOficialS == colT2) {
                    filOficialS = filT1;
                    colOficialS = colT1;
                    matriz[filAnteriorS][colAnteriorS] = libre;
                    System.out.println("Le has restado una vida al jugador S");
                    vidasA--;
                    if (vidasA == 0){
                        System.out.println("Ha ganado el jugador A");
                        System.exit(0);
                    }
                }
            }
            imprimir_matriz(matriz);


            System.out.println("Quieres realizar otro movimiento??");
            System.out.print("Escrive S si es que si N si es que no");
            System.out.print("Dime tu proximo movimiento: ");
            char selecconS = lector.next().charAt(0);
            if (selecconS == 'S'){
                filAnteriorS = filOficialS;
                colAnteriorS = colAnteriorS;
                System.out.print("Dime tu proximo movimiento: ");
                char mov4 = lector.next().charAt(0);

                if (mov4 == 'W'){
                    filOficialS--;
                } else if (mov4 == 'A') {
                    colOficialS--;
                } else if (mov4 == 'S') {
                    filOficialS++;
                } else if (mov4 == 'D') {
                    colOficialS++;
                }

                if (filOficialS < 0 || filOficialS > 11 || colOficialS < 0 || colOficialS > 11){
                    if(filOficialS < 0){
                        filOficialS = filamax - 1;
                    }
                    else if(filOficialS >= filamax){
                        filOficialS = 0;
                    }

                    if(colOficialS < 0){
                        colOficialS = colmax - 1;
                    }
                    else if(colOficialS >= colmax){
                        colOficialS = 0;
                    }
                } else {
                    if (matriz[filOficialS][colOficialS] == libre){
                        matriz[filAnteriorS][colAnteriorS] = libre;
                        matriz[filOficialS][colOficialS] = jugS;
                    }else if (matriz[filOficialS][colOficialS] == mobs){
                        if (escudoS > 0){
                            System.out.println("Escudo destruido");
                            escudoS--;
                        } else {
                            vidasS--;
                            System.out.println("Te has topado con un mob -1 vida");
                        }
                        contmobsS++;
                        System.out.println("Llevas " + contmobsS + " mobs comidos en total");
                        matriz[filAnteriorS][colAnteriorS] = libre;
                        matriz[filOficialS][colOficialS] = jugS;
                    } else if (matriz[filOficialS][colOficialS] == pociones) {
                        vidasS = vidasS + 2;
                        System.out.println("Has encontrado una poción + 2 vidas");
                        matriz[filAnteriorS][colAnteriorS] = libre;
                        matriz[filOficialS][colOficialS] = jugS;
                    } else if (matriz[filOficialS][colOficialS] == muro) {
                        filOficialS = filAnteriorS;
                        colOficialS = colAnteriorS;
                        System.out.println("Te has topado con un muro si quieres pasarlo tendras que rodearlo");
                    } else if (filOficialS == filE1 && colOficialS == colE1) {
                        filOficialS = filE2;
                        colOficialS = colE2;
                        matriz[filAnteriorS][colAnteriorS] = libre;
                        escudoS++;
                        System.out.println("Se ha recargado el escudo");
                    } else if (filOficialS == filE2 && colOficialS == colE2) {
                        filOficialS = filE1;
                        colOficialS = colE1;
                        matriz[filAnteriorS][colAnteriorS] = libre;
                        escudoS++;
                        System.out.println("Se ha recargado el escudo");
                    } else if (filOficialS == filT1 && colOficialS == colT1) {
                        filOficialS = filT2;
                        colOficialS = colT2;
                        matriz[filAnteriorS][colAnteriorS] = libre;
                        System.out.println("Le has restado una vida al jugador S");
                        vidasA--;
                        if (vidasA == 0){
                            System.out.println("Ha ganado el jugador A");
                            System.exit(0);
                        }
                    } else if (filOficialS == filT2 && colOficialS == colT2) {
                        filOficialS = filT1;
                        colOficialS = colT1;
                        matriz[filAnteriorS][colAnteriorS] = libre;
                        System.out.println("Le has restado una vida al jugador S");
                        vidasA--;
                        if (vidasA == 0){
                            System.out.println("Ha ganado el jugador A");
                            System.exit(0);
                        }
                    }
                }
            } else if (selecconA == 'N') {
                System.out.println("Continua el jugador S");
            }
            imprimir_matriz(matriz);


        } while (vidasA > 0 || vidasS > 0);

        //Sistema pra finalizar el juego en caso de que se queden sin vidas los jugadores

        if (vidasA == 0){
            System.out.println("El jugador A no tiene mas vidas");
            System.out.println("Fin del juego");
            System.exit(0);
        } else if (vidasS == 0) {
            System.out.println("El jugador S no tiene mas vidas");
            System.out.println("Fin del juego");
            System.exit(0);
        }
    }
}
