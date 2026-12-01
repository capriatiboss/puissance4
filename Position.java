public class Position{
    private int x;
    private int y;
    private Joueur joueur; 
    

   public int getX(){
    return this.x;
   }
   
   public int getY(){
    return this.y;
   }

   public Joueur getJoueur(){
    return this.joueur;
   }

   public void setJoueur(Joueur joueur){
    this.joueur = joueur;
   }

   public void setX(int x){
    this.x =x;
   }

   public void setY(int y){
    this.y =y;
   }

   public Position(int x,int y,Joueur joueur){
    this.x = x;
    this.y = y;
    this.joueur = joueur;
   }

   public Position(int x , int y){
    this.x = x;
    this.y = y;
   }
}