package concerti;
import eventi.Evento;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Concerto extends Evento{
    private LocalTime ora;
    private double prezzo;

    public Concerto (String titolo, LocalDate data, int postiTotali, LocalTime ora, double prezzo) throws Exception {
        super(titolo, data, postiTotali);
        
        LocalDateTime dataEOraConcerto = LocalDateTime.of(getData(), ora);
        if (dataEOraConcerto.isBefore(LocalDateTime.now())) {
            throw new Exception("La data e l'ora inserite non sono valide");
        } this.ora = ora;

        this.prezzo = prezzo;
    }

    //getter e setter 

    public LocalTime getOra() {
        return ora;
    }

    public void setOra(LocalTime ora) {
        if (ora.isBefore(LocalTime.now())) {
            throw new IllegalArgumentException("L'ora inserita è invalida");
        }
        this.ora = ora;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(double prezzo) {
        if (prezzo <=0) {
            throw new IllegalArgumentException ("Il prezzo inserito non è valido");
        } else {
            this.prezzo = prezzo;
        }
    } 

    //metodo per formattare sia ora che data
    public String getOraDataFormattata() {
        return getData().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) + 
           " " + ora.format(DateTimeFormatter.ofPattern("HH:mm"));
    }

    //metodo per formattare il prezzo 
    public String prezzoFormattato() {
        String prezzoFinale = String.format("%.2f EUR", prezzo);
        return prezzoFinale;
    }

    //Override metodo toString 
    @Override
    public String toString() {
        return getOraDataFormattata() + " - " + getTitolo() + " - " + prezzoFormattato();
    }
}

