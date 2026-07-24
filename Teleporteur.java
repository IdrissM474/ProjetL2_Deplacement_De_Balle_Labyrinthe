public class Teleporteur extends CaseTraversable{
    private Teleporteur nextTp; // Teleporteur associé à ce dernier. ATTENTION, si un Teleporteur T1 a pour nextTp T2,
                                // alors T2 a pour nextTp T1 pour permttre la Teleportation des deux sens
    private int time;           // Représente combien de temp la Ball est rester sur la case en ms
    private double color;       // Represente l'intensité de bleu du Teleporteur

    public Teleporteur( int x, int y ){
        super( x, y, null );
        this.nextTp = null;
        this.time = 0;
        this.color = 255;
    }

    public Teleporteur( int x, int y, Teleporteur tp ){
        super( x, y, null );
        this.nextTp = tp;
        this.time = 0;
        this.color = 255;
    }

    public double getColor(){
        return this.color;
    }

    public void setNextTp( Teleporteur p ){
        this.nextTp = p;
    }

    // Fonction entrer : Verifie si la Ball est bien à l'interieur du Teleporteur. Si oui on augmente l'attribut time
    @Override
    public void entrer( Ball b ){
        int i = this.getAbs();  // Abscisse du Teleporteur
        int j = this.getOrd();  // Ordonnée du Teleporteur
        double x = b.getX();    // Abscisse de la Ball b
        double y = b.getY();    // Ordonnée de la Ball b
        double r = b.getR();    // Rayon de la Ball b

        // Vérifie qu'il y a bien un autre teleporteur associé pour envoyerla la Ball b
        // et si la Ball b est bien complétment à l'interieur du Teleporteur
        if( ( this.nextTp != null ) && ( x + r < i + 1 ) && ( x - r > i ) && ( y + r < j + 1 ) && ( y - r > j ) ){
            this.time = this.time + 15; // Ici on ajoute 15 car le Jeu.java relance l'ActionEvent toute les 15ms
            if( this.time >= 2000 ){
                b.setX( ( double ) ( this.nextTp.getAbs() + 0.5 ) ); //  Pour mettre au millieu de la case ( i, j ) la Ball
                b.setY( ( double ) ( this.nextTp.getOrd() + 0.5 ) );
                this.time = 0; // Reinitialisation de l'attribut time
                this.color = 20.0;
            }
        }

    }

    @Override
    public void leave( Ball b ){
        int i = this.getAbs();  // Abscisse du Teleporteur
        int j = this.getOrd();  // Ordonnée du Teleporteur
        double x = b.getX();    // Abscisse de la Ball b
        double y = b.getY();    // Ordonnée de la Ball b
        double r = b.getR();    // Rayon de la Ball b

        if( !( x + r < i + 1 ) || !( x - r > i ) ||!( y + r < j + 1 ) || !( y - r > j ) ){
            this.time = 0;
            if( this.color + 1.6 <= 255 ){
                this.color = this.color + 1.6; // On incremente de 1.6 l'attribut color pour qu'a l'affichage
                                               // le Teleporteur change de couleur pour se recharger
            }
        }
    }

}
