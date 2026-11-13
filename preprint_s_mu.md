# Système Formel du Réseau Multiplicatif : Définition des Nombres Premiers par l'Indéductibilité Multiplicative

**Auteur :** Sabri KOFFLER / Chercheur Indépendant

**Version du document :** v1.4

**Discipline principale :** Mathématiques / Logique [math.LO]

**Discipline secondaire :** SHS / Philosophie / Philosophie des mathématiques [shs.phil]

**Mots-clés (FR) :** Système formel relationnel, Logique axiomatique, Arithmétique de Peano, Ontologie des entiers, Indéductibilité multiplicative, Réseau multiplicatif, Décomposition racinaire.

**Keywords (EN) :** Relational formal system, Axiomatic logic, Peano arithmetic, Multiplicative irreducibility, Multiplicative network, Prime numbers emergence, Root decomposition.

## Résumé (Abstract)

Cet article propose une formalisation déclarative et intemporelle de la qualification des nombres premiers au sein du système formel $\mathcal{S}_{\mu}$. En découplant la trame relationnelle de base posée par la relation de succession de l'arithmétique de Peano sur le domaine $\mathbb{N}_{\ge 2}$ de la structure relationnelle induite par la multiplication, nous redéfinissons les nombres premiers non pas comme les briques génératrices primitives à partir desquelles les entiers seraient construits, mais comme des constats d'indéductibilité au sein d'un réseau statique et plat. Le système $\mathcal{S}_{\mu}$ pose la primauté par un jeu épuré d'axiomes comme l'empreinte négative et absolue des lacunes du réseau multiplicatif. L'architecture du prédicat relationnel `MultiplesStricts` établit directement une décomposition canonique racinaire plate en un seul niveau, constituant la signature structurelle autonome de chaque entier dans le réseau.

## 1. Introduction et Délimitation Ontologique

Depuis les *Éléments* d'Euclide, la théorie des nombres qualifie traditionnellement les nombres premiers par une propriété intrinsèque liée à la divisibilité : un entier est premier s'il n'admet aucun autre diviseur que $1$ et lui-même. Plus tard, l'avènement de l'analyse complexe (via la fonction $\zeta$ de Riemann) et de l'informatique théorique a orienté la recherche vers la prédiction des densités ou l'optimisation procédurale de cribles temporels.

Plutôt que d'y voir des limites, nous proposons une **description complémentaire** articulée autour de deux axes essentiels de la conceptualisation arithmétique :

* **La perspective ontologique de la composition :** Le Théorème Fondamental de l'Arithmétique énonce que tout entier supérieur à $1$ se décompose de manière unique en produit de facteurs premiers. Si la tradition mathématique qualifie volontiers les nombres premiers de « briques fondamentales » génératrices des entiers, il convient de rappeler que l'arithmétique de Peano établit d'abord les relations vraies de succession ($+1$) qui ordonnent le domaine $\mathbb{N}$. La multiplication ne fait alors que superposer un second réseau de relations sur ce même domaine déjà structuré.
* **La perspective structurelle et intemporelle :** Si la qualification des premiers est traditionnellement abordée à travers le filtre d'algorithmes déroulés dans le temps (boucles, instructions, filtrages), un système formel gagne à s'affranchir du temps et de l'exécution pour poser une carte statique d'invariants.

L'objectif du système $\mathcal{S}_{\mu}$ est de poser la grammaire relationnelle du réseau multiplicatif, définissant les nombres premiers comme les témoins irréductibles issus de l'antériorité de la structure additive sur le réseau multiplicatif, et d'en extraire l'empreinte multiplicative exacte des entiers composés.

---

## 2. Définition du Système Formel $\mathcal{S}_{\mu}$

Le système opère sur le domaine des entiers naturels $\mathbb{N}_{\ge 2}$ fournis par la structure de Peano. Il s'appuie sur deux prédicats fondamentaux et un jeu épuré d'axiomes, s'affranchissant totalement du symbole de division ($\div$), de l'opérateur modulo, de toute comparaison d'ordre explicite et de tout axiome d'amorce.

### Alphabet et Prédicats

