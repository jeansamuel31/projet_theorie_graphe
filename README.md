# Théorie des Graphes — Algorithme de Floyd-Warshall

Projet académique Java implémentant l'algorithme de Floyd-Warshall pour la recherche de plus courts chemins dans un graphe orienté pondéré.

---

## Fonctionnalités

- **Lecture d'un graphe** depuis un fichier texte (format structuré)
- **Construction de la matrice d'adjacence** à partir de la liste des arcs
- **Algorithme de Floyd-Warshall** : calcul des plus courts chemins entre toutes les paires de sommets
- **Matrice Pi** : reconstruction du chemin optimal entre deux sommets quelconques
- **Détection de circuit absorbant** : vérifie si le graphe contient un cycle de poids négatif
- **Affichage formaté** des matrices D et Pi dans la console et dans un fichier de trace
- **Sauvegarde automatique** des résultats d'exécution dans un fichier de trace

---

## Structure du projet

```
projet/
├── src/
│   ├── projet/
│   │   └── LC9_main.java          # Fichier principal
│   ├── LC9-GraphesTest/
│   │   ├── LC9-graphe1.txt        # Fichiers de graphes de test
│   │   ├── LC9-graphe2.txt
│   │   └── ...
│   └── LC9-TracesExecution/
│       ├── LC9-trace1.txt         # Traces d'exécution générées
│       └── ...
```

---

## Format des fichiers de graphe

Les fichiers `.txt` suivent ce format :

```
<nombre de sommets>
<nombre d'arcs>
<sommet_debut> <sommet_fin> <poids>
<sommet_debut> <sommet_fin> <poids>
...
```

**Exemple :**
```
4
5
0 1 3
0 2 8
1 3 2
2 1 -4
3 0 1
```

Les sommets sont numérotés à partir de **0**. L'absence d'arc entre deux sommets est représentée en interne par la valeur sentinelle `42` (constante `Graphe.VIDE`), affichée comme `*` dans les matrices.

---

## Lancement

### Prérequis

- Java 8 ou supérieur
- IDE Eclipse (structure de projet compatible) ou compilation manuelle

### Compilation et exécution

```bash
# Depuis la racine du projet
javac -d bin src/projet/LC9_main.java
java -cp bin projet.LC9_main
```

### Déroulement

1. Le programme demande le **numéro du graphe** à charger (ex : `1` pour `LC9-graphe1.txt`)
2. Il affiche la **matrice d'adjacence** initiale
3. Il applique l'**algorithme de Floyd-Warshall** et affiche :
   - La **matrice D** (distances minimales)
   - La **matrice Pi** (prédécesseurs pour reconstruction de chemin)
4. Il indique si un **circuit absorbant** est présent
5. Si aucun circuit absorbant : il demande deux sommets et affiche le **plus court chemin**
6. Il propose de tester un nouveau graphe (`oui` / `non`)

Les résultats sont automatiquement sauvegardés dans `LC9-TracesExecution/LC9-trace<n>.txt`.

---

## Applications réelles

Floyd-Warshall est utilisé dans de nombreux domaines :

- **GPS et navigation** : calcul des itinéraires optimaux entre toutes les paires de villes dans un réseau routier
- **Réseaux informatiques** : protocole de routage OSPF, qui détermine les chemins les plus courts entre routeurs
- **Analyse de réseaux sociaux** : détection de relations indirectes et calcul de la proximité entre utilisateurs
- **Finance** : détection d'opportunités d'arbitrage dans les graphes de taux de change (un cycle de poids négatif = arbitrage possible)

## Algorithme de Floyd-Warshall

L'algorithme calcule les plus courts chemins entre **toutes les paires de sommets** en complexité **O(n³)**, où n est le nombre de sommets.

**Principe :** pour chaque sommet intermédiaire `k`, on vérifie si passer par `k` améliore le chemin entre chaque paire `(i, j)` :

```
si D[i][k] + D[k][j] < D[i][j]
    alors D[i][j] = D[i][k] + D[k][j]
         Pi[i][j] = k
```

**Détection de circuit absorbant :** si après une passe supplémentaire de Floyd les valeurs de la matrice D changent encore, c'est qu'un cycle de poids négatif existe — le problème du plus court chemin n'a alors pas de solution.

---

## Classes principales

| Classe | Rôle |
|--------|------|
| `Sommet` | Représente un nœud du graphe (identifié par un entier) |
| `Arc` | Représente un arc orienté pondéré entre deux sommets |
| `Graphe` | Contient la liste des arcs, les méthodes de calcul (Floyd, circuit absorbant, chemin) |
| `LC9_main` | Point d'entrée, lecture des fichiers, orchestration de l'exécution |

---

## Auteur

Jean-Samuel HAUDIE — Projet de Théorie des Graphes, EFREI Paris
