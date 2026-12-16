/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Scaccia Lorenzo
 */
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ContoCorrente {
    private int saldo;
    private String movimenti;

    public ContoCorrente(int saldoIniziale) {
        this.saldo = saldoIniziale;
        this.movimenti = "Saldo iniziale: " + saldoIniziale + " euro\n";
    }

    // synchronized
    public synchronized void preleva(String nomeCorrentista, int importo) {
        System.out.println(nomeCorrentista + " vuole prelevare " + importo +
                " euro. (Saldo attuale: " + saldo + ")");

        try {
            Thread.sleep(1500); // Pausa per testare la concorrenza
        } catch (InterruptedException e) {
            System.err.println("Errore durante il prelievo: " + e.getMessage());
        }

        if (saldo >= importo) {
            saldo = saldo - importo;
            String frase = nomeCorrentista + " ha prelevato " + importo + " euro. Saldo rimanente: " + saldo;
            System.out.println("-> " + frase);
            movimenti = movimenti + frase + "\n";
        } else {
            String frase = "Saldo insufficiente per " + nomeCorrentista + " (richiesti " + importo + " euro). Prelievo annullato";
            System.out.println("-> " + frase);
            movimenti = movimenti + frase + "\n";
        }
    }

    public synchronized void versa(String nomeCorrentista, int importo) {
        System.out.println(nomeCorrentista + " sta versando " + importo + " euro");

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            System.err.println("Errore durante il versamento: " + e.getMessage());
        }

        saldo = saldo + importo;
        String frase = nomeCorrentista + " ha versato " + importo + " euro. Saldo attuale: " + saldo;
        System.out.println("-> " + frase);
        movimenti = movimenti + frase + "\n";
    }

    public synchronized int getSaldo() {
        return saldo;
    }

    public synchronized void stampaMovimenti(String nomeFile) {
        // Uso del try-with-resources con BufferedWriter
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomeFile))) {
            writer.write(movimenti);
            System.out.println("Storico salvato nel file: " + nomeFile);
        } catch (IOException e) {
            System.err.println("Errore nella scrittura del file: " + e.getMessage());
        }
    }
}