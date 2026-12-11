// Attributo aggiuntivo: numeroPosti (int).
//Costruttore con chiamata a super(...).
//@Override di calcolaCostoNoleggio(int giorni): aggiunge una tariffa fissa di 10,00 € al totale se numeroPosti > 5.
public class Auto extends Veicolo{
    private int numeroPosti;

    public Auto(String nome, String marca, int annoImmatricolazione, double costoGiornaliero){
        super(nome, marca, annoImmatricolazione, costoGiornaliero);
    }

    @Override
    public double calcolaCostoNoleggio(int giorni){
        if (numeroPosti>5)
            return getCostoGiornaliero()*giorni+10;
        else
            return getCostoGiornaliero()*giorni;
    }
}