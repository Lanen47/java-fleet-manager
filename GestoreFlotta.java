import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;

public class GestoreFlotta {
    private ArrayList<Veicolo> flottaDinamica;
    private HashMap<String, Veicolo> registroTarghe;

    public void importaDaArray(Veicolo[] lotto){
        for (Veicolo temp : lotto){
            flottaDinamica.add(temp);
            registroTarghe.put(temp.getTarga(), temp);
        }
    }

    public boolean aggiungiVeicolo(Veicolo v){
        if (registroTarghe.containsKey(v.getTarga())){
            return false;
        }
        else{
            flottaDinamica.add(v);
            registroTarghe.put(v.getTarga(), v);
            return true;
        }
    }

    public Veicolo cercaPerTarga(String targa){
        return registroTarghe.get(targa);
    }

    public ArrayList<Furgone> filtraFurgoniCapienti(double pesoMinimo){
        ArrayList<Furgone> pesoMinino = new ArrayList<>();
        for (Veicolo temp : flottaDinamica){
            
        }
    }
}