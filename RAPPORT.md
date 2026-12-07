# INF4067 – Patterns de structuration : Adapter et Composite

Devoir sur le support 4 (« Patterns de structuration », 2026-2027) :

1. **Adapter – Exemple 1** : génération de documents PDF par le serveur web ;
2. **Adapter – Exemple 2** : utiliser la liste doublement chaînée `DList` comme pile ;
3. **Composite – Exercice (question 4)** : code Java du système de fichiers.

Le code est en Java 17, un paquetage par partie (`cm.uy1.inf4067.adapter.exemple1`, `adapter.exemple2`, `composite`).

---

## 1. Adapter – Exemple 1 : documents PDF

### Problème

Le serveur web du système de vente de véhicules en ligne manipule des documents (factures, bons de livraison) à travers la classe `Document`, implémentée pour le HTML. L'entreprise veut aussi des documents PDF. Un composant existant, `ComposantPdf`, sait les produire, mais son interface (`pdfFixeContenu`, `pdfPrepareAffichage`…) n'est pas celle de `Document`. On ne veut ni recoder ce composant ni modifier le serveur web.

### Solution

`DocumentPdf` est l'**adaptateur** : il implémente `Document` et délègue chaque opération au `ComposantPdf` qu'il référence (association `outilPdf`).

| Rôle du patron | Classe |
|---|---|
| Interface (cible) | `Document` |
| Client | `ServeurWeb` |
| Adaptateur | `DocumentPdf` |
| Adapté | `ComposantPdf` |
| Autre implémentation de la cible | `DocumentHtml` |

```mermaid
classDiagram
    class Document {
        <<interface>>
        +setContenu(contenu)
        +dessine()
        +imprime()
    }
    class ServeurWeb {
        +genererDocument(document, contenu)
    }
    class DocumentHtml
    class DocumentPdf
    class ComposantPdf {
        <<Component>>
        +pdfFixeContenu(contenu)
        +pdfPrepareAffichage()
        +pdfRafraichir()
        +pdfTermineAffichage()
        +pdfEnvoieImprimante()
    }
    ServeurWeb --> Document
    Document <|.. DocumentHtml
    Document <|.. DocumentPdf
    DocumentPdf --> "1" ComposantPdf : outilPdf
```

Correspondance des opérations dans `DocumentPdf` :

| `Document` | Appels au `ComposantPdf` |
|---|---|
| `setContenu(contenu)` | `pdfFixeContenu(contenu)` |
| `dessine()` | `pdfPrepareAffichage()`, `pdfRafraichir()`, `pdfTermineAffichage()` |
| `imprime()` | `pdfEnvoieImprimante()` |

Une opération de la cible peut donc correspondre à plusieurs opérations de l'adapté. Il s'agit d'un **adaptateur d'objet** : `DocumentPdf` utilise le composant par composition, sans en hériter. Le serveur web ne voit aucune différence entre un document HTML et un document PDF.

Dans le diagramme du support, les méthodes renvoient `int`. Comme aucune valeur n'est utilisée, le code les déclare `void`.

### Exécution

```
Generation d'un DocumentPdf :
  [ComposantPdf] Contenu fixe : Bon de livraison no BL-0457 : Toyota Corolla
  [ComposantPdf] Preparation de l'affichage du PDF
  [ComposantPdf] Rafraichissement du PDF : 'Bon de livraison no BL-0457 : Toyota Corolla'
  [ComposantPdf] Fin de l'affichage du PDF
  [ComposantPdf] Envoi du PDF a l'imprimante : 'Bon de livraison no BL-0457 : Toyota Corolla'
```

---

## 2. Adapter – Exemple 2 : une pile sur la liste `DList`

### Problème

La classe `Gestion` sait manipuler des piles à travers l'interface `Stack` (`push`, `pop`, `top`). On dispose d'une liste doublement chaînée `DList` (`insertTail`, `removeTail`, `getTail`…) que l'on veut utiliser comme pile **sans la modifier**.

### Solution

`DListImpStack` est l'**adaptateur** : il hérite de `DList` et implémente `Stack`. Le sommet de la pile est la queue de la liste.

| Rôle du patron | Classe |
|---|---|
| Interface (cible) | `Stack` |
| Client | `Gestion` |
| Adaptateur | `DListImpStack` |
| Adapté | `DList` (avec ses nœuds `DNode`) |

```mermaid
classDiagram
    class Stack {
        <<interface>>
        +push(o)
        +pop() Object
        +top() Object
    }
    class DList {
        +insert(pos, o)
        +remove(pos)
        +insertHead(o)
        +insertTail(o)
        +removeHead() Object
        +removeTail() Object
        +getHead() Object
        +getTail() Object
    }
    class DListImpStack {
        +push(o)
        +pop() Object
        +top() Object
    }
    class Gestion
    Gestion --> Stack
    Stack <|.. DListImpStack
    DList <|-- DListImpStack
```

