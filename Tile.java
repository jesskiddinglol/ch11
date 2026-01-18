

public class Tile
{
    
    private char letter;
    private int value;
    
    public Tile (char a, int b) {
        letter = a;
        value = b;
    }
    
    public static void printTile( Tile t ) {
       System.out.println(t);
    }
    
    public String toString() {
        return ("Tile " + letter + " worth " + value + " points");
    }
  
}