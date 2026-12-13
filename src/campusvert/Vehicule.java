package campusvert;
public class Vehicule {
    private String identifiant;
    private String modele;
    private double niveauBatterie;
    private static final double MAX_BATTERIE =100;
    private static final double MIN_BATTERIE =0;
    private static final double CONSOMMATION =2;
    private static final double MIN_BATTERIE_LOCATION =15;
    private boolean verrouille=true;
    private boolean enPanne=false;
    private static final int TARIF=100;
    private static final double BREAKDOWN=5;
    private static final int NUIT_REDUCTION  =20;

    Vehicule(String identifiant,String modele,double niveauBatterie){
        this.identifiant=identifiant;
        this.modele=modele;
        if ((niveauBatterie>= MIN_BATTERIE) && (niveauBatterie<= MAX_BATTERIE)){
            this.niveauBatterie =niveauBatterie;
        }else{
            this.niveauBatterie= MIN_BATTERIE;
            System.out.println("Niveau de batterie invalide ("+niveauBatterie+" %) : batterie initialisée à 0 %.");
        }
    }

    Vehicule(String identifiant,String modele){

        this(identifiant,modele, MAX_BATTERIE);
    }

    public void recharger(double pourcentage){
        if(pourcentage<0){
            System.out.println("Recharge invalide : le pourcentage doit être positif.");
            return;
        }
        this.niveauBatterie=Math.min(MAX_BATTERIE,niveauBatterie+pourcentage);
    }

    public void consommer(double  km){
        if(km<0){
            System.out.println("Trajet invalide : le km doit etre positive");
            return;
        }
        this.niveauBatterie=Math.max(niveauBatterie-km*getConsommation(),MIN_BATTERIE);
    }
    public boolean disponible(){
        if((verrouille ==true)&&(enPanne==false)&&(niveauBatterie>=MIN_BATTERIE_LOCATION)){
            return(true);
        }else{
            return(false);
        }
    }

    @Override
    public String toString(){
        String texte=(identifiant+" · "+modele+" · batterie "+ niveauBatterie+" %");
        if(enPanne==true){
            texte += " · EN PANNE";
        }
        return(texte);
    }

    public double getNiveauBatterie(){

        return(niveauBatterie);
    }

    public double getConsommation(){
        return(CONSOMMATION);
    }

    public int getTarif(){

        return(TARIF);
    }
    public String getIdentifiant(){

        return(identifiant);
    }
    public void declarerPanne(){
        this.enPanne=true;
    }
    public void maintenance(){
        this.enPanne=false;
        this.niveauBatterie=MAX_BATTERIE;
        System.out.println("Maintenance effectuée sur "+identifiant+" : batterie à 100 %.");
    }
    public boolean isEnPanne(){
        return(enPanne);
    }
    public void alerterPanne(){
        System.out.println("ALERTE MAINTENANCE : intervention requise sur "+identifiant);
        System.out.println(getMessageAlerte());
    }
    public String getMessageAlerte(){
        return("→ Alerte simple : intervention requise sur " + identifiant);
    }
    public int simulerTrajet(int minutes, int km){
        if(disponible()==false){
            System.out.println("Véhicule "+identifiant+" indisponible.");
            return(0);
        }
        System.out.println("Départ de "+identifiant+" (batterie "+niveauBatterie+" %), "+km+" km prévus.");
        for(int i=1;i<=km;i++){
            consommer(1);
            if(niveauBatterie<BREAKDOWN){
                System.out.println("Panne à "+i+" km sur "+km+" km prévus.");
                declarerPanne();
                alerterPanne();
                System.out.println("Trajet interrompu : rien n'est facturé.");
                return(0);
            }
        }
        int montant = getTarif()*minutes;
        System.out.println("Arrivée : "+km+" km, "+minutes+" min, "+montant+" millimes. Batterie restante : "+niveauBatterie+" %.");
        return(montant);
    }
    public int getTarifNuit(){
        return(getTarif()-(getTarif()* NUIT_REDUCTION)/100);
    }
}