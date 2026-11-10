# Système Formel Minimal du Réseau Multiplicatif : Définition des Nombres Premiers par l'Indéductibilité Générative

**Auteur :** Sabri KOFFLER / Chercheur Indépendant

**Version du document :** v1.1 (10 novembre 2026)

**Discipline principale :** Mathématiques / Logique [math.LO]  

**Discipline secondaire :** SHS / Philosophie / Philosophie des mathématiques [shs.phil]

---

**Mots-clés (FR) :** Système formel, Logique axiomatique, Arithmétique de Peano, Ontologie des entiers, Indéductibilité générative, Réseau multiplicatif.  
**Keywords (EN) :** Formal system, Axiomatic logic, Peano arithmetic, Generative deductibility, Multiplicative network, Prime numbers emergence.

---

## Résumé (Abstract)

Cet article propose une formalisation minimale et intemporelle de la qualification des nombres premiers au sein du système formel $\mathcal{S}_{\mu}$. En découplant la création de la matière entière — assurée par l'opérateur successeur de l'arithmétique de Peano — de la reconstruction relationnelle effectuée par la multiplication, nous redéfinissons les nombres premiers non pas comme des briques génératrices fondamentales, mais comme des constats d'indéductibilité générative. En éliminant l'opération de division, le prédicat manuel de divisibilité et tout recours aux biais algorithmiques ou à l'analyse continue, le système $\mathcal{S}_{\mu}$ pose la primauté comme l'empreinte négative et absolue des échecs du réseau multiplicatif.

---

## 1. Introduction et Délimitation Ontologique

Depuis les *Éléments* d'Euclide, la théorie des nombres qualifie traditionnellement les nombres premiers par une propriété intrinsèque liée à la divisibilité : un entier est premier s'il n'admet aucun autre diviseur que $1$ et lui-même. Plus tard, l'avènement de l'analyse complexe (via la fonction $\zeta$ de Riemann) et de l'informatique théorique a orienté la recherche vers la prédiction des densités ou l'optimisation procédurale de cribles temporels.

Nous soutenons que cette tradition entretient deux biais fondamentaux :

* **Le biais ontologique de la création :** Le Théorème Fondamental de l'Arithmétique énonce que tout entier supérieur à $1$ se décompose de manière unique en produit de facteurs premiers. Ce constat a conduit à la métaphore récurrente selon laquelle les premiers « créent » les entiers. En réalité, la droite des entiers naturels est intégralement générée par l'opérateur successeur de Peano ($+1$). La multiplication ne fait que tenter de récréer ou de recombiner une matière brute déjà existante.
* **Le biais procédural et temporel :** La qualification des premiers est souvent perçue à travers le filtre d'algorithmes déroulés dans le temps (boucles, instructions, filtrages). Un système formel minimal doit s'affranchir du temps et de l'exécution pour poser une carte statique d'invariants.

L'objectif du système $\mathcal{S}_{\mu}$ est de poser la grammaire minimale du réseau multiplicatif, définissant les nombres premiers comme les témoins incréés issus de l'antériorité de l'addition sur la multiplication.

---

## 2. Définition du Système Formel $\mathcal{S}_{\mu}$

Le système opère sur le domaine des entiers naturels $\mathbb{N}_{\ge 2}$ fournis par la structure de Peano. Il s'appuie sur deux prédicats fondamentaux et s'affranchit totalement du symbole de division ($\div$) ainsi que de l'opérateur modulo.

### Alphabet et Prédicats

* $\text{EstPremier}(x)$ : Prédicat unaire affirmant que l'entier $x$ n'a pas été produit par le réseau multiplicatif.
* $\text{MultiplesStricts}(N, x)$ : Prédicat binaire enregistrant que l'entier $N$ est un composé fabriqué par le réseau, tout en conservant la mémoire de son **diviseur premier (ou diviseur racine)** $x$. Il contient l'intégralité des multiples possibles, mais x est uniquement premier.


### Axiome d'Amorce

Le système nécessite un unique point d'injection initial, posé comme invariant absolu :


$$\text{EstPremier}(2)$$

### Règle de Génération Multiplicative

La dynamique de reconstruction de la matière entière par la multiplication est régie par la règle suivante :


$$\forall x, y \in \mathbb{N}_{\ge 2}, \quad \text{EstPremier}(x)  \implies \text{MultiplesStricts}(x \cdot y, x)$$

