package partie3;

import org.junit.jupiter.api.*;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class Partie3Test {

    

    @Test
    void testGetNomTable() {
        assertEquals("joueurs", Inspecteur.getNomTable(Joueur.class));
    }

    @Test
    void testGetNomTableSansAnnotation() {
        assertThrows(IllegalArgumentException.class,
                () -> Inspecteur.getNomTable(String.class));
    }

    @Test
    void testGetColonnes() {
        List<String> colonnes = Inspecteur.getColonnes(Joueur.class);
        assertTrue(colonnes.contains("pseudo"));
        assertTrue(colonnes.contains("score"));
        assertFalse(colonnes.contains("motDePasseHash")); 
    }

    @Test
    void testGetColonnesObligatoires() {
        List<String> obligatoires = Inspecteur.getColonnesObligatoires(Joueur.class);
        assertTrue(obligatoires.contains("pseudo"));
        assertFalse(obligatoires.contains("score")); 
    }

    @Test
    void testGetMethodesLoggables() {
        List<String> methodes = Inspecteur.getMethodesLoggables(Joueur.class, "WARN");
        assertTrue(methodes.contains("resetScore"));
    }

    @Test
    void testGetMethodesLoggablesAutreNiveau() {
        List<String> methodes = Inspecteur.getMethodesLoggables(Joueur.class, "INFO");
        assertTrue(methodes.isEmpty());
    }

    

    @Test
    void testGenererSelect() {
        String sql = GenerateurSQL.genererSelect(Joueur.class);
        assertEquals("SELECT pseudo, score FROM joueurs", sql);
    }

    @Test
    void testGenererSelectSansEntite() {
        assertThrows(IllegalArgumentException.class,
                () -> GenerateurSQL.genererSelect(String.class));
    }

    @Test
    void testGenererInsert() throws Exception {
        Joueur j = new Joueur("Alice", 1500, "hashed");
        String sql = GenerateurSQL.genererInsert(j);
        assertEquals("INSERT INTO joueurs (pseudo, score) VALUES ('Alice', 1500)", sql);
    }

    @Test
    void testGenererInsertNullObligatoire() {
        Joueur j = new Joueur(null, 0, "hashed");
        assertThrows(IllegalStateException.class, () -> GenerateurSQL.genererInsert(j));
    }
}
