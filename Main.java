import java.util.Scanner;
public class Main{
    public  static  void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Puissance 4");
        while(true){
            System.out.println("Commencer par jouer ");
            String choix1 = scanner.nextLine();
            if(choix1.isEmpty() || choix1.equals("") ){
                System.out.println("Cool la partie peut commencer !!!");
                
                System.out.print("Joueur 1 \nEntrez votre nom : ");
                String nom_joueur1 = scanner.nextLine();
                System.out.print("Joueur 1 \nEntrez votre prenom : ");
                String prenom_joueur1 = scanner.nextLine();
                
                System.out.print("Joueur 2 \nEntrez votre nom : ");
                String nom_joueur2 = scanner.nextLine();
                System.out.print("Joueur 2 \nEntrez votre prenom : ");
                String prenom_joueur2 = scanner.nextLine();

                Joueur joueur1 = new Joueur(nom_joueur1, prenom_joueur1);
                Joueur joueur2 = new Joueur(nom_joueur2, prenom_joueur2);

                System.out.print("Veillez definir le nombre de lignes : ");
                int lignes =scanner.nextInt();
                scanner.nextLine();
                System.out.print("Veillez definir le nombre de colonnes : ");
                int colonnes = scanner.nextInt();
                scanner.nextLine();

                System.out.println("Veiller definir le nombre d'alignements : ");
                int nbrAlignements = scanner.nextInt();
                scanner.nextLine();

                
                Jeu jeu1 = new Jeu(joueur1, joueur2, new Terrain(lignes,colonnes,nbrAlignements));
                jeu1.demarrer();
            }else{
                System.out.println("OK Compris !!!");
            }

        }
    }
}