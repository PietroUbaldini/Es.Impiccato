/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gobatti3j;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author pietro
 */
public class EsImpiccato {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Dichiarazione e inizializzazione
        Scanner s = new Scanner(System.in);
        String parola = "";
        char[] parolaTra;
        String lettCont = "";
        char lettera = 0;
        int errori = 0;

        try {
            //Creo il titolo del gioco 
            System.out.println("=== GIOCO DELL'IMPICCATO! ===");

            //Chiedo di inserire il la poarola da indovinare
            System.out.println("Scegli una parola da far indovinare");
            parola = s.nextLine();

            for (int i = 0; i < 15; i++) {
                System.out.println("---------------");
            }

            parolaTra = new char[parola.length()];
            parolaSegni(parola, parolaTra);

            for (int i = 0; i < parolaTra.length; i++) {
                System.out.print(parolaTra[i]);
            }
            System.out.println("");

            while (errori < 6) {

                //Chiedo di inserire una lettera
                System.out.println("Inserisci una lettera");
                lettera = s.next().charAt(0);

                boolean trovata = controllaLettera(parola, lettera, parolaTra);
                if (!trovata) {
                    errori++;

                }

                stampaImpiccato(errori);

                // Controllo
                controllaLettera(parola, lettera, parolaTra);
                for (int i = 0; i < parolaTra.length; i++) {
                    System.out.print(parolaTra[i]);
                }
                System.out.println("");
                
                // Stampo la vittoria 
                if (vittoria(parolaTra)) {
                    System.out.println("HAI VINTO!");
                    System.out.println("La parola era: " + parola);
                    break;
                }
            }
            //stampo la sconfitta
            if (errori == 6) {
                System.out.println("HAI PERSO!");
                System.out.println("La parola era: " + parola);
            }
            
        } catch (InputMismatchException ex) {
            System.out.println("Errore nella lettura dei dati " + ex.getMessage());
            ex.printStackTrace();
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("Errore nell'accesso ai dati " + ex.getMessage());
            ex.printStackTrace();
        } catch (Exception ex) {
            System.out.println("Errore generico " + ex.getMessage());
            ex.printStackTrace();
        }

    }

    /**
     *
     * @param parola Trasformo la lettera scelta in più per le vocali e meno per
     * le consonanti Character.toLowerCase tarsforma le lettere da maiuscole a
     * minuscole così non devo fare il controllo per le lettere maiuscole
     * .charAt(i) serve a restituire il carattere situato in una specifica
     * posizione (indice i) all'interno di una stringa.
     * @throws Exception
     */
    public static void parolaSegni(String parola, char[] parolaTra) throws Exception {

        for (int i = 0; i < parola.length(); i++) {
            char lettera = Character.toLowerCase(parola.charAt(i));

            if (lettera == 'a' || lettera == 'e' || lettera == 'i' || lettera == 'o' || lettera == 'u') {
                parolaTra[i] += '+';

            } else {
                parolaTra[i] += '-';
            }

        }

    }

    /**
     * @param parola è la parola scelta
     * @param lettera è la lettera che bisogna controllare se è presente nella parola
     * @param parolaTra è la parola trasformata in + e -
     * @return
     * @throws Exception
     */
    public static boolean controllaLettera(String parola, char lettera, char[] parolaTra) throws Exception {
        boolean trovata = false;
        for (int i = 0; i < parola.length(); i++) {
            if (parola.charAt(i) == lettera) {
                parolaTra[i] = lettera;
                trovata = true;
            }
        }
        return trovata;
    }
    /**
     * @param parolaTra è un'arrary dui caratteri che rappresenta una parola transformata
     * @return ritorna la vittoria 
     * @throws Exception 
     */
    public static boolean vittoria(char[] parolaTra) throws Exception {
        for (int i = 0; i < parolaTra.length; i++) {

            if (parolaTra[i] == '+' || parolaTra[i] == '-') {
                return false;
            }
        }
        return true;
    }

    /**
     * Stampo l'impiccato ogni volta che la lettere inserita non è presente
     * nella parola
     *
     * @param errori riceve il numero di errori fatti dal giocatore.
     * @throws Exception
     */
    public static void stampaImpiccato(int errori) throws Exception {
       
        switch (errori) {
            case 0:
                System.out.println(" |    |");
                System.out.println(" |");
                System.out.println(" |");
                System.out.println(" |");
                System.out.println(" |");
                break;

            case 1:
                System.out.println(" |    |");
                System.out.println(" |    O");
                System.out.println(" |");
                System.out.println(" |");
                System.out.println(" |");
                break;

            case 2:
                System.out.println(" |    |");
                System.out.println(" |    O");
                System.out.println(" |    |");
                System.out.println(" |");
                System.out.println(" |");
                break;

            case 3:
                System.out.println(" |    |");
                System.out.println(" |    O");
                System.out.println(" |   /|");
                System.out.println(" |");
                System.out.println(" |");
                break;

            case 4:
                System.out.println(" |    |");
                System.out.println(" |    O");
                System.out.println(" |   /|\\");
                System.out.println(" |");
                System.out.println(" |");
                break;

            case 5:
                System.out.println(" |    |");
                System.out.println(" |    O");
                System.out.println(" |   /|\\");
                System.out.println(" |   /");
                System.out.println(" |");
                break;

            case 6:
                System.out.println(" |    |");
                System.out.println(" |    O");
                System.out.println(" |   /|\\");
                System.out.println(" |   / \\");
                System.out.println(" |");
                break;
        }

        System.out.println("_|_");
    }
}
