package campusvert;

import java.util.Scanner;

public class Menu {
    public static void main(String[] args){
        Scanner clavier = new Scanner(System.in);
        int choix = -1;

        Trottinette T1 = new Trottinette("V001","Trottinette alpha",60);
        VeloElectrique VE1 = new VeloElectrique("VE001","VELOELECTRIQUE ALPHA",100,true);
        VoiturePartagee VP1 = new VoiturePartagee("C301","Citadine",80,4,true);
        MotoElectrique M1 = new MotoElectrique("M001","Moto alpha",60);
        Station S1 = new Station("STATION 1",5);
        S1.ajouter(T1);
        S1.ajouter(VE1);
        S1.ajouter(VP1);
        S1.ajouter(M1);

        while (choix != 0) {
            System.out.println("=== CAMPUS VERT ===");
            System.out.println("1. Afficher la flotte");
            System.out.println("2. Louer et simuler un trajet");
            System.out.println("3. Recharger un véhicule");
            System.out.println("4. Recette théorique (jour ou nuit)");
            System.out.println("5. Maintenance d'un véhicule en panne");
            System.out.println("0. Quitter");
            System.out.print("Votre choix (0 à 5) : ");

            if (!clavier.hasNextInt()) {
                clavier.next();
                choix = -1;
                System.out.println("Choix invalide.");
                continue;
            }
            choix = clavier.nextInt();

            switch (choix) {
                case 1:
                    S1.afficher();
                    break;
                case 2: {
                    System.out.print("Identifiant : ");
                    Vehicule v = S1.trouver(clavier.next());
                    if (v == null) { System.out.println("Véhicule introuvable."); break; }
                    System.out.print("Minutes : ");
                    int minutes = clavier.nextInt();
                    System.out.print("Kilomètres : ");
                    int km = clavier.nextInt();
                    v.simulerTrajet(minutes, km);
                    break;
                }
                case 3: {
                    System.out.print("Identifiant : ");
                    Vehicule v = S1.trouver(clavier.next());
                    if (v == null) { System.out.println("Véhicule introuvable."); break; }
                    System.out.print("Pourcentage : ");
                    v.recharger(clavier.nextDouble());
                    System.out.println(v);
                    break;
                }
                case 4: {
                    System.out.print("Minutes : ");
                    int minutes = clavier.nextInt();
                    System.out.print("De nuit ? (o/n) : ");
                    boolean nuit = clavier.next().equals("o");
                    System.out.println("Recette théorique : " + S1.recetteTheorique(minutes, nuit) + " millimes");
                    break;
                }
                case 5: {
                    System.out.print("Identifiant : ");
                    Vehicule v = S1.trouver(clavier.next());
                    if (v == null) { System.out.println("Véhicule introuvable."); break; }
                    if (v.isEnPanne()) { v.maintenance(); }
                    else { System.out.println(v.getIdentifiant() + " n'est pas en panne."); }
                    break;
                }
                case 0:
                    System.out.println("Au revoir.");
                    break;
                default:
                    System.out.println("Choix invalide.");
                    break;
            }
        }
    }
}
