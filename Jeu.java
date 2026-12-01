import java.security.KeyStore.Entry;
import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Scanner;

public class Jeu {
    Scanner scanner =new Scanner(System.in);
   private Joueur joueur1;
   private Joueur joueur2;
   private Terrain terrain= new Terrain();
   private Map<Integer,String> couleurs = new LinkedHashMap<>();


    public Joueur getJoueur1(){
        return joueur1;
    }
    public void setJoueur1(Joueur joueur1){
        this.joueur1=joueur1;
    }
    public Joueur getJoueur2(){
        return joueur2;
    }
    public void setJoueur2(Joueur joueur2){
        this.joueur2=joueur2;
    }
    public Terrain getTerrain(){
        return terrain;
    }
    public void setTerrain(Terrain terrain){
    this.terrain=terrain;
    }

   public Jeu(Joueur joueur1,Joueur joueur2,Terrain terrain){
        this.joueur1=joueur1;
        this.joueur2=joueur2;
        this.terrain=terrain;
        for(int comp_color=0;comp_color<=7;comp_color++){
        couleurs.put(30+comp_color,("\u001B["+(30+comp_color)+"m"));
        }
        int id_couleur_j1 = 31+(int)(Math.random()*6);
        int id_couleur_j2 =31+(int)(Math.random()*6) ;
        while(id_couleur_j1 == id_couleur_j2){
            id_couleur_j2=(int)(Math.random()*7); 
        }
        this.joueur1.setCouleur(couleurs.get(id_couleur_j1));
        this.joueur2.setCouleur(couleurs.get(id_couleur_j2));

        System.out.println("Info sur la couleur des joueurs :\n Joueur 1 : \n Nom = "+joueur1.getNom()+" "+ joueur1.getPrenom()+ "\nCouleur : "+ this.joueur1.getCouleur()+"Couleur \u001B[0m " );
        System.out.println("Joueur 2 : \n Nom = "+joueur2.getNom()+" "+ joueur2.getPrenom()+ "\nCouleur : "+ this.joueur2.getCouleur()+" Couleur \u001B[0m" );
   }

    public int ajouterPionEtRetournerLigne(int choix_colonne, Joueur joueur){
        for(int i = terrain.getLignes() - 1; i >= 0; i--) {
            if(terrain.getPositions()[i][choix_colonne - 1].getJoueur() == null) {
                terrain.getPositions()[i][choix_colonne - 1].setJoueur(joueur);
                return i; 
            }
        }
        return -1;
    }

   public Boolean verifGagne(Position position, Joueur joueur){
    Coordonnee caseJouee = new Coordonnee(position.getX(), position.getY());
    List<Set<Coordonnee>>liste_des_alignements_a_verifier = terrain.getAlignementsCase().get(caseJouee);
    for(Set<Coordonnee> alignement : liste_des_alignements_a_verifier){
        Boolean estGagnant = true;
        for(Coordonnee coordonnee: alignement){
            if(terrain.getPositions()[coordonnee.getX()][coordonnee.getY()].getJoueur()!=joueur){
                 estGagnant = false;
                 break;
            }
        }
        if(estGagnant ==true){
            return true;
        }
    }
    return false;

}
   public void demarrer(){
    int nombre_de_coup = 0;
    Joueur joueur_ayant_tour;
    int R = terrain.getLignes();
    int C = terrain.getColonnes();
    int nbr_de_coup_max = R*C;

    while(nombre_de_coup<=nbr_de_coup_max){
        joueur_ayant_tour = (nombre_de_coup%2==0)? this.joueur1 :this.joueur2;   
        System.out.println("\u001B[32mLe jeu peut commencer \u001B[0m");
        terrain.afficherTerrain();
        System.out.print(joueur_ayant_tour.getPrenom()+" Choisissez votre colonne : ");
        int choix_colonne = scanner.nextInt();
        scanner.nextLine();
        while (choix_colonne<1 || choix_colonne>terrain.getColonnes()){
            System.out.println("");
            System.out.print("\u001B[32m "+ joueur_ayant_tour.getPrenom()+"!!!\nTu dois entrer un nombre compris entre  1 et  " + terrain.getColonnes()+" \u001B[0m");
            choix_colonne = scanner.nextInt();
            scanner.nextLine();
        }
        int ligneJouee =-1;
        while(true){
            ligneJouee = ajouterPionEtRetournerLigne(choix_colonne, joueur_ayant_tour);
            terrain.afficherTerrain();
            if(ligneJouee == -1){
                System.out.print("Cette colonne est deja pleine Veillez choisir une autre colonne !!! \nVeillez choisir une nouvelle colone : ");
                choix_colonne=scanner.nextInt();
                scanner.nextLine();
            }else{
                break;
            }
        }
        if(verifGagne(new Position( ligneJouee,choix_colonne-1), joueur_ayant_tour)){
            terrain.afficherTerrain();
            System.out.println(joueur_ayant_tour.getPrenom()+" a gagné");
            return ;
        }
        nombre_de_coup++;
    }
    terrain.afficherTerrain();
    System.out.println("Match nul! Le plateau est plein");
   }

}
