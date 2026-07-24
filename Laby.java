import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Laby {

    private int hauteur;
    private int largeur;
    private Square[][] grille;
    private Ball B;
    private String fichier; // Nom du fichier dans lequel est la Ball
    private ArrayList<Sortie> tabSortie;
    private ArrayList<CaseTunnel> tabTunnel;

    public Laby( String fichier ){
        try{

            this.fichier = fichier;
            this.tabTunnel = new ArrayList<CaseTunnel>( 0 );
            this.tabSortie = new ArrayList<Sortie>( 0 );
            Scanner sc = new Scanner( new FileInputStream( fichier ) );
            this.largeur = sc.nextInt(); // Le premier entier du fichier est l'abscise du laby
            this.hauteur = sc.nextInt(); // Le deuxieme entier du fichier est l'ordonnée du laby
            sc.nextLine();
            this.grille = new Square[ hauteur ][ largeur ];
            Square T1 = null; // Variable pour le premier teleporteur
            Square T2 = null; // Variable pour le second teleporteur
            Point P1 = null;  // Variable pour les coordonées de T1 le premier Teleporteur
            for( int ord = 0; ord < this.hauteur; ord++ ){
                String line = sc.nextLine();
                for( int abs = 0; abs < this.largeur; abs++ ){
                    Square S;
                    char c = line.charAt( abs );
                    switch( c ){
                        case '#' : S = new CaseIntraversable( abs, ord ); break;
                        case '_' : S = new CaseTraversable( abs, ord ); break;
                        case '0' : Ball b = new  Ball( abs, ord ); this.B = b; S = new CaseTraversable( abs, ord, this.B ); break;
                        case 'S' : S = new Sortie( abs, ord ); this.tabSortie.add( ( Sortie )( S ) ); break;
                        case 'T' : if( T1 == null ){ T1 = new Teleporteur( abs, ord ); S = T1; P1 = new Point(abs, ord); }else{ T2 = new Teleporteur(abs, ord, (Teleporteur)T1); ((Teleporteur)(T1)).setNextTp( (Teleporteur)T2 ); this.grille[ P1.getY() ][ P1.getX() ] = T1; S = T2; }; break;
                        case 'M' : S = new CaseSecrete( abs, ord ); break;
                        case 'P' : S = new CaseTunnel( abs, ord, this.niveauSuivant() ); this.tabTunnel.add( ( CaseTunnel )( S ) ); break;
                        default : S = null; break;
                    }
                    this.grille[ ord ][ abs ] = S;

                }
            }
            sc.close();
        } catch ( IOException e ) { e.printStackTrace(); }
    }

    public int getHauteur(){
        return this.hauteur;
    }

    public int getLargeur(){
        return this.largeur;
    }

    public Square getSquare( int abs, int ord ){
        return this.grille[ ord ][ abs ];
    }

    // Fonction gagne() : renvoie True si la Ball est dans une case sortie sinon False
    public boolean gagne(){
        for( int i = 0; i < this.tabSortie.size(); i++ ){
            if( this.tabSortie.get( i ).getWin() ){
                return true;
            }
        }
        return false;
    }


    public CaseTunnel getCaseTunnel(){
        for( int id = 0; id < this.tabTunnel.size(); id++ ){
            if( this.tabTunnel.get( id ).getWin() ){
                return this.tabTunnel.get( id );
            }
        }
        return null;
    }

    public Square getBallSquare(){
        int abs = ( int ) ( this.B.getX() );
        int ord = ( int ) ( this.B.getY() );
        return this.grille[ ord ][ abs ];

    }

    public Ball getBall(){
        return this.B;
    }

    // Fonciton niveauSuivant : renvoie en String le prochain niveau en fonction du niveau dans lequel est la Ball
    public String niveauSuivant(){
        if( this.fichier.endsWith( "laby1.txt" ) ){
            return "out/production/BounceTall/laby2.txt";
        } else if( this.fichier.endsWith("laby2.txt") ){
            return "out/production/BounceTall/laby3.txt";
        }
        return this.fichier;
    }

    // Fonction getSpecialSquare : renvoie dans une ArrayList toute les cases qui sont des sous classes de CaseTraversable et CaseIntraversable
    public ArrayList<Square> getSpecialSquare(){
        ArrayList<Square> tab = new ArrayList<>( 0 );
        for( int i = 0; i < this.hauteur; i++ ){
            for( int j = 0; j < this.largeur; j++ ){
                if( this.grille[ i ][ j ] instanceof Sortie ){
                    tab.add( this.grille[ i ][ j ] );
                }
                if( this.grille[ i ][ j ] instanceof Teleporteur ){
                    tab.add( this.grille[ i ][ j ] );
                }
            }
        }
        return tab;
    }

    // FOnction tour : Effectue l'ensemble dse modification dans le labyen fonciton de l'emplacement de la Ball
    public void tour(){
        Square S = this.getBallSquare();
        int i = S.getAbs();
        int j = S.getOrd();
        double x = this.B.getX();
        double y = this.B.getY();
        double r = this.B.getR();

        // Verification des cases voisines cardinal pour un contact sur le coté
            // Contact sur les côté horizontal
        if( x + r > i + 1 && i + 1 < this.largeur ){
            this.grille[ j ][ i + 1 ].touch( this.B );
        }

        if( x - r < i && i - 1 >= 0 ){
            this.grille[ j ][ i - 1 ].touch( this.B );
        }
            // Contact sur les côtés vertical
        if( y + r > j + 1 && j + 1 < this.hauteur ){
            this.grille[ j + 1 ][ i ].touch( this.B );
        }
        if( y - r < j && j - 1 >= 0 ){
            this.grille[ j - 1 ][ i ].touch( this.B );
        }

        // Verification des cases voisines ( non cardinal ) pour un contact sur le coin d'une case
        // On vérifie si la Ball est en contact avec les 4 coordonnées autour d'elle et si oui appelle la fonction touch() pour la case associé
        if( ( this.B.distance( i, j ) < r ) && ( i - 1 >= 0 ) && ( j - 1 >= 0 ) ){
            this.grille[ j - 1 ][ i - 1 ].touch( this.B );
        }
        if( ( this.B.distance( i + 1, j ) < r ) && ( i + 1 < this.largeur ) && ( j - 1 >= 0 ) ){
            this.grille[ j - 1 ][ i + 1 ].touch( this.B );
        }
        if( ( this.B.distance( i, j + 1 ) < r ) && ( i - 1 >= 0 ) && ( j + 1 < this.hauteur ) ){
            this.grille[ j + 1 ][ i - 1 ].touch( this.B );
        }
        if( ( this.B.distance( i + 1, j + 1 ) < r ) && ( i + 1 < this.largeur ) && ( j + 1 < this.hauteur ) ){
            this.grille[ j + 1 ][ i + 1 ].touch( this.B );
        }

        // Appel a chaque tour pour les Case Sortie ou Teleporteur les méthodes entrer() et leave()
        ArrayList<Square> specialSquare = this.getSpecialSquare();
        for( int id = 0; id < specialSquare.size(); id++ ){
            specialSquare.get( id ).entrer( B );
            specialSquare.get( id ).leave( B );
        }


    }

}