public class Furgone extends Veicolo{
    private double capacitaCarico;

    public Furgone(String marca, String modello, int anno, double costo) {
        super(marca, modello, anno, costo);
    }

    @Override
    public double calcolaCostoNoleggio(int giorni){
        return getCostoGiornaliero()*giorni+0.05*capacitaCarico;
    }
}