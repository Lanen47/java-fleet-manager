class Veicolo{
    private String targa;
    private String marca;
    private int annoImmatricolazione;
    private double costoGiornaliero;

    public Veicolo(String _targa, String _marca, int _annoImmatricolazione, double _costoGiornaliero){
        targa=_targa;
        marca=_marca;
        annoImmatricolazione=_annoImmatricolazione;
        costoGiornaliero=_costoGiornaliero;
    }

    public String getTarga(){
        return targa;
    }
    public String getMarca(){
        return marca;
    }
    public int getAnnoImmatricolazione(){
        return annoImmatricolazione;
    }
    public double getCostoGiornaliero(){
        return costoGiornaliero;
    }

    @Override
    public String toString(){
        return "Targa: "+targa+"; Marca: "+marca+"; Anno immatricolazione: "+annoImmatricolazione+"; Costo giornaliero: "+costoGiornaliero;
    }

    public double calcolaCostoNoleggio(int giorni){
        return costoGiornaliero*giorni;
    }
}