public class Essaies {
    public static void afficherPlateau(char[][] plateau) {
    int lignes = plateau.length;
    int colonnes = plateau[0].length;

    // 1. Afficher les numéros de colonnes en haut (pour aider le joueur)
    System.out.print("  ");
    for (int j = 1; j <= colonnes; j++) {
        System.out.print(j + " ");
    }
    System.out.println();

    // 2. Afficher le plateau ligne par ligne
    for (int i = 0; i < lignes; i++) {
        System.out.print("| "); // Bord gauche
        
        for (int j = 0; j < colonnes; j++) {
            System.out.print(plateau[i][j] + " "); // La case
        }
        
        System.out.println("|"); // Bord droit
    }

    // 3. Afficher la ligne du bas (le sol)
    System.out.print(" ");
    for (int j = 0; j < colonnes; j++) {
        System.out.print("--");
    }
    System.out.println("-");
    }
    public static void main(String[] args){
        
    //     for(int i=1;i<=5;i++){
    //         System.out.print("____");
    //     }
    //     System.out.print("\n");

    //     for(int i=1; i<=5;i++){
    //         for(int j=1;j<=5;j++){
    //             System.out.print("|_O_");
    //         }
    //         System.out.print("|\n");
    //     }

    char[][] plateau = {{'a','b','c'},{'d','e','f'},{'g','h','i'}};

    afficherPlateau(plateau);
    }
    

}
