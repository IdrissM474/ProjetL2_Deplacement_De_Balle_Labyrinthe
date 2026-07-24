import javax.swing.*;
import java.awt.*;

public class Acceuil extends JPanel {

    public Acceuil( JFrame frame ){

        this.setLayout( new BorderLayout() );
        this.setBackground( new Color( 125, 125, 125 ) );
        this.setPreferredSize( new Dimension( 400, 300 ) );

        // Création du titre qui se trouve au Nord du BorderLayout
        JLabel titre = new JLabel( "BOUNCE TALL", SwingConstants.CENTER ); // -> SwingConstants.CENTER permet de remettre au centre quelque soit le point de repère ( Nord, Sud, Est, ouest, Center )
        titre.setFont( new Font( "Arial", Font.BOLD, 32 ) ); // <- Pour le police, le style et la taille du JLabel
        titre.setForeground( new Color( 0, 0, 0 ) ); // <- La couleur de la police

        // Création du Button Play
        JButton play = new JButton( "JOUER" );
        play.setFont( new Font( "Calibri", Font.BOLD, 20 ) );
        play.setForeground( new Color( 0, 0, 0 ) ); // <- La couleur du bouton
        play.setBackground( new Color( 150, 150, 150 ) );
        play.addActionListener( e -> {
            FenetreJeu FDJ = new FenetreJeu( frame,  new Laby( "out/production/BounceTall/laby1.txt" ));
            frame.setContentPane( FDJ ); // <- On enlève de l'affichage la page d'acceuil pour la remplaceravecla FenetreJeu
            frame.pack(); // <- Pour redimensionnez la taille de la fenetre
            frame.setLocationRelativeTo( null ); // <- Pour mettre la fenetre au centre de l'écran
            frame.revalidate();
        } );

        // Création Panel intermédiaire pour stocker le bouton PLAY
        JPanel BouttonCenter = new JPanel(); // <- Evite que le bouton PLAY prenne toute la partie CENTER du BorderLayout
        BouttonCenter.setPreferredSize( new Dimension( 500, 500 ) );
        BouttonCenter.setBorder( BorderFactory.createEmptyBorder( 100, 0, 20, 0 ) ); // <- Pour définier en pixel l'espacement entre le Boutton est les Cote du BorderLayout
        BouttonCenter.setOpaque( false ); // <- Pour mettre le Boutton en opaque cart one ne souhaite pas le voir
        BouttonCenter.add( play );

        add( titre, BorderLayout.NORTH ); // <- Ajoute au NORTH du BorderLayout le titre
        add( BouttonCenter, BorderLayout.CENTER ); // <- Ajoute au CENTER la panel qui contient le bouton PLAY et l'espacement

    }

}
