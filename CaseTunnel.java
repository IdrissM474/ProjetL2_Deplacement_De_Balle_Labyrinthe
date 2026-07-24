public class CaseTunnel extends Sortie{

    private String fichier; // chemin du fichier pour le prochain niveau

    public CaseTunnel( int x, int y ){
        super( x, y );
        this.fichier = null;
    }

    public CaseTunnel( int x, int y, String fichier ){
        super( x, y );
        this.fichier = fichier;
    }

    public String getFile(){
        return this.fichier;
    }

}
