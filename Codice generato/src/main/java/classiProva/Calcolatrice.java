package classiProva;

public class Calcolatrice {
        // Metodo per l'addizione
        public static double addizione(double num1, double num2) {
            return num1 + num2;
        }

        // Metodo per la sottrazione
        public static double sottrazione(double num1, double num2) {
            return num1 - num2;
        }

        // Metodo per la moltiplicazione
        public static double moltiplicazione(double num1, double num2) {
            return num1 * num2;
        }

        // Metodo per la divisione
        public static double divisione(double num1, double num2) {
            if (num2 != 0) {
                return num1 / num2;
            } else {
                System.out.println("Errore: Divisione per zero non consentita.");
                return Double.NaN; // NaN (Not a Number) rappresenta un risultato indefinito o non valido
            }
        }
}
