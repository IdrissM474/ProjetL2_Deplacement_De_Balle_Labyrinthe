import java.awt.*;

public class Ball {

    private double x; // Coordonée en x de la Ball
    private double y; // Coordonée en y de la Ball
    private double r = 0.3; // Rayon de la Ball
    private double vx;
    private double vy;
    private double f = 0.5;
    private double a = 0.05;
    private double vmax = 5.0; // Vitesse maximal de la Ball

    public Ball( double x, double y ){
        this.x = x;
        this.y = y;
        this.vx = 0;
        this.vy = 0;
    }

    public double getX(){
        return this.x;
    }

    public double getY(){
        return this.y;
    }

    public double getR(){
        return this.r;
    }

    public double getVx(){
        return this.vx;
    }

    public double getVy(){
        return this.vy;
    }

    public double getV(){
        double v = Math.sqrt( ( this.vx * this.vx ) + ( this.vy * this.vy ) );
        if( v > this.vmax ){ // Vérifie que la vitesse calculé n'est pas plus grande que vmax
            return this.vmax;
        } else{
            return v;
        }
    }

    public void setX( double x ){
        this.x = x;
    }

    public void setY( double y ){
        this.y = y;
    }

    public void setVx( double val ){
        this.vx = val;
    }

    public void setVy( double val ){
        this.vy = val;
    }

    public void setInvX(){
        this.vx = -1.0 * this.vx;
    }

    public void setInvY(){
        this.vy = -1.0 * this.vy;
    }

    public double distance( int u, int v ){
        return Math.sqrt( ( ( this.x - u ) * ( this.x - u ) ) + ( ( this.y - v ) * ( this.y - v ) )  );
    }

    // Fonciton addToVx : Mise à jour de vx en fonction de sx ( la coordonée en x du vecteur de la souris )
    public void addToVx( double sx ){
        this.vx = this.vx + this.a * sx;

        // Cas limite, la vitesse doit être comprise entre -vmax et vmax
        if( this.vx > this.vmax ){
            this.vx = vmax;
        }
        if( this.vx < -1 * this.vmax ){
            this.vx = -1 * this.vmax;
        }

    }

    // Fonction addToVy : idem que AddToVx mais pour vy
    public void addToVy( double sy ){
        this.vy = this.vy + this.a * sy;

        if( this.vy > this.vmax ){
            this.vy = this.vmax;
        }
        if( this.vy < -1 * this.vmax ){
            this.vy = -1 * this.vmax;
        }
    }

    // Fonction deplacer : Mise à jour des coordonée x et y de la Ball en fonction de la vitesse
    // l'attribut delta représente le temp écouler en ms depuis la dernière mise à jour de la position de la Ball
    public void deplacer( long delta ){

        // D'après la formule v = d / t
        this.x = this.x + this.vx * ( delta / 1000.0 ); // delta /  1000.0 -> conversion de delta en seconde
        this.y = this.y + this.vy * ( delta / 1000.0 );

        // Cas limite : les coordonnées de la Ball ne sont jamais négative
        if( this.x < 0.0 ){
            this.x = 0.0;
        }
        if( this.y < 0.0 ){
            this.y = 0.0;
        }

        // Mise à jour des coordonée de la vitesse de la Ball en fonction du frottement
        double v = this.getV();
        // Cas limite : si v < this.f => this.f / v > 1 =>  1 - ( this.f / v ) < 0 la Ball va aller dans le sens opposé
        //              v == pour ne pas diviser par zero
        if( v < this.f || v == 0 ){
            this.vx = 0.0;
            this.vy = 0.0;
        } else {
                this.vx = this.vx * ( 1 - ( this.f / v ) );
                this.vy = this.vy * ( 1 - ( this.f / v ) );
        }

        // Stop la coordonnée si celle-ci est trop petite pour eviter les micros mouvements
        if( Math.abs( this.vx ) < 0.01 ){
            this.vx = 0;
        }
        if( Math.abs( this.vy ) < 0.01 ){
            this.vy = 0;
        }

    }






}