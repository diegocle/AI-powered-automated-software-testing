package classiProva;

import java.util.HashMap;
import java.util.Map;

public class Banca {

    private Map<String, Double> contiCorrenti;

    /**
     * Costruttore della classe classi.Banca.
     */
    public Banca() {
        contiCorrenti = new HashMap<>();
    }

    /**
     * Metodo per aprire un nuovo conto corrente per un cliente.
     * @param numeroConto Il numero del conto corrente da aprire.
     * @return true se il conto è stato aperto con successo, false se il conto esiste già.
     */
    public boolean apriConto(String numeroConto) {
        if (numeroConto!=null && numeroConto!="" && !contiCorrenti.containsKey(numeroConto)) {
            Double saldoIniziale = 0.0;
            contiCorrenti.put(numeroConto, saldoIniziale);
            return true;
        }
        return false;
    }

    /**
     * Metodo per depositare denaro in un conto corrente.
     * @param numeroConto Il numero del conto corrente in cui depositare.
     * @param importo L'importo da depositare.
     * @return true se il deposito è stato effettuato con successo, false se il conto non esiste.
     */
    public boolean deposita(String numeroConto, double importo) {
        if (importo>0 && contiCorrenti.containsKey(numeroConto)) {
            double saldoAttuale = contiCorrenti.get(numeroConto);
            double nuovoSaldo = saldoAttuale + importo;
            contiCorrenti.put(numeroConto, nuovoSaldo);
            return true;
        }
        return false;
    }

    /**
     * Metodo per prelevare denaro da un conto corrente.
     * @param numeroConto Il numero del conto corrente da cui prelevare.
     * @param importo L'importo da prelevare.
     * @return true se il prelievo è stato effettuato con successo, false se il conto non esiste o il saldo è insufficiente.
     */
    public boolean preleva(String numeroConto, double importo) {
        if (importo>0 && contiCorrenti.containsKey(numeroConto)) {
            double saldoAttuale = contiCorrenti.get(numeroConto);
            if (saldoAttuale >= importo) {
                double nuovoSaldo = saldoAttuale - importo;
                contiCorrenti.put(numeroConto, nuovoSaldo);
                return true;
            }
        }
        return false;
    }

    /**
     * Metodo per ottenere il saldo di un conto corrente.
     * @param numeroConto Il numero del conto corrente da cui ottenere il saldo.
     * @return Il saldo del conto corrente o null se il conto non esiste.
     */
    public Double getSaldo(String numeroConto) {
        return contiCorrenti.get(numeroConto);
    }

    /**
     * Metodo per ottenere la mappa di tutti i conti correnti.
     * @return La mappa dei conti correnti.
     */
    public Map<String, Double> getContiCorrenti() {
        return new HashMap<>(contiCorrenti);
    }
}

