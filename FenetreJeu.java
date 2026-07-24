import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

public class FenetreJeu extends JPanel implements MouseListener, MouseMotionListener {

    final int seuilTempsMs = 0;
    private Laby laby;
    private int tailleCase = 80;
    private int hauteur;
    private int largeur;
    private JFrame frame;
    private Timer timer;

    private boolean clicked = false; // <- Boolean qui permet de savoir si on souhaite commencer ou arreter de bougé la Ball
    private Point p1 = new Point( 0, 0 );
    private long t1 = 0;

    public FenetreJeu( JFrame frame, Laby l ){
        this.laby = l;
        this.hauteur = l.getHauteur();
        this.largeur = l.getLargeur();

        this.frame = frame;
        this.setBackground( new Color( 155, 155, 155 ) );
        this.setPreferredSize( new Dimension( this.largeur * this.tailleCase, this.hauteur * this.tailleCase ) );
        this.addMouseListener( this );
        this.addMouseMotionListener( this );


        this.timer = new Timer( 15, e -> {
            this.getBall().deplacer( 45 );
            this.getLaby().tour();
            if( this.getLaby().getCaseTunnel() != null ){
                this.changeLevel( this.getLaby().getCaseTunnel().getFile() );
            }
            if( this.gagne() ){ ( ( Timer )e.getSource() ).stop(); this.ecranFinal(); return; }
            this.repaint();
        } );
        this.timer.setInitialDelay( 0 );
        this.timer.start();

    }

    public Ball getBall(){
        return this.laby.getBall();
    }

    public Laby getLaby(){
        return this.laby;
    }

    // Fonciton gagne : renvoie true si la Ball est dans une case Sortie sinon False
    public boolean gagne(){
        return this.laby.gagne();
    }

    @Override
    public void paintComponent( Graphics g ){
        super.paintComponent( g );

        for( int i = 0; i < this.hauteur; i++ ){
            for( int j = 0; j < this.largeur; j++ ){

                Square S = this.laby.getSquare( j, i );

                if( S instanceof CaseIntraversable ){
                    if( S instanceof CaseSecrete ){
                        g.setColor( (( CaseSecrete )( S )).getColor() );
                        g.fillRect( j * this.tailleCase, i * this.tailleCase, this.tailleCase, this.tailleCase );
                    } else {
                        g.setColor(new Color(0, 0, 0));
                        g.fillRect(j * this.tailleCase, i * this.tailleCase, this.tailleCase, this.tailleCase);
                    }
                } else{
                    if( S instanceof Sortie ){
                        if( ( S instanceof CaseTunnel ) && ( S.getAbs() == this.largeur - 1 || S.getOrd() == this.hauteur - 1 ) ){
                            g.setColor( new Color( 255, 255, 255 ) );
                            g.fillRect( j * this.tailleCase, i * this.tailleCase, this.tailleCase, this.tailleCase );
                            break;
                        }
                        g.setColor( new Color( 0, 255, 0 ) );
                        g.fillRect( j * this.tailleCase, i * this.tailleCase, this.tailleCase, this.tailleCase );
                    } else if( S instanceof Teleporteur ){
                        int color = ( int )(( Teleporteur )( S ) ).getColor();
                        g.setColor( new Color( 0, 0, color ) );
                        g.fillRect( j * this.tailleCase, i * this.tailleCase, this.tailleCase, this.tailleCase );
                    } else {
                        g.setColor(new Color(255, 255, 255));
                        g.fillRect(j * this.tailleCase, i * this.tailleCase, this.tailleCase, this.tailleCase);
                    }
                }

                g.setColor( new Color( 155, 155, 155 ) );
                g.drawRect( j * this.tailleCase, i * this.tailleCase, this.tailleCase, this.tailleCase );

            }
        }

        // Affichage de la Ball à l'écran
        if( this.laby.getBall() != null ){
            int size = ( int ) ( 2 * this.laby.getBall().getR() * this.tailleCase );
            double xCentre = ( this.laby.getBall().getX() - this.laby.getBall().getR() ) * this.tailleCase;
            double yCentre = ( this.laby.getBall().getY() - this.laby.getBall().getR() ) * this.tailleCase;
            g.setColor( new Color( 255, 0, 0 ) );
            g.fillOval( ( int ) ( xCentre ), ( int ) ( yCentre ), size, size );
        }

        this.laby.getBallSquare();

    }

    // Ecran final avoir avoir gagne
    public void ecranFinal(){
        JPanel ecranFin = new JPanel( new BorderLayout() );
        JLabel label = new JLabel("GAGNE !");
        label.setFont( new Font( "Verdana", 1, 20 ) );
        label.setHorizontalAlignment( SwingConstants.CENTER );
        label.setSize( this.getSize() );
        ecranFin.add( label, BorderLayout.CENTER );
        this.frame.setContentPane( ecranFin );
        this.frame.revalidate();
        this.frame.repaint();
    }

    // Fonction changeLevel : Change le niveau est deplace la Ball dans ce nouveau niveau
    public void changeLevel( String file ){
        this.laby = new Laby( file ); // Change l'attribut laby avec le nouveau
        this.hauteur = this.laby.getHauteur(); // Changement de la hauter
        this.largeur = this.laby.getLargeur(); // Changement de la largeur

        setPreferredSize( new Dimension( this.largeur * this.tailleCase, this.hauteur * this.tailleCase ) ); // Redimensionnement de la taille de la fenêtre de jeu
        frame.pack();
        frame.setLocationRelativeTo( null );
        frame.revalidate(); // S'assurer qu'il n'y a aucun problème d'affichage
        frame.repaint(); // redesinne toute les éléments
    }

    @Override
    public void mouseDragged( MouseEvent e ){}

    @Override
    public void mouseMoved( MouseEvent e ){

        if( this.clicked ) {
            long t2 = System.currentTimeMillis(); // Obtenir un temp en ms entre le 1er Janvier 1970 et maintenant

            if ( t2 - this.t1 < this.seuilTempsMs ) {
                return;
            }

            Point p2 = new Point(e.getX(), e.getY());
            int sx = p2.getX() - this.p1.getX(); // Calcul du déplacement de la souris sur l'axe des abscisse
            int sy = p2.getY() - this.p1.getY(); // Calcul du déplacement de la souris sur l'axe des ordonnée

            this.laby.getBall().addToVx( sx );
            this.laby.getBall().addToVy( sy );
            this.p1 = p2;
            this.t1 = t2;
            this.repaint();
        } else{
            return;
        }
    }

    @Override
    public void mouseClicked( MouseEvent e ){
        this.clicked = !( this.clicked );
        if( this.clicked ){
            this.p1 = new Point( e.getX(), e.getY() );
            this.t1 = System.currentTimeMillis();
        }
        return;
    }

    @Override
    public void mousePressed( MouseEvent e ){}

    @Override
    public void mouseReleased( MouseEvent e ){}

    @Override
    public void mouseEntered( MouseEvent e ){}

    @Override
    public void mouseExited( MouseEvent e ){}

}