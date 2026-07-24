import javax.swing.*;
import java.util.ArrayList;
import java.util.Timer.*;

public class Jeu {

    public static void main( String[] args ){
        JFrame frame = new JFrame( "BounceTall" );

        frame.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
        frame.setContentPane( new Acceuil( frame ) );
        frame.pack();
        frame.setLocationRelativeTo( null );
        frame.setVisible( true );

    }

}