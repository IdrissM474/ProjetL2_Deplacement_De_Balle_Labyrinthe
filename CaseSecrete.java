import java.awt.*;

public class CaseSecrete extends CaseIntraversable{
    // Une case secrete et une caseIntraversable qui apparait à l'écran commme une caseTraversable, au premier contact avec cette case, sa couleur change
    private Color color; // Couleur de la CaseSecrete en fonction de ses contacts avec la Ball

    public CaseSecrete( int x, int y ){
        super( x, y );
        this.color = new Color( 255, 255, 255 );
    }

    public Color getColor(){
        return this.color;
    }

    // Fonction changeColor() : change l'attribut color de la CaseSecrete
    public void changeColor(){
        this.color = new Color( 0, 0, 0 );
    }

    @Override
    public void touch( Ball b ){
        super.touch( b ); // évite de réécrire le même code car déjà définie dans la classe mere
        this.changeColor(); // Pour changer la couleur de la CaseSecrete après le contact avec la Ball
    }

}
