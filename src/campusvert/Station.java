package campusvert;

import java.util.ArrayList;

public class Station {
    private String nom;
    private int capaciteMax;
    private static final int MIN_CAPACITE=1;
    private  ArrayList<Vehicule> vehicules;

    Station(String nom, int capaciteMax){
        this.nom = nom;
        if(capaciteMax>0){
            this.capaciteMax = capaciteMax;
        }else{
            System.out.println("Capacité invalide ("+capaciteMax+") : capacité initialisée à 1");
            this.capaciteMax = MIN_CAPACITE;
        }
        vehicules = new ArrayList<>();
    }

    public int getCapacite(){
        return(capaciteMax);
    }

    public boolean ajouter(Vehicule vehicule){
        for(int i=0;i<vehicules.size();i++){
            if(vehicule.getIdentifiant().equals(vehicules.get(i).getIdentifiant())){
                System.out.println("Identifiant "+vehicule.getIdentifiant()+" déjà présent : ajout refusé.");
                return(false);
            }
        }
        if(vehicules.size()>=capaciteMax){
            System.out.println("Station "+nom+" pleine : ajout de "+vehicule.getIdentifiant()+" refusé.");
            return(false);
        }
        vehicules.add(vehicule);
        return(true);
    }

    public void afficher(){
        System.out.println("Station " + nom + " " + "("+vehicules.size() + "/" + capaciteMax+")");
        for(int i=0;i<vehicules.size();i++){
            System.out.println(vehicules.get(i));
        }
    }

    public int recetteTheorique(int minutes, boolean nuit){
        int i=0;
        for(int j=0;j<vehicules.size();j++){
            if(vehicules.get(j).disponible()){
                if(nuit){
                    i+=vehicules.get(j).getTarifNuit() * minutes;
                }else{
                    i+=vehicules.get(j).getTarif() * minutes;
                }
            }
        }
        return(i);
    }
    public Vehicule trouver(String identifiant){
        for(int i = 0; i < vehicules.size(); i++){
            if(vehicules.get(i).getIdentifiant().equals(identifiant)){
                return vehicules.get(i);
            }
        }
        return null;
    }
}