# Système Formel Minimal du Réseau Multiplicatif : Définition des Nombres Premiers par l'Indéductibilité Multiplicative

**Auteur :** Sabri KOFFLER / Chercheur Indépendant

**Version du document :** v1.2 (12 novembre 2026)

**Discipline principale :** Mathématiques / Logique [math.LO]  

**Discipline secondaire :** SHS / Philosophie / Philosophie des mathématiques [shs.phil]

---

**Mots-clés (FR) :** Système formel, Logique axiomatique, Arithmétique de Peano, Ontologie des entiers, Indéductibilité multiplicative, Réseau multiplicatif.  
**Keywords (EN) :** Formal system, Axiomatic logic, Peano arithmetic, Multiplicative irreducibility, Multiplicative network, Prime numbers emergence.

---

## Résumé (Abstract)

Cet article propose une formalisation intemporelle de la qualification des nombres premiers au sein du système formel $\mathcal{S}_{\mu}$. En découplant la **trame relationnelle de base** — posée par la relation de succession de l'arithmétique de Peano sur le domaine $\mathbb{N}$ — de la **structure relationnelle induite par la multiplication**, nous redéfinissons les nombres premiers non pas comme des briques génératrices fondamentales, mais comme des constats d'indéductibilité au sein d'un réseau statique. En éliminant l'opération de division, le prédicat manuel de divisibilité et tout recours aux biais algorithmiques, aux règles de génération séquentielle ou à l'analyse continue, le système $\mathcal{S}_{\mu}$ pose la primauté comme l'empreinte négative et absolue des lacunes du réseau multiplicatif.

---

## 1. Introduction et Délimitation Ontologique

Depuis les *Éléments* d'Euclide, la théorie des nombres qualifie traditionnellement les nombres premiers par une propriété intrinsèque liée à la divisibilité : un entier est premier s'il n'admet aucun autre diviseur que $1$ et lui-même. Plus tard, l'avènement de l'analyse complexe (via la fonction $\zeta$ de Riemann) et de l'informatique théorique a orienté la recherche vers la prédiction des densités ou l'optimisation procédurale de cribles temporels.

Nous soutenons que cette tradition entretient deux biais fondamentaux :

* **Le biais ontologique de la création :** Le Théorème Fondamental de l'Arithmétique énonce que tout entier supérieur à $1$ se décompose de manière unique en produit de facteurs premiers. Ce constat a conduit à la métaphore récurrente selon laquelle les premiers « créent » les entiers. En réalité, l'arithmétique de Peano ne crée pas de matière numérique : elle établit les relations vraies de succession ($+1$) qui ordonnent le domaine $\mathbb{N}$. La multiplication ne fait que superposer un second réseau de relations sur ce même domaine déjà structuré.
* **Le biais procédural et temporel :** La qualification des premiers est souvent perçue à travers le filtre d'algorithmes déroulés dans le temps (boucles, instructions, filtrages). Un système formel doit s'affranchir du temps et de l'exécution pour poser une carte statique d'invariants.

L'objectif du système $\mathcal{S}_{\mu}$ est de poser la grammaire du réseau multiplicatif, définissant les nombres premiers comme les témoins irréductibles issus de l'antériorité de la structure additive sur le réseau multiplicatif.

---

## 2. Définition du Système Formel $\mathcal{S}_{\mu}$

Le système opère sur le domaine des entiers naturels $\mathbb{N}_{\ge 2}$ fournis par la structure de Peano. Il s'appuie sur deux prédicats fondamentaux et s'affranchit totalement du symbole de division ($\div$) ainsi que de l'opérateur modulo.

### Alphabet et Prédicats

- $\text{EstPremier}(x)$ : Prédicat unaire affirmant que l'entier $x$ constitue une lacune du réseau multiplicatif (non produit par des entiers strictement inférieurs) tout en imprimant sa marque sur ses propres multiples.
- $\text{MultiplesStricts}(N, x)$ : Prédicat binaire enregistrant la relation structurelle entre un entier composé $N$ (de la forme $x \cdot y$ avec $x, y \in \mathbb{N}_{\ge 2}$) et son **diviseur premier (ou diviseur racine)** $x$. Par construction du système, $N$ est un multiple strict de $x$ et $x$ est nécessairement premier.

### Axiome d'Amorce

Le système nécessite un unique point d'ancrage initial, posé comme invariant absolu :

$$\text{EstPremier}(2)$$

### Loi de Structure Multiplicative

La structure relationnelle du domaine des entiers par la multiplication est régie par l'équivalence statique suivante :

$$\forall x, y \in \mathbb{N}_{\ge 2}, \quad \text{EstPremier}(x) \iff \text{MultiplesStricts}(x \cdot y, x)$$

**Axiome de Clôture :**

