package campusvert;

public class VoiturePartagee extends Vehicule{
    private int nbPlaces;
    private boolean permis;
    private static final int TARIF_VP=400;
    private static final double CONSOMMATION_VP =1;

    VoiturePartagee(String identifiant,String modele,double niveauBatterie,int nbPlaces,boolean permis){
        super(identifiant,modele,niveauBatterie);
        this.nbPlaces=nbPlaces;
        this.permis=permis;
    }

    public int getnbPlaces(){
        return(nbPlaces);
    }

    public boolean getpermis(){
        return(permis);
    }

    @Override
    public double getConsommation(){
        return(CONSOMMATION_VP);
    }

    @Override
    public int getTarif(){
        return(TARIF_VP);
    }

    @Override
    public String toString() {
        String VP = super.toString();
        VP += " · " + nbPlaces + " places ";
        if(permis == true){
            VP+="· permis requis.";
        }
        return (VP);
    }
    @Override
    public String getMessageAlerte(){
        return("→ Remorquage de la voiture "+getIdentifiant());
    }
}