Cette règle signifie que dès qu'un élément est reconnu comme premier, il projette son action multiplicative sur l'ensemble de la droite des entiers, marquant chaque produit $x \cdot y$ de l'empreinte de son générateur $x$. Le multiplicateur étant toujours supérieur ou égal à 2, le générateur lui-même n'est jamais comptabilisé parmi ses multiples : c'est le sens du qualificatif « stricts ».

> **Remarque ontologique :** La règle de génération ne recense pas l'intégralité des diviseurs d'un nombre, mais uniquement ses **diviseurs premiers (diviseurs racines)**. Par exemple, pour $N = 80$, la règle enregistre uniquement $\text{MultiplesStricts}(80, 2)$ et $\text{MultiplesStricts}(80, 5)$ via les décompositions $2 \times 40$ et $5 \times 16$. Les diviseurs composés comme $4, 8, 10, 16, 20$ ou $40$ ne sont pas générés comme émetteurs originaux.
> 
>De même, pour $N=12=2\times2\times3$, le réseau enregistre $\text{MultiplesStricts}(12,2)$ et $\text{MultiplesStricts}(12,3)$. Le premier générateur (2) marque le produit $2\times6=2\times(2\times3)$, tandis que le générateur (3) marque le produit $3\times(2\times2)$.

Ainsi, chaque diviseur premier de N laisse son empreinte dans le réseau, y compris lorsque sa puissance intervient plusieurs fois dans la décomposition de (N).

### Loi d'Émergence Négative (Indéductibilité Générative)

La primauté d'un entier quelconque $N \geq 2$ ne résulte pas d'un calcul, mais du constat négatif de son absence dans le registre des composés :


$$\forall N \in \mathbb{N}_{\ge 2}, \quad \text{EstPremier}(N) \iff \neg \exists x \in \mathbb{N}_{\ge 2}, ( x < N \land \text{MultiplesStricts}(N, x))$$

---


## 3. Propriétés et Structure Métamathématique

Le système $\mathcal{S}_{\mu}$ possède plusieurs propriétés formelles remarquables qui garantissent sa minimalité et sa consistance.

### Extraction de la Divisibilité

Il est traditionnellement nécessaire d'introduire la notion de quotient ou de reste pour définir la divisibilité. Dans $\mathcal{S}_{\mu}$, le prédicat secondaire de divisibilité s'extrait directement du prédicat strict :

$$\text{DiviseStrict}(x, N) \iff \text{MultiplesStricts}(N, x)$$

La divisibilité n'est plus une opération arithmétique active, mais la simple relecture d'une empreinte génératrice.

> **Divisibilité Première et Divisibilité Usuelle :** Dans $\mathcal{S}_{\mu}$, le prédicat relationnel direct $\text{MultiplesStricts}(N, x)$ n'a pas vocation à dresser le catalogue exhaustif de tous les diviseurs de $N$, mais à capturer l'empreinte de ses **diviseurs premiers**. Par conséquent, $\text{DiviseStrict}(x, N)$ ne concerne que ces diviseurs.


### Intemporalité

Contrairement au crible d'Ératosthène qui procède par élimination séquentielle au cours d'un balayage, $\mathcal{S}_{\mu}$ est un système déclaratif d'invariants. La qualification d'un entier $N$ par $\text{EstPremier}(N)$ et l'existence de la relation $\text{MultiplesStricts}$ sont constatés dans le système. Il n'y a ni pointeur d'instruction, ni mémoire vive, ni condition d'arrêt.

---


## 4. Conclusion

En ramenant la qualification des nombres premiers à leur exacte nature formelle — à savoir des constats d'indéductibilité générative au sein du réseau multiplicatif —, le système $\mathcal{S}_{\mu}$ démontre qu'il est inutile de surcharger l'arithmétique pure avec de l'analyse continue ou des structures algorithmiques complexes pour comprendre la primauté.

Tout comme Peano a posé la grammaire minimale du continu additif via l'opérateur successeur en 1889, $\mathcal{S}_{\mu}$ pose la grammaire minimale du réseau multiplicatif. Les nombres premiers ne sont ni des entités mystérieuses ni des briques créatrices : ils sont simplement la trace fossile des entiers natifs de l'addition que la multiplication n'a pas pu récréer.

---
