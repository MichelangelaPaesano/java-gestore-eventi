import concerti.Concerto;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class MainConcerto {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);
        System.out.println("Inserisci il titolo dell'evento");
        String titolo = scan.nextLine();

        System.out.println("Inserisci la data dell'evento");
        String input = scan.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate data = LocalDate.parse(input, formatter);

        System.out.println("Inserisci i posti totali dell'evento");
        int postiTotali = scan.nextInt();
        scan.nextLine();

        System.out.println("Inserisci l'orario");
        String formatOra = scan.nextLine();
        DateTimeFormatter oraFormatter = DateTimeFormatter.ofPattern("HH:mm");
        LocalTime ora = LocalTime.parse(formatOra, oraFormatter);

        System.out.println("Inserisci il prezzo");
        Double prezzo = scan.nextDouble();
        scan.nextLine();

        Concerto c1 = new Concerto(titolo, data, postiTotali, ora, prezzo);

        //test dei metodi in associazione a Evento

        c1.prenota();
        System.out.println("Posti prenotati dopo una prenotazione: " + c1.getPostiPrenotati());

        
        System.out.println("Vuoi effettuare anche una disdetta?");
        String disdettaConcerto = scan.nextLine();
       

        if (disdettaConcerto.equalsIgnoreCase("si")) {
            try {
            c1.disdici();
            System.out.println("Posti prenotati dopo una disdetta: " + c1.getPostiPrenotati());
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }
            
        }
        //ToString con data formattata e ora e prezzo formattati
        System.out.println(c1.toString());
        

    }

}
