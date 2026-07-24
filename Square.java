public abstract class Square {
    private int x; // Abscisse du Square
    private int y; // Ordonnée du Square

    public Square( int abs, int ord ){
        this.x = abs;
        this.y = ord;
    }

    public int getAbs(){
        return this.x;
    }

    public int getOrd(){
        return this.y;
    }

    public abstract boolean isEmpty();
    public abstract void entrer( Ball b );
    public abstract void leave( Ball b );
    public abstract void touch( Ball b );

}