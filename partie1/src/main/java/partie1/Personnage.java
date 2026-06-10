package partie1;


public class Personnage {

    private final String nom;
    private final String classe;
    private int pv;
    private int mana;
    private String arme;
    private boolean estElite;
    private EtatPersonnage etat;

    private Personnage(Builder builder) {
        this.nom = builder.nom;
        this.classe = builder.classe;
        this.pv = builder.pv;
        this.mana = builder.mana;
        this.arme = builder.arme;
        this.estElite = builder.estElite;
    }
    
    public String getNom() { return nom; } 
    public String getClasse() { return classe; } 
    public int getPv() { return pv; }
    public int getMana() { return mana; }
    public String getArme() { return arme; }
    public boolean isEstElite() { return estElite; }
    public void setEtat(EtatPersonnage etat) {
        this.etat = etat;
    }
    public EtatPersonnage getEtat() {
        return etat;
    }

    @Override
    public String toString() {
        return "Personnage{nom='" + nom + "', classe='" + classe +
               "', pv=" + pv + ", mana=" + mana +
               ", arme='" + arme + "', estElite=" + estElite + "}";
    }

    public static class Builder {

        
        private final String nom;
        private final String classe;
        private int pv = 100;
        private int mana = 50;
        private String arme = "Poings";
        private boolean estElite = false;

        
        public Builder(String nom, String classe) {
            this.nom = nom;
            this.classe = classe;
        }

        public Builder pv(int pv) {
            this.pv = pv;
            return this;
        }

        public Builder mana(int mana) {
            this.mana = mana;
            return this;
        }

        public Builder arme(String arme) {
            this.arme = arme;
            return this;
        }

        public Builder estElite(boolean estElite) {
            this.estElite = estElite;
            return this;
        }
      
        public Personnage build() {
            if (nom == null || nom.isBlank()) {
                throw new IllegalArgumentException("Le nom du personnage ne peut pas être null ou vide.");
            }
            if (classe == null || classe.isBlank()) {
                throw new IllegalArgumentException("La classe du personnage ne peut pas être null ou vide.");
            }
            return new Personnage(this);
        }
    }
}
