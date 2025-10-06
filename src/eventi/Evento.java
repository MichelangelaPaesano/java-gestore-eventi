package eventi;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Evento  {
    private String titolo;
    private LocalDate data;
    private int postiPrenotati;
    private int postiTotali;

    public Evento (String titolo, LocalDate data, int postiTotali) throws Exception {
        this.titolo = titolo;
        
        if (data.isBefore(LocalDate.now())) {
            throw new Exception("La data inserita non è valida");
        } else {
            this.data = data;
        }

        if (postiTotali <= 0) {
            throw new Exception("Non ci sono posti liberi");
        } else {
            this.postiTotali = postiTotali;
        }
        
        this.postiPrenotati = 0;
    
    }

    //aggiungo metodi getter e setter 

    public String getTitolo() {
        return titolo; 
    }

    public void setTitolo (String titolo) {
        if (titolo.isEmpty()) {
            throw new IllegalArgumentException("Il titolo inserito non è vadido");
        } else {
            this.titolo = titolo;
        }
    }

    public LocalDate getData() {
        return data;
    }

    public void setData (LocalDate data) {
        if (data.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("La data inserita non è valida");
        } else {
            this.data = data;
        }
    }

    public int getPostiPrenotati() {
        return postiPrenotati;
    }

    public int getPostiTotali() {
        return postiTotali;
    }

    //metodo prenota
    public void prenota() throws Exception {
        if (data.isBefore(LocalDate.now())) {
            throw new Exception("Impossibile prenotare: l'evento è già passato.");
        } else if (postiPrenotati >= postiTotali) {
            throw new Exception("Impossibile prenotare: posti esauriti.");
        } else {
            postiPrenotati++;
        }
        
    }

    //metodo disdici 
    public void disdici() throws Exception {
        if (data.isBefore(LocalDate.now())) {
            throw new Exception("Impossibile disdire: l'evento è già passato");
        } else if (postiPrenotati <=0) {
            throw new Exception("Impossibile disdire: non c'è nessuna prenotazione");
        } else {
            postiPrenotati --;
        }
    }

    //metodo per formattare data
    public String dataFormattata() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formattedDate = data.format(formatter);
        return formattedDate;
    }

    //override di To String 
    @Override
    public String toString() {
        return dataFormattata() + "-" + titolo;
    }

}
