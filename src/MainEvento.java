import eventi.Evento;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;
import programmaeventi.ProgrammaEventi;

public class MainEvento {
    
    public static void main(String[] args) throws Exception {
        //creo un unico main per evento e concerto!!! 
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

        //ISTANZIO L'OGGETTO!
        Evento e1 = new Evento(titolo, data, postiTotali);

        //Chiedo all'utente se vuole fare prenotazione e implemento metodo!

        System.out.println("Vuoi effettuare una prenotazione");
        String scelta = scan.nextLine();

        
        if (scelta.equalsIgnoreCase("si")) {
            System.out.println("Quante prenotazioni vuoi effettuare?");
            int prenotazioni = scan.nextInt();
            scan.nextLine(); // consuma il newline rimasto
            
            for (int i = 0; i < prenotazioni; i++) {

                //metto eccezione 
                try {
                    e1.prenota();
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                    break; //esce dal ciclo se non si può prenotare 
                }
            }

            System.out.println("Hai completato le tue prenotazioni. Posti prenotati: " + e1.getPostiPrenotati() + "; Posti totali: " + e1.getPostiTotali());
        
        }
        
        System.out.println("Vuoi effettuare una disdetta?");
        String domanda = scan.nextLine();
        
        if (domanda.equalsIgnoreCase("si")) {
            

            System.out.println("Quante disdette vuoi effettuare?");
            int disdette = scan.nextInt();
            scan.nextLine(); // consuma il newline rimasto
            for (int i = 0; i < disdette; i++) {

                //eccezione
                try {
                    e1.disdici();
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                break; //esce dal ciclo se non si può prenotare
                }
            }
                
                System.out.println("Hai completato la tua operazione. Posti prenotati: " + e1.getPostiPrenotati() + "; Posti totali: " + e1.getPostiTotali());
           
        } else {
            System.out.println("Non ci sono ulteriori opzioni disponibili");
        }

        //test classe programmaeventi 

        /*ProgrammaEventi p1 = new ProgrammaEventi("Mostre 2025");
        Evento e2 = new Evento("Mostra Calimero", LocalDate.of(2030, 12, 18), 45);
        Evento e3 = new Evento("Mostra Geppetto", LocalDate.of(2028, 11, 18), 45);
        Evento e4 = new Evento("Mostra Capperi Fritti", LocalDate.of(2030, 12, 18), 45);

        p1.aggiungiEvento(e1);
        p1.aggiungiEvento(e2);
        p1.aggiungiEvento(e3);
        p1.aggiungiEvento(e4);

        List<Evento> eventiTrovati = p1.eventoConDate(LocalDate.of(2030,12,18));

        for (Evento e : eventiTrovati) {
            System.out.println(e.getTitolo() + " - " + e.getData());
        }

        p1.numeroEventi();
        System.out.println("Il numero totale di eventi: " + p1.numeroEventi());
        //p1.svuotaLista();
        System.out.println(p1.toString());*/
        

        


    }
        

}

