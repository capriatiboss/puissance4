
public class Joueur{
    private String nom;
    private String prenom;
    private String couleur="\u001B[0m";

    public Joueur(String nom, String prenom){
        this.nom= nom;
        this.prenom=prenom;     
    }


    public String getNom(){
        return nom;
    }
    public void setNom(String nom){
        this.nom=nom;
    }
    public  String getPrenom(){
        return this.prenom;
    }
    public void setPrenom(String prenom){
        this.prenom=prenom;
    }

    public String getCouleur(){
        return this.couleur;
    }

    public void setCouleur(String couleur){
        this.couleur = couleur;
    }
    
}