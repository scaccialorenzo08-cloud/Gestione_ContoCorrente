/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


/**
 *
 * @author Scaccia Lorenzo
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Inserisci il saldo iniziale del conto: ");
        int saldoIniziale = scanner.nextInt();

        ContoCorrente c = new ContoCorrente(saldoIniziale);

        System.out.print("Inserisci il nome del primo correntista: ");
        String nome1 = scanner.next();

        System.out.print("Inserisci il nome del secondo correntista: ");
        String nome2 = scanner.next();

        System.out.print("Inserisci il nome del terzo correntista: ");
        String nome3 = scanner.next();

        System.out.print("\nInserisci il saldo iniziale del secondo conto: ");
        int saldoIniziale2 = scanner.nextInt();

        ContoCorrente c2Conto = new ContoCorrente(saldoIniziale2);

        System.out.print("Inserisci il nome del primo correntista (secondo conto): ");
        String nome4 = scanner.next();

        System.out.print("Inserisci il nome del secondo correntista (secondo conto): ");
        String nome5 = scanner.next();

        int numOperazioni = 3;

        //  Runnable
        Correntista c1 = new Correntista(nome1, c, numOperazioni);
        Correntista c2 = new Correntista(nome2, c, numOperazioni);
        Correntista c3 = new Correntista(nome3, c, numOperazioni);

        Correntista c4 = new Correntista(nome4, c2Conto, numOperazioni);
        Correntista c5 = new Correntista(nome5, c2Conto, numOperazioni);

        // wrapping nei Thread(implements runnable)
        Thread t1 = new Thread(c1);
        Thread t2 = new Thread(c2);
        Thread t3 = new Thread(c3);
        Thread t4 = new Thread(c4);
        Thread t5 = new Thread(c5);
        // Avvio dei thread
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
            t5.join();
        } catch (InterruptedException e) {
            System.err.println("Errore nell'attesa dei thread: " + e.getMessage());
        }

        System.out.println("\nSaldo finale del conto: " + c.getSaldo() + " euro.");
        System.out.println("Saldo finale del secondo conto: " + c2Conto.getSaldo() + " euro.");

        c.stampaMovimenti("movimenti_conto1.txt");
        c2Conto.stampaMovimenti("movimenti_conto2.txt");

        scanner.close();
    }
}