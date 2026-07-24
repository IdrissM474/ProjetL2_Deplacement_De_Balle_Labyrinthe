public class Sortie extends CaseTraversable{
    private boolean win; // true si la partie est gagne sinon false

    public Sortie( int x, int y ){
        super( x, y, null );
        this.win = false;
    }

    @Override
    public void entrer( Ball b ){
        int i = this.getAbs();  // Abscisse de la Sortie
        int j = this.getOrd();  // Ordonnée de la Sortie
        double x = b.getX();    // Abscisse de la Ball b
        double y = b.getY();    // Ordonnée de la Ball b
        double r = b.getR();    // Rayon de la Ball b
        // Vérifie que la Ball est completement à l'interieur de la Sortie
        if( ( x + r < i + 1 ) && ( x - r > i ) && ( y + r < j + 1 ) && ( y - r > j ) ){
            this.setContent( b );
            this.win = true;
        }
    }

    public boolean getWin(){
        return this.win;
    }

}
