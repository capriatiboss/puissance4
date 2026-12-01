public class Coordonnee{
    private int x;
    private int y;

    public Coordonnee(int x, int y){
        this.x =x;
        this.y =y;
    }
    public int getX(){
        return this.x;
    }
    public int getY(){
        return this.y;
    }

        @Override
    public boolean equals(Object o) {
        if (this == o) return true; 
        if (o == null || getClass() != o.getClass()) return false; 
        Coordonnee that = (Coordonnee) o;
        return x == that.x && y == that.y;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(x, y);
    }

    @Override 
    public String toString() {
        return "(" + this.x + "," + this.y + ")";
    }
}