| `Stack` | `DList` |
|---|---|
| `push(o)` | `insertTail(o)` |
| `pop()` | `removeTail()` |
| `top()` | `getTail()` |

C'est un **adaptateur de classe**, la solution donnée dans le support : il hérite de l'adapté. Il garde l'accès aux méthodes de `DList`, mais il ne peut adapter que cette classe précise. Un adaptateur d'objet (un attribut `DList` à la place de l'héritage) aurait masqué les opérations de liste au client.

`DList` est implémentée entièrement : nœuds `DNode` chaînés dans les deux sens, tête et queue. Pour le client, l'interface `Stack` reçoit aussi `isEmpty()`, déjà fournie par `DList`. `Gestion` s'en sert pour deux traitements : inverser une chaîne et vérifier qu'une expression est bien parenthésée.

### Exécution

```
Pile apres push A, B, C (vue comme liste) : [A <-> B <-> C]
top() = C
pop() = C, puis pop() = B
inverser("design patterns") = snrettap ngised
estBienParenthesee("{a * [b + (c - d)]}") = true
estBienParenthesee("(a + b]") = false
```

---

## 3. Composite – Exercice, question 4 : code Java du système de fichiers

### Rappel de l'énoncé

Un système de fichiers gère des dossiers. Chacun peut contenir des sous-dossiers et des fichiers, de type TXT ou PDF. Chaque élément a un **nom** et un **type** (txt, pdf ou dossier), et offre les opérations :
- `decrire` : affiche le nom et le type de l'élément ; un dossier décrit en plus tout ce qu'il contient ;
- ajouter un élément à un autre ;
- supprimer un élément d'un autre ;
- obtenir le i-ème élément d'un autre.

### Conception retenue

| Rôle du patron | Classe |
|---|---|
| Component | `ElementSysteme` (classe abstraite : `nom`, `type`, opérations communes) |
| Leaf | `Fichier`, avec `FichierTxt` et `FichierPdf` |
| Composite | `Dossier` (stocke ses fils dans une liste) |
| Client | `ClientSystemeFichiers` |

```mermaid
classDiagram
    class ElementSysteme {
        <<abstract>>
        -nom : String
        -type : TypeElement
        +decrire()
        +ajouter(e : ElementSysteme)
        +supprimer(e : ElementSysteme)
        +getElement(i : int) ElementSysteme
    }
    class Fichier {
        <<abstract>>
    }
    class FichierTxt
    class FichierPdf
    class Dossier {
        -elements : List~ElementSysteme~
        +decrire()
        +ajouter(e : ElementSysteme)
        +supprimer(e : ElementSysteme)
        +getElement(i : int) ElementSysteme
    }
    class TypeElement {
        <<enumeration>>
        TXT
        PDF
        DOSSIER
    }
    ElementSysteme <|-- Fichier
    Fichier <|-- FichierTxt
    Fichier <|-- FichierPdf
    ElementSysteme <|-- Dossier
    Dossier o--> "0..*" ElementSysteme : elements
    ElementSysteme --> TypeElement
```

Choix de conception :

- **Transparence** : `ajouter`, `supprimer` et `getElement` sont déclarées dans `ElementSysteme`, comme dans la structure du support. Le client manipule ainsi fichiers et dossiers de la même façon. Par défaut, ces opérations lèvent `UnsupportedOperationException` : un fichier ne contient rien.
- **`decrire()` récursive** : une feuille affiche son nom et son type. Un dossier fait de même, puis retransmet la requête à chacun de ses fils avec un retrait supplémentaire, ce qui fait apparaître l'arborescence.
- **Contrôles** : un dossier refuse de se contenir lui-même, directement ou par un sous-dossier, ce qui éviterait une boucle infinie dans `decrire()`. `getElement(i)` vérifie l'indice, qui commence à 0.
- Le type est une énumération `TypeElement`, fixée par chaque classe concrète : un `FichierPdf` est toujours de type pdf.

### Exécution

```
INF4067 (dossier)
    Cours (dossier)
        Support_4_Patterns_de_Structuration.pdf (pdf)
        notes.txt (txt)
    TP (dossier)
        Adapter (dossier)
            exemple1.txt (txt)
            exemple2.txt (txt)
        enonce_composite.pdf (pdf)
    lisez-moi.txt (txt)

getElement(1) de la racine : TP
ajouter() sur un fichier est refuse :
   Impossible d'ajouter un element dans Support_4_Patterns_de_Structuration.pdf : un fichier pdf ne contient pas d'autres elements
```

---

## Lancer le projet

- **Dans VS Code** : onglet *Exécuter et déboguer*, puis choisir « Tout le devoir » ou l'une des trois parties.
- **En ligne de commande** :

```bash
mvn test            # 8 tests JUnit 5
mvn compile exec:java
```