$$\forall N, x \in \mathbb{N}_{\ge 2}, \quad \text{MultiplesStricts}(N, x) \implies \exists y \in \mathbb{N}_{\ge 2}, \, N = x \cdot y$$

Cette loi ne décrit pas une génération procédurale dans le temps : elle établit une **identité structurelle**. Les multiples stricts sont déjà inscrits dans le réseau. L'axiome de clôture restreint le domaine de $\text{MultiplesStricts}(N, x)$ aux seuls produits effectifs $x \cdot y$, ce qui, couplé à l'équivalence, garantit de manière nécessaire et suffisante que le second argument $x$ est strictement premier. Le multiplicateur $y$ étant toujours supérieur ou égal à $2$, l'entier $x$ lui-même n'est jamais comptabilisé parmi ses propres multiples : c'est le sens du qualificatif « stricts ».

> **Remarque ontologique :** La loi de structure ne recense pas l'intégralité des diviseurs d'un nombre, mais uniquement ses **diviseurs premiers (diviseurs racines)**. Par exemple, pour $N = 80$, le réseau enregistre uniquement $\text{MultiplesStricts}(80, 2)$ et $\text{MultiplesStricts}(80, 5)$ via les décompositions $2 \times 40$ et $5 \times 16$. Les diviseurs composés comme $4, 8, 10, 16, 20$ ou $40$ ne vérifient pas $\text{EstPremier}(x)$ et ne peuvent donc pas figurer en second argument de $\text{MultiplesStricts}$.
> 
> De même, pour $N=12=2\times2\times3$, le réseau enregistre $\text{MultiplesStricts}(12,2)$ et $\text{MultiplesStricts}(12,3)$. Le premier diviseur racine ($2$) marque le produit $2\times6=2\times(2\times3)$, tandis que le diviseur racine ($3$) marque le produit $3\times(2\times2)$.

Ainsi, chaque diviseur premier de $N$ laisse son empreinte dans le réseau, y compris lorsque sa puissance intervient plusieurs fois dans la décomposition de $N$.

### Loi d'Émergence Négative (Indéductibilité)

La primauté d'un entier quelconque $N \geq 2$ ne résulte pas d'un calcul, mais du seul constat négatif de son absence comme composé en amont :

$$\forall N \in \mathbb{N}_{\ge 2}, \quad \text{EstPremier}(N) \iff \neg \exists x \in \mathbb{N}_{\ge 2}, \big(x < N \land \text{MultiplesStricts}(N, x)\big)$$

### Extraction de la Divisibilité

Il est traditionnellement nécessaire d'introduire la notion de quotient ou de reste pour définir la divisibilité. Dans $\mathcal{S}_{\mu}$, le prédicat secondaire de divisibilité s'extrait directement du prédicat strict :

$$\forall N, x \in \mathbb{N}_{\ge 2}, \quad \text{DiviseStrict}(x, N) \iff \text{MultiplesStricts}(N, x)$$

La divisibilité n'est plus une opération arithmétique active, mais la simple relecture d'une empreinte multiplicative.

> **Divisibilité Première et Divisibilité Usuelle :** Dans $\mathcal{S}_{\mu}$, le prédicat relationnel direct $\text{MultiplesStricts}(N, x)$ n'a pas vocation à dresser le catalogue exhaustif de tous les diviseurs de $N$, mais à capturer l'empreinte de ses **diviseurs premiers**. Par conséquent, $\text{DiviseStrict}(x, N)$ ne concerne que ces diviseurs.


### Intemporalité

Contrairement au crible d'Ératosthène qui procède par élimination séquentielle au cours d'un balayage, $\mathcal{S}_{\mu}$ est un système déclaratif d'invariants. La qualification d'un entier $N$ par $\text{EstPremier}(N)$ et l'existence de la relation $\text{MultiplesStricts}$ sont constatées dans le système. Il n'y a ni pointeur d'instruction, ni mémoire vive, ni condition d'arrêt.

---


## 3. Conclusion

En ramenant la qualification des nombres premiers à leur exacte nature formelle — à savoir des constats d'indéductibilité multiplicative au sein du réseau multiplicatif —, le système $\mathcal{S}_{\mu}$ propose une qualification qui ne nécessite pas de surcharger l'arithmétique pure avec de l'analyse continue ou des structures algorithmiques complexes pour comprendre la primauté.

Tout comme Peano a posé la grammaire relationnelle minimale de l'ordre additif via le successeur en 1889, $\mathcal{S}_{\mu}$ pose la grammaire relationnelle du réseau multiplicatif. Les nombres premiers ne sont ni des entités mystérieuses ni des briques créatrices : ils sont simplement la trace structurelle des éléments de la trame de Peano que le réseau multiplicatif ne relie à aucun antécédent.

---
