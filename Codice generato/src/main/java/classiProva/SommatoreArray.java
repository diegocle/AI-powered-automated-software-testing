package classiProva;

public class SommatoreArray {
    public static int sommaArray(int[] array) {
        // Gestisci il caso in cui l'array sia nullo o vuoto
        if (array == null || array.length == 0) {
            return 0;
        }

        int somma = 0;

        // Calcola la somma degli elementi dell'array
        for (int numero : array) {
            somma += numero;
        }

        return somma;
    }

}