* $\text{EstPremier}(x)$ : Prédicat unaire affirmant que l'entier $x$ constitue une lacune du réseau multiplicatif (non produit au sein du réseau) tout en imprimant sa marque sur ses propres multiples.
* $\text{MultiplesStricts}(N, x)$ : Prédicat binaire enregistrant la relation structurelle entre un entier composé $N$ (de la forme $x \cdot y$ avec $x, y \in \mathbb{N}_{\ge 2}$) et son **diviseur premier (ou diviseur racine)** $x$. Par construction du système, $N$ est un multiple strict de $x$ et $x$ est nécessairement premier.

### Loi de Structure Multiplicative

La structure relationnelle du domaine des entiers par la multiplication est régie par l'équivalence statique suivante :


$$\forall x \in \mathbb{N}_{\ge 2}, \quad \text{EstPremier}(x) \iff \forall y \in \mathbb{N}_{\ge 2}, \, \text{MultiplesStricts}(x \cdot y, x)$$

**Axiome de Clôture :**

$$\forall N, x \in \mathbb{N}_{\ge 2}, \quad \text{MultiplesStricts}(N, x) \implies \left(\text{EstPremier}(x) \land \exists y \in \mathbb{N}_{\ge 2}, \, N = x \cdot y\right)$$

Cette loi ne décrit pas une génération procédurale dans le temps : elle établit une **identité structurelle**. Les multiples stricts sont déjà inscrits dans le réseau. L'axiome de clôture restreint le domaine de $\text{MultiplesStricts}(N, x)$ aux seuls produits effectifs $x \cdot y$, ce qui, couplé à l'équivalence, garantit de manière nécessaire et suffisante que le second argument $x$ est strictement premier.

**Bien que les prédicats $\text{EstPremier}$ et $\text{MultiplesStricts}$ soient définis conjointement, le graphe multiplicatif ne comporte aucune boucle : pour tout $x, y \in \mathbb{N}_{\geq 2}$, on a $x < x \cdot y$** *(remarque méta-théorique, extérieure au langage du système, dont les axiomes n'utilisent aucune relation d'ordre)*. Le multiplicateur $y$ étant toujours supérieur ou égal à $2$, l'entier $x$ lui-même n'est jamais comptabilisé parmi ses propres multiples. C'est précisément le sens du qualificatif « stricts ».

> **Remarque ontologique :** La loi de structure ne recense pas l'intégralité des diviseurs d'un nombre, mais uniquement ses **diviseurs premiers (diviseurs racines)**. Par exemple, pour $N = 80$, le réseau enregistre uniquement $\text{MultiplesStricts}(80, 2)$ et $\text{MultiplesStricts}(80, 5)$ via les décompositions $2 \times 40$ et $5 \times 16$. Les diviseurs composés comme $4, 8, 10, 16, 20$ ou $40$ ne vérifient pas $\text{EstPremier}(x)$ et ne peuvent donc pas figurer en second argument de $\text{MultiplesStricts}$.
> De même, pour $N = 12 = 2 \times 2 \times 3$, le réseau enregistre $\text{MultiplesStricts}(12, 2)$ et $\text{MultiplesStricts}(12, 3)$. Le premier diviseur racine ($2$) marque le produit $2 \times 6 = 2 \times (2 \times 3)$, tandis que le diviseur racine ($3$) marque le produit $3 \times (2 \times 2)$.

### Loi d'Émergence Négative (Indéductibilité)

La primauté d'un entier quelconque $N \ge 2$ résulte du constat négatif de l'absence de tout antécédent multiplicatif :

$$\forall N \in \mathbb{N}_{\ge 2}, \quad \text{EstPremier}(N) \iff \neg \exists x \in \mathbb{N}_{\ge 2}, \, \text{MultiplesStricts}(N, x)$$

Par cette seule loi couplée à l'axiome de clôture, aucun point d'ancrage initial n'a besoin d'être postulé : l'entier $2$ ne pouvant s'écrire comme produit $x \cdot y$ avec $x, y \in \mathbb{N}_{\ge 2}$, il n'admet aucun $x$ tel que $\text{MultiplesStricts}(2, x)$, ce qui entraîne immédiatement $\text{EstPremier}(2)$ comme amorce du système.

## 3. Conséquences Structurelles : Décomposition Racinaire et Écriture Condensée
 
L'architecture de $\mathcal{S}_{\mu}$ ne se limite pas à qualifier les nombres premiers : l'ensemble des liens `MultiplesStricts(N, x)` associés à un entier composé $N$ constitue en lui-même sa décomposition canonique racinaire, locale et plate en un seul niveau, sans jamais quitter le domaine $\mathbb{N}_{\ge 2}$.
 
