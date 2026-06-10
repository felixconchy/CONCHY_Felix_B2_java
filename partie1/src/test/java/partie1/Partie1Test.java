package partie1;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class Partie1Test {

    

    @BeforeEach
    void resetSingleton() {
        GameServer.resetInstance();
    }

    @Test
    void testSingletonSameInstance() {
        GameServer s1 = GameServer.getInstance();
        GameServer s2 = GameServer.getInstance();
        assertSame(s1, s2);
    }

    @Test
    void testSingletonPort() {
        assertEquals(8080, GameServer.getInstance().getPort());
    }

    @Test
    void testConnect() {
        GameServer server = GameServer.getInstance();
        server.connect();
        server.connect();
        assertEquals(2, server.getConnectedPlayers());
    }

    

    @Test
    void testBuilderDefaults() {
        Personnage p = new Personnage.Builder("Aragorn", "Guerrier").build();
        assertEquals("Aragorn", p.getNom());
        assertEquals("Guerrier", p.getClasse());
        assertEquals(100, p.getPv());
        assertEquals(50, p.getMana());
        assertEquals("Poings", p.getArme());
        assertFalse(p.isEstElite());
    }

    @Test
    void testBuilderCustom() {
        Personnage p = new Personnage.Builder("Gandalf", "Mage")
                .pv(200).mana(300).arme("Bâton").estElite(true).build();
        assertEquals(200, p.getPv());
        assertEquals(300, p.getMana());
        assertEquals("Bâton", p.getArme());
        assertTrue(p.isEstElite());
    }

    @Test
    void testBuilderThrowsOnNullNom() {
        assertThrows(IllegalArgumentException.class,
                () -> new Personnage.Builder(null, "Mage").build());
    }

    @Test
    void testBuilderThrowsOnEmptyClasse() {
        assertThrows(IllegalArgumentException.class,
                () -> new Personnage.Builder("Gandalf", "").build());
    }

    

    @Test
    void testForgeronEpee() {
        Forgeron f = new ForgeronEpee();
        Arme arme = f.forger();
        assertEquals("Épée", arme.nom());
        assertEquals(80, arme.degats());
    }

    @Test
    void testForgeronArc() {
        Forgeron f = new ForgeronArc();
        Arme arme = f.forger();
        assertEquals("Arc", arme.nom());
        assertEquals(60, arme.degats());
    }

    @Test
    void testPresenterArme() {
        String desc = new ForgeronEpee().presenterArme();
        assertTrue(desc.contains("Épée") && desc.contains("80"));
    }

    

    @Test
    void testPotionDeBase() {
        Potion p = new PotionDeBase();
        assertEquals(50, p.getPV());
        assertTrue(p.getEffets().contains("Soin de base"));
    }

    @Test
    void testAvecAntidote() {
        Potion p = new AvecAntidote(new PotionDeBase());
        assertEquals(50, p.getPV());
        assertTrue(p.getEffets().contains("Antidote"));
    }

    @Test
    void testAvecMana() {
        Potion p = new AvecMana(new PotionDeBase());
        assertEquals(80, p.getPV());
        assertTrue(p.getEffets().contains("Restauration de mana"));
    }

    @Test
    void testPotionDouble() {
        Potion p = new AvecAntidote(new AvecMana(new PotionDeBase()));
        assertEquals(80, p.getPV());
        assertTrue(p.getEffets().contains("Antidote"));
        assertTrue(p.getEffets().contains("Restauration de mana"));
    }

    

    @Test
    void testNotificationUrgenteEmail() {
        
        Notification n = new NotificationUrgente(new CanalEmail());
        assertDoesNotThrow(() -> n.notifier("alice@test.com", "Serveur down"));
    }

    @Test
    void testNotificationNormaleSMS() {
        Notification n = new NotificationNormale(new CanalSMS());
        assertDoesNotThrow(() -> n.notifier("+33600000000", "Bienvenue"));
    }

    

    @Test
    void testEtatVivantAttaquer() {
        Personnage p = new Personnage.Builder("Arthur", "Guerrier").build();
        EtatPersonnage etat = new EtatVivant(p);
        String result = etat.attaquer("Dragon");
        assertTrue(result.contains("Arthur") && result.contains("Dragon"));
    }

    @Test
    void testEtatVivantRecevoirPoison() {
        Personnage p = new Personnage.Builder("Arthur", "Guerrier").build();
        EtatPersonnage etat = new EtatVivant(p);
        etat.recevoirPoison();
        assertInstanceOf(EtatEmpoisonne.class, p.getEtat());
    }

    @Test
    void testEtatEmpoisonneAttaquer() {
        Personnage p = new Personnage.Builder("Arthur", "Guerrier").build();
        EtatPersonnage etat = new EtatEmpoisonne(p);
        String result = etat.attaquer("Loup");
        assertTrue(result.contains("poison"));
    }

    @Test
    void testEtatMortToutesActions() {
        Personnage p = new Personnage.Builder("Arthur", "Guerrier").build();
        EtatMort mort = new EtatMort(p);
        assertTrue(mort.attaquer("X").contains("mort"));
        assertTrue(mort.recevoirPoison().contains("mort"));
        assertTrue(mort.mourir().contains("mort"));
    }
}
