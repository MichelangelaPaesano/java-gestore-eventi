package programmaeventi;
import eventi.Evento;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProgrammaEventi {
    private String titolo;
    private List<Evento> eventi;

    public ProgrammaEventi (String titolo) {
        this.titolo = titolo;
        this.eventi = new ArrayList<>();
    }

    //metodo che aggiunge alla lista un evento
    public void aggiungiEvento (Evento e) {
        eventi.add(e);
    }

    //un metodo che restituisce una lista con eventi presenti in una certa data
    public List<Evento> eventoConDate (LocalDate data) {
        List<Evento> risultato = new ArrayList<>();
        for (Evento e : eventi) {
            if (e.getData().equals(data)) {
                risultato.add(e);
            }
        }
        return risultato;
    }

    //un metodo che restituisce quanti eventi sono presenti nel programma
    public int numeroEventi () {
        return eventi.size();
    }

    //un metodo che svuota la lista
    public void svuotaLista () {
        eventi.clear();
    }

    //metodo che restituisce stringa con titolo e data di tutti gli eventi
    @Override
    public String toString() {
    
        String risultato = "Programma: " + titolo + "\n";
    
        List<Evento> listaOrdinata = new ArrayList<>(eventi);
        listaOrdinata.sort((e1, e2) -> e1.getData().compareTo(e2.getData()));
    
        for (Evento e : listaOrdinata) {
            risultato += e.dataFormattata() + " - " + e.getTitolo() + "\n";
        }
    
        return risultato;
    }

    
}
