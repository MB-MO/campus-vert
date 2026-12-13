package campusvert;

public class VeloElectrique extends Vehicule {
    private boolean BABYSEAT;
    private static final int BABY = 20;
    private static final int TARIF_V_NOBABY = 100;
    private static final int TARIF_V_YESBABY = TARIF_V_NOBABY + BABY;

    VeloElectrique(String identifiant, String modele, double niveauBatterie, boolean BABYSEAT) {
        super(identifiant, modele, niveauBatterie);
        this.BABYSEAT = BABYSEAT;
    }

    public boolean isBABYSEAT() {
        return (BABYSEAT);
    }

    @Override
    public int getTarif() {
        if (isBABYSEAT() == true) {
            return (TARIF_V_YESBABY);
        } else {
            return (TARIF_V_NOBABY);
        }
    }

    @Override
    public String toString() {
        String ve = super.toString();
        if (BABYSEAT) {
            ve+= " · siège bébé";
        }
        return (ve);
    }
    @Override
    public String getMessageAlerte(){
        return("→ Le vélo "+getIdentifiant()+" part à l'atelier.");
    }
}
