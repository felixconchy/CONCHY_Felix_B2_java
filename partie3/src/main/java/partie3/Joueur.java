package partie3;


@Entite(table = "joueurs")
public class Joueur {

    @Colonne(nom = "pseudo", nullable = false)
    private String pseudo;

    @Colonne(nom = "score")
    private int score;

    private String motDePasseHash; 

    
    public Joueur() {}

    
    public Joueur(String pseudo, int score, String motDePasseHash) {
        this.pseudo = pseudo;
        this.score = score;
        this.motDePasseHash = motDePasseHash;
    }

    
    public String getPseudo() { return pseudo; }

    
    public void setPseudo(String pseudo) { this.pseudo = pseudo; }

    
    public int getScore() { return score; }

    
    @Loggable(niveau = "WARN")
    public void resetScore() {
        this.score = 0;
    }
}
