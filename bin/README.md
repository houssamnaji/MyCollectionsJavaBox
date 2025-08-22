# MyCollectionsLab

Petit framework pédagogique qui **réimplémente** des structures de données de base en Java et **quelques algorithmes de tri**,
avec **interfaces maison**, **tests unitaires (JUnit 5)** et **Javadoc**. Pensé pour un PFE chez Oracle (Casa) pour montrer la maîtrise des fondamentaux.

## ✅ Contenu

- `core/` : interfaces (`MyList`, `MySet`, `MyMap`)
- `impl/` : implémentations (`MyArrayList`, `MyLinkedList`, `MyHashSet`, `MyTreeSet`, `MyHashTable`)
- `util/` : algorithmes (`MySort`) — insertion, fusion, rapide, radix
- `string/` : `MyString` (immuable) et `MyStringBuilder` (mutable)
- `demo/` : `Main` (exemples d'utilisation)
- `test/` : tests JUnit 5

## 🔧 Prérequis

- Java 17+
- Maven 3.9+

## ▶️ Démarrer

```bash
# compiler + exécuter les tests
mvn -q clean test

# générer la Javadoc (dans target/site/apidocs)
mvn -q javadoc:javadoc

# exécuter la démo
mvn -q -DskipTests exec:java -Dexec.mainClass="com.mycollections.demo.Main"
```
> Astuce : si vous n'utilisez pas `exec-maven-plugin`, vous pouvez lancer la démo depuis votre IDE ou via `javac/java` manuellement.

## 🧠 Complexités – vue d'ensemble

### Structures (temps amorti / moyen vs pire des cas)

| Structure        | Opération         | Temps (moyen) | Temps (pire) | Espace |
|------------------|-------------------|---------------|--------------|--------|
| **MyArrayList**  | `get(i)`          | O(1)          | O(1)         | O(n)   |
|                  | `add` (fin)       | O(1)*         | O(n) (resize)| O(n)   |
|                  | `contains(x)`     | O(n)          | O(n)         | O(n)   |
|                  | `remove(i)`       | O(n)          | O(n)         | O(n)   |
| **MyLinkedList** | `get(i)`          | O(n)          | O(n)         | O(n)   |
|                  | `add` (fin)       | O(1)**        | O(n)         | O(n)   |
|                  | `contains(x)`     | O(n)          | O(n)         | O(n)   |
|                  | `remove(i)`       | O(n)          | O(n)         | O(n)   |
| **MyHashSet**    | `add/contains/remove` | O(1)      | O(n)         | O(n)   |
| **MyTreeSet**    | `add/contains/remove` | O(log n)  | O(n)†        | O(n)   |
| **MyHashTable**  | `put/get/remove`  | O(1)          | O(n)         | O(n)   |

\* Amorti (agrandissement du tableau de temps en temps).  
\** Avec pointeur `tail`.  
† Arbre binaire de recherche **non équilibré** : pire cas linéaire (entrée déjà triée).

### Algorithmes de tri

| Algorithme       | Meilleur | Moyen     | Pire      | Espace    | Stable |
|------------------|----------|-----------|-----------|-----------|--------|
| Insertion Sort   | O(n)     | O(n²)     | O(n²)     | O(1)      | Oui    |
| Merge Sort       | O(n log n)| O(n log n)| O(n log n)| O(n)     | Oui    |
| Quick Sort       | O(n log n)| O(n log n)| O(n²)     | O(log n)  | Non    |
| Radix Sort (LSD) | —        | O(n·k)    | O(n·k)    | O(n + k)  | Oui    |

> `k` = nombre de chiffres/largeur de clé (p.ex. base 10 → k ≈ #digits).  
> `Stable` = l’ordre relatif des éléments égaux est conservé.

## 🧪 Philosophie des tests
- Tests unitaires ciblés et simples (structure → opérations de base ; tri → ordre correct, cas bord).
- Pas d’optimisation prématurée : le but est **pédagogique**.

## 📝 Style & Javadoc
- Chaque classe publique a une Javadoc concise, humaine et utile.
- `toString()` implémenté sur les structures pour un debug agréable.

## 📂 Arborescence
```
src/
 └── main/java/com/mycollections
     ├── core
     ├── impl
     ├── string
     ├── util
     └── demo
 └── test/java/com/mycollections/test
```

---

**Licence** : MIT (à adapter selon besoin).