### Théorème (Clôture des racines)
Soit $N$ un entier composé. Les racines de $N$ (les $x$ tels que `MultiplesStricts(N, x)`) sont exactement les diviseurs premiers de $N$. Autrement dit, tout nombre premier qui divise $N$ est une racine de $N$, et il n'y en a pas d'autres.
 
*Preuve :*
* Soit $p$ un nombre premier qui divise $N$. On écrit $N = p \cdot y$.
* $y \neq 1$, car $N$ est composé (donc $N \neq p$). De plus $y \neq 0$. Par conséquent, $y \ge 2$.
* Par la loi de structure, $\text{EstPremier}(p)$ donne $\text{MultiplesStricts}(p \cdot y, p)$, c'est-à-dire $\text{MultiplesStricts}(N, p)$. Donc $p$ est une racine.
* Réciproquement, par l'axiome de clôture, toute racine est nécessairement première et divise $N$. $\blacksquare$
 
### Décomposition Racinaire et Écriture Condensée
Pour tout entier composé $N \in \mathbb{N}_{\ge 2}$, en notant $\{d_1, d_2, \dots, d_n\} = \{x \in \mathbb{N}_{\ge 2} \mid \text{MultiplesStricts}(N, x)\}$ l'ensemble fini des empreintes premières associées à $N$ dans le réseau :
* soit $N$ s'identifie directement au produit de ses racines distinctes : 
  $$N = d_1 \cdot d_2 \cdot \dots \cdot d_n$$
* soit il existe un unique entier $r \in \mathbb{N}_{\ge 2}$ tel que : 
  $$N = d_1 \cdot d_2 \cdot \dots \cdot d_n \cdot r$$
 
Dans ce second cas, le résidu $r$ ne fait intervenir aucun nouveau diviseur premier exogène : $N$ n'a strictement **que** les $d_i$ comme diviseurs premiers. Le réseau épuise la totalité des familles premières qui constituent $N$ dans ses racines, le résidu se composant exclusivement des mêmes diviseurs premiers sous forme d'excédent quantitatif.
 
### Exemples structurels :
* Pour $N = 80$, le réseau enregistre uniquement les racines $2$ et $5$, avec le résidu $8$ ($80 = 2 \cdot 5 \cdot 8$). D'après le théorème de clôture, si un nombre premier divisait le résidu $8$, il diviserait $80$ et serait déjà une racine. Comme $8$ ne contient que des $2$, il n'apporte aucun diviseur premier inédit.
* Pour $N = 12$, le réseau enregistre les racines $2$ et $3$ ($12 = 2 \cdot 3 \cdot 2$).
* Pour $N = 30$, le réseau enregistre $2$, $3$ et $5$, fixant l'écriture racinaire pure $30 = 2 \cdot 3 \cdot 5$ (aucun résidu).
 
---

## 4. Intemporalité et Conclusion
 
Contrairement au crible d'Ératosthène qui procède par élimination séquentielle au cours d'un balayage, $\mathcal{S}_{\mu}$ est un système déclaratif d'invariants. La qualification d'un entier $N$ par `EstPremier(N)` et l'existence de la relation `MultiplesStricts` sont constatées dans le système sans axiome d'amorce ni relation d'ordre auxiliaire. 
 
Cette architecture tente d'éclairer d'un jour simple la complexité apparente de la suite des nombres premiers. Dans $\mathcal{S}_{\mu}$, le réseau multiplicatif est strictement plat : chaque lacune $x$ projette directement l'ensemble de ses multiples $x \cdot y$ sur la trame additive. Ce qui rend la distribution des nombres premiers irrégulière en apparence n'est pas un empilement de couches, mais la simple superposition de ces marquages multiplicatifs réguliers sur la progression additive ($+1$).
 
Tout comme Peano a posé la grammaire relationnelle de l'ordre additif via le successeur en 1889, $\mathcal{S}_{\mu}$ pose la grammaire relationnelle du réseau multiplicatif. Les nombres premiers ne sont ni des entités mystérieuses ni de pures briques constitutives : ils sont simplement les éléments révélés par l'addition que le réseau multiplicatif ne relie à aucun antécédent, et les points d'ancrage à partir desquels tout entier composé déploie sa généalogie multiplicative.