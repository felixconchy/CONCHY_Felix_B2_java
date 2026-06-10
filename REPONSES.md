# REPONSES.md — Java Avancé B2 2025/2026

> Rendu : CONCHY_Felix_B2_Java.zip  
> Lien Git : https://github.com/felixconchy/CONCHY_Felix_B2_java.git


## § 1.A — Singleton (Double-Checked Locking)

### Question 1 — Pourquoi volatile est-il indispensable ?

Sans volatile, le compilateur Java et le processeur sont libres de réordonner les instructions pour optimiser l'exécution. L'affectation instance = new GameServer() n'est pas atomique : elle se décompose en trois étapes :

1. Allouer la mémoire pour l'objet.
2. Appeler le constructeur (initialiser les champs).
3. Affecter la référence à instance.

Sans volatile, le JIT peut réordonner les étapes 2 et 3, ce qui signifie qu'un second thread peut lire une référence non nulle dans instance avant que le constructeur ait terminé. Il obtiendrait alors un objet partiellement initialisé et planterait silencieusement.

Le mot-clé volatile impose une barrière mémoire (memory barrier) : toute écriture sur instance est immédiatement visible par tous les threads, et les réordonnancements autour de cette variable sont interdits.

### Question 2 — Alternative plus simple et tout aussi thread-safe

L'alternative la plus simple est le Singleton par initialisation de classe (pattern *Initialization-on-demand holder*), ou plus directement, l'initialisation statique directe :

java
public class GameServer {
    private static final GameServer INSTANCE = new GameServer();
    private GameServer() { /* ... */ }
    public static GameServer getInstance() { return INSTANCE; }
}


La JVM garantit que l'initialisation des champs statiques est thread-safe et effectuée une seule fois, au chargement de la classe. Cette approche est préférable car :
- Elle est plus lisible et moins sujette aux erreurs.
- Elle s'appuie sur une garantie fondamentale de la JVM, sans mécanisme de synchronisation explicite.
- Le Double-Checked Locking est notoire pour ses subtilités et reste une source d'erreurs même pour des développeurs expérimentés.



## § 1.F — State vs if/else sur enum

### Question 3 — Différence entre le pattern State et un if/else sur enum

Avec un if/else (ou switch) sur un enum EtatType { VIVANT, EMPOISONNE, MORT }, toute la logique de comportement est concentrée dans la classe Personnage elle-même. Chaque nouvelle action (attaquer, recevoirPoison, mourir) nécessite un branchement conditionnel sur l'état, et chaque nouvel état oblige à modifier toutes ces méthodes.

Le pattern State délègue le comportement à des objets d'état distincts (EtatVivant, EtatEmpoisonne, EtatMort). Chaque classe encapsule uniquement la logique qui lui appartient.

Avantage concret dans ce contexte : si l'on ajoute un état EtatPétrifié, il suffit de créer une nouvelle classe EtatPétrifié extends EtatPersonnage et d'y définir son comportement. Aucune modification de Personnage ni des autres états n'est nécessaire. Avec le if/else, il faudrait ouvrir et modifier chaque méthode pour y ajouter un cas supplémentaire, ce qui viole le principe Ouvert/Fermé (Open/Closed Principle).
