public class CaseIntraversable extends Square{

    public CaseIntraversable( int x, int y ){
        super( x, y );
    }

    @Override
    public boolean isEmpty(){
        return false;
    }

    // Fonction contactBord : mise à jour de vx et vy de la Ball b après contact avec un Bord ( la vérification d'un contact avec un bord se fait dans la méthode touch )
    public void contactBord( Ball b, int u, int v ){
        double x = b.getX();
        double y = b.getY();
        double r = b.getR();
        double rc = b.distance( u, v );
        double dcx = ( x - u ) / rc;
        double dcy = ( y - u ) / rc;
        double vcoin = b.getVx() * dcx + b.getY() * dcy;
        if( vcoin != 0 ){
            b.setVx( b.getVx() - 2 * vcoin * dcx );
            b.setVy( b.getVy() - 2 * vcoin * dcy );
        }
    }

    @Override
    public void entrer( Ball b ){} // Il est impossible pour un Ball d'entrer dans une CaseIntraversable

    @Override
    public void leave( Ball b ){} // Il est impossible pour une Ball de sortir d'une caseIntraversabla

    // Fonction touch : gère le contacts avec la Ball b
    @Override
    public void touch( Ball b ){

        int i = this.getAbs();  // Abscisse de la case
        int j = this.getOrd();  // Ordonnée de la case
        double x = b.getX();    // Abscisse de la Ball b
        double y = b.getY();    // Ordonnée de la Ball b
        double r = b.getR();    // Rayon de la Ball b

        // Collision sur l'axe horizontal
            // Pour verifier une collision, il y a tjs 3 condition : - verifier que la ball arrive du bon sens
            //                                                       - la ball touche la case
            //                                                       - le sens de la vitesse

            // Cas si la Ball arrive de la gauche
        if( x < i && x + r > i && b.getVx() >= 0 ){
            b.setInvX(); // Inverse la vitesse vx de la Ball b
            b.setX( i - r ); // Mise à jour de la coordonnées x de la Ball pour l'éloigner de la case
            return;
        }
            // Cas si La Ball b arrive de la droite
        if( x > i + 1 && x - r < i + 1 && b.getVx() <= 0 ){
            b.setInvX();
            b.setX( i + 1 + r ); // Mise à jour de la coordonnée x de la Ball pour l'éloigner de la case
            return;
        }

        // Collision sur axe verticale. ATTENTION, dans la grille la case en dessous de la case (i, j) a pour coordonnée (i, j + 1)
            // Cassi la Ball b arrive d'au dessus
        if( y < j && y + r > j && b.getVy() >= 0 ){
            b.setInvY();
            b.setY( j - r );
            return;
        }
            // Cas si la Ball b arrive d'en dessous
        if( y > j + 1 && y - r < j + 1 && b.getVy() <= 0 ){
            b.setInvY();
            b.setY( j + 1 + r );
            return;
        }


        // Collision sur le bord de la case -> 4 cas possible
            // Cas contac avec la bord situé en bas à droite
        if( ( b.distance( i + 1, j + 1 ) < r ) && ( b.distance( i + 1, j + 1 ) != 0 ) && ( x > i + 1 ) && ( y > j + 1 ) ){
            this.contactBord( b, i + 1, j+ 1 );
            return;
        }
            // Cas avec le bord situé en bas à gauche
        if( ( b.distance( i, j + 1 ) < r ) && ( b.distance( i, j + 1 ) != 0 ) && ( x < i ) && ( y > j + 1 ) ){
            this.contactBord( b, i, j + 1 );
            return;
        }
            // Cas avec le bord situé en haut à droite
        if( ( b.distance( i + 1, j ) < r ) && ( b.distance( i + 1, j ) != 0 ) && ( x > i + 1 ) && ( y < j ) ){
            this.contactBord( b, i + 1, j );
            return;
        }
            // Cas avec le bord situé en haut à gauche
        if( ( b.distance( i, j ) < r ) && ( x < i ) && ( y < j ) ){
            this.contactBord( b, i, j );
        }
    }

}