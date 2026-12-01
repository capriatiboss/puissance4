import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Terrain{
    public int lignes = 6;
    public int colonnes = 7;
    int nbre_Alignements_voulu = 4;

    private Position[][] positions;
    private Set<Set<Coordonnee>>alignements = new LinkedHashSet<>();
    Map<Coordonnee, List<Set<Coordonnee>>>alignementsCase = new HashMap<>();

    //Constructeur pararametre avec comme parametre le nbr de lignes et le nbr de colonne
    public Terrain(int lignes,int colonnes,int k){
        this.colonnes=colonnes;
        this.lignes=lignes;
        this.nbre_Alignements_voulu=k;
        this.positions = new Position[lignes][colonnes];
        for(int ligne=0;ligne<lignes;ligne++){
            for( int colonne=0; colonne<colonnes;colonne++){
                positions[ligne][colonne]=new Position(ligne,colonne);
            }
        }
        genererAlignements(alignements, alignementsCase, lignes, colonnes, nbre_Alignements_voulu);
        // System.out.println(alignementsCase);

        // for(Map.Entry<Coordonnee,List<Set<Coordonnee>>> alignementCase : alignementsCase.entrySet()){
        //     System.out.print("("+alignementCase.getKey().getX()+";"+ alignementCase.getKey().getY()+") => ");
        //     System.out.println(alignementCase.getValue());
        // }
    }
    //Constructeur par defaut
    public Terrain(){
         this.positions = new Position[lignes][colonnes];
        for(int ligne=0;ligne<lignes;ligne++){
            for( int colonne=0; colonne<colonnes;colonne++){
                positions[ligne][colonne]=new Position(ligne,colonne);
            }
        }
        genererAlignements(alignements, alignementsCase, lignes, colonnes, nbre_Alignements_voulu);
        
        // for(Map.Entry<Coordonnee,List<Set<Coordonnee>>> alignementCase : alignementsCase.entrySet()){
        //     System.out.print("("+alignementCase.getKey().getX()+";"+ alignementCase.getKey().getY()+") => ");
        //     System.out.println(alignementCase.getValue());
        // }
    }

    public Set<Set<Coordonnee>> getAlignements(){
        return alignements;
    }
    public Map<Coordonnee, List<Set<Coordonnee>>> getAlignementsCase(){
        return alignementsCase;
    }
    public int getLignes(){
        return lignes;
    }
    public void setLignes(int lignes){
        this.lignes=lignes;
    }
    public int getColonnes(){
        return colonnes;
    }
    public void setColonnes(int colonnes){
        this.colonnes=colonnes;
    }
    public Position[][] getPositions(){
        return(this.positions);
    }

    public int getNombreAlignementsVoulu(){
        return nbre_Alignements_voulu;
    }

    public  void genererAlignements(Set<Set<Coordonnee>>alignements, Map<Coordonnee, List<Set<Coordonnee>>>alignementsCase, int R, int C, int K){
        int i;
        int j;
        //Ligne (j<=C-k+1)
        for(i=0;i<=R-1;i++){
            for(j=0; j<=C-K;j++){
                Set<Coordonnee>A = new HashSet<>();
                //Creer un alignement;
                for(int x = j; x< j+K; x++){
                    A.add(new Coordonnee(i,x));
                }
                alignements.add(A);
                for(Coordonnee coordonnee : A){
                    alignementsCase
                    .computeIfAbsent(coordonnee, k-> new ArrayList<>())
                    .add(A);
                }
            }
        }
        //Colonne(i<=R-k+1)
        for(j=0;j<C;j++){
            for(i=0; i<=R-K;i++){
                Set<Coordonnee>A = new HashSet<>();
                for(int x=i; x< i+K;x++){
                    A.add(new Coordonnee(x,j));
                }
                alignements.add(A);
                for(Coordonnee coordonnee : A){
                    alignementsCase
                    .computeIfAbsent(coordonnee, k-> new ArrayList<>())
                    .add(A);
                }
            }
        }
        // \Diagonale 1
        for(i= 0;i<=R-K; i++) {
            for(j=0; j <= C - K ; j++) {        
                Set<Coordonnee> A = new HashSet<>();        
                for(int x = 0; x < K; x++) {
                    A.add(new Coordonnee(i+x, j+x));
                }
                alignements.add(A);
                for(Coordonnee coordonnee : A) {
                    alignementsCase.computeIfAbsent(coordonnee, k -> new ArrayList<>()).add(A);
                }
            }
        }
       // /Diagonale 2
        for(i = 0; i <= R - K ; i++) {       
            for(j = K-1; j < C; j++) {           
                Set<Coordonnee> A = new HashSet<>();        
                for(int x = 0; x < K; x++) {
                    A.add(new Coordonnee(i + x, j - x)); 
                }
                alignements.add(A);
                for(Coordonnee coordonnee : A) {
                    alignementsCase.computeIfAbsent(coordonnee, k -> new ArrayList<>()).add(A);
                }
            }
        }

    }


    public void afficherTerrain(){
        int lignes = this.positions.length;
        int colonnes =  this.positions[0].length;
        System.out.print(" ");

        for(int j=1;j<=colonnes;j++){
            System.out.print(" "+j);
           }
        System.out.println();        
        for(int i=0;i<=lignes-1;i++){
            System.out.print("| ");
           for(int j=0;j<=colonnes-1;j++){
                // System.out.print(terrain[i-1][j-1]+" ");
                // System.out.print("("+this.positions[i][j].getX()+";"+this.positions[i][j].getY()+")"); 
                if(positions[i][j].getJoueur()==null){
                    System.out.print(". ");
                }else{
                    System.out.print(positions[i][j].getJoueur().getCouleur()+"O\u001B[0m ");
                }
           }
            System.out.println("|");
        }
        for(int j=1; j<=colonnes;j++){
            System.out.print("--");
        }
        System.out.println("---");
    }
    // public static void main(String[] args){
    //     Integer[][] Tableau = new Integer[4][4];
    //     for(int i=0; i<=Tableau.length-1; i++){
    //         for(int j=0; j<= Tableau[0].length-1; j++){
    //             Tableau[i][j]=0;
    //         }
    //     }
    //     char TableauA[][] = {{'A','B','C','D','E'},{'F','G','H','I','J'},{'K','L','M','N','O'}};
    //     // afficherTerrain(TableauA);
    //     Position position = new Position(1,1);
    //     Tableau[position.getX()][position.getY()]= 9; 
    //     Position position2 = new Position(1,3);
    //     Tableau[position2.getX()][position2.getY()]=3;   
    //    // afficherTerrain(TableauA);
    //     afficherTerrain();
    // }

}
