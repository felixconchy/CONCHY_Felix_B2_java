package partie2;

import org.junit.jupiter.api.*;
import java.util.*;
import java.util.function.Function;
import static org.junit.jupiter.api.Assertions.*;

class Partie2Test {

    

    @Test
    void testPaireGetters() {
        Paire<String, Integer> p = new Paire<>("hello", 42);
        assertEquals("hello", p.getFirst());
        assertEquals(42, p.getSecond());
    }

    @Test
    void testPaireSwap() {
        Paire<String, Integer> p = new Paire<>("hello", 42);
        Paire<Integer, String> swapped = p.swap();
        assertEquals(42, swapped.getFirst());
        assertEquals("hello", swapped.getSecond());
    }

    @Test
    void testPaireToString() {
        Paire<String, Integer> p = new Paire<>("A", 1);
        assertNotNull(p.toString());
    }

    

    @Test
    void testMax() {
        assertEquals(9, OutilsGeneriques.max(List.of(3, 1, 9, 2)));
    }

    @Test
    void testMaxStrings() {
        assertEquals("zebra", OutilsGeneriques.max(List.of("apple", "zebra", "mango")));
    }

    @Test
    void testMaxEmpty() {
        assertThrows(NoSuchElementException.class,
                () -> OutilsGeneriques.max(List.<Integer>of()));
    }

    @Test
    void testConcat() {
        assertEquals("a-b-c", OutilsGeneriques.concat(List.of("a", "b", "c"), "-"));
    }

    @Test
    void testConcatEmpty() {
        assertEquals("", OutilsGeneriques.concat(List.<String>of(), "-"));
    }

    

    @Test
    void testMajusculeEtPrefixe() {
        Transformation<String> t = LambdaFactory.majusculeEtPrefixe();
        assertEquals(">> BONJOUR", t.appliquer("bonjour"));
    }

    @Test
    void testFactorielle() {
        Transformation<Integer> f = LambdaFactory.factorielle();
        assertEquals(1, f.appliquer(0));
        assertEquals(1, f.appliquer(1));
        assertEquals(6, f.appliquer(3));
        assertEquals(120, f.appliquer(5));
    }

    @Test
    void testFibonacci() {
        Function<Integer, Integer> fib = LambdaFactory.fibonacci();
        assertEquals(0, fib.apply(0));
        assertEquals(1, fib.apply(1));
        assertEquals(1, fib.apply(2));
        assertEquals(8, fib.apply(6));
        assertEquals(55, fib.apply(10));
    }

    

    private BoutiqueService buildBoutique() {
        List<Produit> produits = List.of(
                new Produit("1", "Epee", 150.0, "Armes", 5),
                new Produit("2", "Arc", 80.0, "Armes", 0),
                new Produit("3", "Potion", 10.0, "Consommables", 20),
                new Produit("4", "Armure", 300.0, "Defense", 2),
                new Produit("5", "Bouclier", 120.0, "Defense", 1)
        );
        return new BoutiqueService(produits);
    }

    @Test
    void testProduitsDisponibles() {
        BoutiqueService b = buildBoutique();
        List<Produit> dispo = b.getProduitsDisponibles();
        
        assertTrue(dispo.stream().allMatch(p -> p.stock() > 0));
        assertEquals(4, dispo.size());
        
        for (int i = 0; i < dispo.size() - 1; i++) {
            assertTrue(dispo.get(i).prix() <= dispo.get(i + 1).prix());
        }
    }

    @Test
    void testPrixMoyen() {
        BoutiqueService b = buildBoutique();
        
        assertEquals(115.0, b.getPrixMoyen("Armes"), 0.01);
    }

    @Test
    void testPrixMoyenCategorieVide() {
        BoutiqueService b = buildBoutique();
        assertEquals(0.0, b.getPrixMoyen("Magie"), 0.01);
    }

    @Test
    void testNomsParCategorie() {
        BoutiqueService b = buildBoutique();
        Map<String, List<String>> map = b.getNomsParCategorie();
        assertTrue(map.containsKey("Armes"));
        
        List<String> armes = map.get("Armes");
        assertEquals(List.of("Arc", "Epee"), armes);
    }

    @Test
    void testAlertesRupture() {
        BoutiqueService b = buildBoutique();
        
        
        Map<String, Long> alertes = b.getAlertesRupture(3);
        assertEquals(1L, alertes.getOrDefault("Armes", 0L));
        assertEquals(2L, alertes.getOrDefault("Defense", 0L));
    }

    @Test
    void testProduitLePlusCher() {
        BoutiqueService b = buildBoutique();
        Optional<Produit> max = b.getProduitLePlusCher();
        assertTrue(max.isPresent());
        assertEquals("Armure", max.get().nom());
    }

    @Test
    void testValeurTotaleStock() {
        BoutiqueService b = buildBoutique();
        
        assertEquals(1670.0, b.getValeurTotaleStock(), 0.01);
    }
}