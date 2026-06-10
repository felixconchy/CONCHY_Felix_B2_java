package partie1;


public abstract class EtatPersonnage {

    
    protected Personnage personnage;

    
    public EtatPersonnage(Personnage personnage) {
        this.personnage = personnage;
    }

    
    public abstract String attaquer(String cible);

    
    public abstract String recevoirPoison();

    
    public abstract String mourir();
}
