package campusvert;

public class MotoElectrique extends Vehicule{

    private static final int TARIF_MOTO=300;
    private static final double CONSOMMATION_MOTO=1.5;

    MotoElectrique(String identifiant,String modele,double niveauBatterie){
        super(identifiant,modele,niveauBatterie);
    }

    @Override
    public int getTarif(){
        return(TARIF_MOTO);
    }

    @Override
    public double getConsommation(){
        return(CONSOMMATION_MOTO);
    }
    @Override
    public String getMessageAlerte(){
        return("→ Une équipe ramasse la Moto "+getIdentifiant());
    }

}