/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Scaccia Lorenzo
 */
public class Correntista implements Runnable {
    private String nome;
    private ContoCorrente conto;
    private int numeroOperazioni;

    public Correntista(String nome, ContoCorrente conto, int numeroOperazioni) {
        this.nome = nome;
        this.conto = conto;
        this.numeroOperazioni = numeroOperazioni;
    }

    @Override
    public void run() {
        for (int i = 0; i < numeroOperazioni; i++) {
            int scelta = (int) (Math.random() * 2);
            int importo = (int) (Math.random() * 91) + 10;

            if (scelta == 0) {
                conto.versa(nome, importo);
            } else {
                conto.preleva(nome, importo);
            }
        }
    }
}