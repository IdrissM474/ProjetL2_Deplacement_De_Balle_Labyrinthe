import java.awt.*;

public class CaseTraversable extends Square {

    private Ball content;

    public CaseTraversable( int x, int y ){
        super( x, y );
        this.content = null;
    }

    public CaseTraversable( int x, int y, Ball b ){
        super( x, y );
        this.content = b;
    }

    public Ball getContent(){
        return this.content;
    }

    public void setContent( Ball b ){
        this.content = b;
    }

    @Override
    public boolean isEmpty(){
        return ( this.content == null );
    }

    @Override
    public void entrer( Ball b ){} // Si une Ball b entre dans une CaseTraversable, rien ne se passe

    @Override
    public void leave( Ball b ){} // Si une Ball b quitte une CaseTraversable, rien ne se pasee

    @Override
    public void touch( Ball b ){} // Si une Ball b touche une CaseTraversable, rien ne se passe




}