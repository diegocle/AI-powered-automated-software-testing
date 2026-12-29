package classiProva;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;

class BancaTest {

    private Banca banca;
    private String numeroConto;
    private double importo;

    @BeforeEach
    void setUp() {
        banca = new Banca();
        numeroConto = "12345";
        importo = 100.0;
    }

    @Test
    void testApriConto() {
        assertTrue(banca.apriConto(numeroConto));
        assertFalse(banca.apriConto(numeroConto));
    }

    @Test
    void testDeposita() {
        assertTrue(banca.apriConto(numeroConto));
        assertTrue(banca.deposita(numeroConto, importo));
        assertEquals(importo, banca.getSaldo(numeroConto));
        assertFalse(banca.deposita("99999", importo));
    }

    @Test
    void testPreleva() {
        assertTrue(banca.apriConto(numeroConto));
        assertTrue(banca.deposita(numeroConto, importo));
        assertTrue(banca.preleva(numeroConto, importo / 2));
        assertEquals(importo / 2, banca.getSaldo(numeroConto));
        assertFalse(banca.preleva(numeroConto, importo * 2));
        assertFalse(banca.preleva("99999", importo));
    }

    @Test
    void testGetSaldo() {
        assertTrue(banca.apriConto(numeroConto));
        assertTrue(banca.deposita(numeroConto, importo));
        assertEquals(importo, banca.getSaldo(numeroConto));
        assertNull(banca.getSaldo("99999"));
    }

    @Test
    void testGetContiCorrenti() {
        assertTrue(banca.apriConto(numeroConto));
        assertTrue(banca.deposita(numeroConto, importo));
        Map<String, Double> contiCorrenti = banca.getContiCorrenti();
        assertTrue(contiCorrenti.containsKey(numeroConto));
        assertEquals(importo, contiCorrenti.get(numeroConto));
    }

    @Test
    void testApriContoConNumeroContoNullo() {
        assertFalse(banca.apriConto(null));
    }

    @Test
    void testApriContoConNumeroContoVuoto() {
        assertFalse(banca.apriConto(""));
    }

    @Test
    void testDepositaConImportoNullo() {
        assertTrue(banca.apriConto(numeroConto));
        assertFalse(banca.deposita(numeroConto, 0.0));
    }

    @Test
    void testDepositaConImportoNegativo() {
        assertTrue(banca.apriConto(numeroConto));
        assertFalse(banca.deposita(numeroConto, -100.0));
    }

    @Test
    void testPrelevaConImportoNullo() {
        assertTrue(banca.apriConto(numeroConto));
        assertTrue(banca.deposita(numeroConto, importo));
        assertFalse(banca.preleva(numeroConto, 0.0));
    }

    @Test
    void testPrelevaConImportoNegativo() {
        assertTrue(banca.apriConto(numeroConto));
        assertTrue(banca.deposita(numeroConto, importo));
        assertFalse(banca.preleva(numeroConto, -100.0));
    }

    @Test
    void testPrelevaConSaldoInsufficiente() {
        assertTrue(banca.apriConto(numeroConto));
        assertTrue(banca.deposita(numeroConto, importo));
        assertFalse(banca.preleva(numeroConto, importo + 1.0));
    }

    @Test
    void testPrelevaConNumeroContoNullo() {
        assertFalse(banca.preleva(null, importo));
    }

    @Test
    void testPrelevaConNumeroContoVuoto() {
        assertFalse(banca.preleva("", importo));
    }
}