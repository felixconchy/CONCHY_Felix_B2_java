package partie1;


public class PotionDeBase implements Potion {

    
    @Override
    public int getPV() { return 50; }

    
    @Override
    public String getEffets() { return "Soin de base"; }
}
