import java.util.Random;

public class Main {
    static void main(String[] args) {
        Random aleat = new Random();
        char[] letras = {'A', 'B', 'C', 'D'};

        char letraAleatoria = letras[aleat.nextInt(letras.length)];
        System.out.println(letraAleatoria);
    }
}
