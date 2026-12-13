package campusvert;

public class Trottinette extends Vehicule{
    private static final double CONSOMMATION_T=4;
    private static final int TARIF_T=150;

    Trottinette(String identifiant,String modele,double niveauBatterie){
        super(identifiant,modele,niveauBatterie);
    }

    @Override
    public double getConsommation(){
        return(CONSOMMATION_T);
    }

    @Override
    public int getTarif(){

        return(TARIF_T);
    }
    @Override
    public String getMessageAlerte(){
        return("→ Une équipe ramasse la trottinette "+getIdentifiant());
    }
}
