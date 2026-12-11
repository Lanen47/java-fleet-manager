public class ArchivioIniziale{
    private Veicolo[] lottoIniziale = new Veicolo[4];
    
    public ArchivioIniziale(Auto a, Furgone f, Furgone g, Auto b){
        lottoIniziale[0]=a;
        lottoIniziale[1]=f;
        lottoIniziale[2]=g;
        lottoIniziale[3]=b;
    }

    public Veicolo[] getLottoIniziale(){
        return lottoIniziale;
    }

    public void stampaLotto(){
        for (Veicolo temp : lottoIniziale){
            System.out.println(temp);
        }
    }
}