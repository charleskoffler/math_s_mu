# Le Système Formel $\mathcal{S}_{\mu}$ du Réseau Multiplicatif : Définition des Nombres Premiers par l'Indéductibilité Multiplicative

**Auteur :** Sabri KOFFLER / Chercheur Indépendant

**Version du document :** v3.0

* **Discipline principale :** Metamathematics

* **Discipline secondaire :** Logic in Computer Science

**Mots-clés :** Relational formal system, Stratified arithmetic, Exact division-free arithmetic, Declarative logic, Static typing, Abstract interpretation, Structural invariants, Morphological arithmetic, $\mathcal{S}_\mu$, Multiplicative irreducibility, Root decomposition, First-order logic, Skolem arithmetic

## Résumé (Abstract)

Cet article présente $\mathcal{S}_{\mu}$, un système formel déclaratif et un format de représentation canonique des entiers conçus en logique informatique pour l'arithmétique exacte. Plutôt que de traiter la multiplication comme une procédure calculatoire produisant un scalaire opaque, $\mathcal{S}_{\mu}$ la pose comme une relation primitive statique sur le domaine $\mathbb{N}_{\ge 2}$. Sur ce socle relationnel, tout multiple strict s'inscrit directement via la relation générative $N = x \cdot y$ ($x, y \in \mathbb{N}_{\ge 2}$, où $x$ est une racine et $y$ son co-facteur), tandis que les nombres premiers émergent négativement comme les sources irréductibles n'admettant aucune production multiplicative dans ce domaine. S'affranchissant de la division euclidienne et de toute élimination destructrice, le prédicat binaire $\text{MultiplesStricts}$ définit une fonction totale d'abstraction $\text{Racines} : \mathbb{N}_{\ge 2} \to \mathcal{P}_{\text{fini}}(\mathbb{N}_{\ge 2})$ qui projette chaque entier $N$ vers une signature ensembliste finie et unique $\text{Racines}(N) = \{d_1, \dots, d_n\}$ — vide ($\emptyset$) si et seulement si $N$ est premier. Par extraction itérée des repères sans facteur carré sur les surplus composés jusqu'à un résidu non composé ($s = 1$ ou $s$ premier), cette signature fonde le **Théorème de Stratification Multiplicative**, garantissant à tout entier $N \ge 2$ une représentation canonique unique en strates emboîtées $N = R_1^{k_1} \cdot R_2^{k_2} \cdots R_m^{k_m} \cdot s$ ($R_{i+1} \mid R_i$). Ce cadre fournit une grammaire d'invariants structurels directement exploitable pour la programmation déclarative, le typage statique, la représentation mémoire compacte des entiers et l'appréhension cognitive des ordres de grandeur. Ces principes sont concrétisés dans une architecture logicielle de référence en Java/Clprolf (`SmuEngine`), qui incarne les strates canoniques en mémoire pour exécuter une arithmétique rationnelle exacte — incluant PGCD, PPCM et puissances dépassant les limites des représentations positionnelles — sans division euclidienne ni débordement intermédiaire.

---

## 1. Introduction et Délimitation Ontologique

Depuis les *Éléments* d'Euclide, la théorie des nombres qualifie traditionnellement les nombres premiers par une propriété intrinsèque liée à la divisibilité : un entier est premier s'il n'admet aucun autre diviseur que $1$ et lui-même. Plus tard, l'avènement de l'analyse complexe (via la fonction $\zeta$ de Riemann) et de l'informatique théorique a orienté la recherche vers la prédiction des densités ou l'optimisation procédurale de cribles temporels.

Plutôt que d'y voir des limites, nous proposons une **description complémentaire** articulée autour de deux axes essentiels de la conceptualisation arithmétique :

* **L'antériorité de la multiplication :** Le Théorème Fondamental de l'Arithmétique énonce que tout entier supérieur à $1$ se décompose de manière unique en produit de facteurs premiers. Si la tradition mathématique qualifie volontiers les nombres premiers de « briques fondamentales » génératrices des entiers, l'arithmétique usuelle établit au préalable les **fonctions** de succession ($+1$) et de multiplication ($\cdot$) sur le domaine $\mathbb{N}$. Le système $\mathcal{S}_{\mu}$ prend explicitement pour socle cette multiplication déjà donnée : un multiple étant par définition un produit issu de la multiplication, un nombre premier s'y définit simplement comme un entier qui n'est pas produit par la multiplication sur $\mathbb{N}_{\ge 2}$.

* **Une perspective structurelle, intemporelle et sans division :** Si la qualification des premiers est traditionnellement abordée à travers des algorithmes déroulés dans le temps (boucles, instructions, filtrages par division ou élimination), un système formel gagne à s'affranchir du temps, de la division et de l'exécution pour poser une carte statique d'invariants.

L'objectif du système $\mathcal{S}_{\mu}$ est de poser la grammaire relationnelle du réseau multiplicatif à partir de l'antériorité de la multiplication, en définissant un nombre premier comme un entier qui n'est pas un multiple strict, et d'en déduire simultanément l'empreinte multiplicative exacte des entiers composés sous la forme d'une fonction finie bien définie.

> L'objectif de $\mathcal{S}_\mu$ n'est pas de remettre en cause la validité des définitions arithmétiques classiques, auxquelles il demeure pleinement compatible en extension, mais de proposer une **perspective structurelle complémentaire**. Là où l'approche traditionnelle privilégie la décomposition quantitative, le présent formalisme cherche à associer à chaque entier une **signature multiplicative unique et sans redondance** : un ensemble pur de racines génératrices ($\text{Racines}(N)$), dont chaque élément $x$ demeure indissociable de son **co-facteur** $y \in \mathbb{N}_{\ge 2}$ dans la relation générative $N = x \cdot y$, tout en isolant par l'ensemble vide ($\emptyset$) les entiers premiers qui constituent les sources irréductibles du domaine. Sans prétendre supplanter les outils classiques dans leurs usages habituels, cette réorganisation des primitives offre un cadre déclaratif plus direct dès lors qu'il s'agit d'identifier, de classer ou de relier les entiers selon leur structure générative plutôt que selon leur seule décomposition multiplicative.

## 2. Positionnement et État de l'Art

Le système $\mathcal{S}_{\mu}$ se situe à l'intersection de la logique mathématique, de l'algèbre structurelle et de l'informatique fondamentale, en mobilisant la formalisation logique comme un outil de modélisation et d'extraction d'invariants plutôt que comme une fin calculatoire. Son approche s'inscrit dans la continuité de plusieurs traditions établies tout en opérant un déplacement de perspective précis :

* **Arithmétique purement multiplicative, arithmétique de Skolem et algèbre des demi-groupes :** En logique mathématique, l'étude du premier ordre des entiers naturels munis de la seule multiplication (sans addition) remonte à l'arithmétique de Skolem (1930), célèbre pour sa décidabilité par élimination des quantificateurs. Pour atteindre cette décidabilité sur $\mathbb{N}$ ou $\mathbb{N}_{\ge 1}$ (où l'élément neutre $1$ reste indispensable pour définir les nombres premiers), Skolem décompose chaque entier en un vecteur infini d'exposants $(e_1, e_2, e_3, \dots)$ afin de ramener la multiplication à une addition vectorielle. Sur le plan algébrique, $(\mathbb{N}_{\ge 2}, \cdot)$ forme par ailleurs un demi-groupe commutatif libre dont les nombres premiers constituent les éléments irréductibles. Plutôt que d'éclater les entiers en vecteurs d'exposants pour des besoins de démonstration automatique, ou d'extraire *a posteriori* le support premier ($\text{supp}$) et le radical ($\text{rad}$) par division, $\mathcal{S}_{\mu}$ privilégie la **représentation structurelle et l'abstraction** : en restreignant le domaine à $\mathbb{N}_{\ge 2}$ (excluant $0$ et $1$ comme bornes singulières), il élimine les multiplicités au premier niveau pour projeter chaque entier vers une signature ensembliste plate et finie $\text{Racines}(N) = \text{supp}(N) \setminus \{N\}$, isole l'excédent quantitatif dans un résidu global $r$, et unifie l'ensemble des sources irréductibles au sein de la classe vide $\emptyset$.

* **Algorithmique des cribles et représentation des données :** En théorie algorithmique des nombres, les méthodes classiques de génération et de filtrage — du crible d'Ératosthène à ses variantes modernes segmentées ou d'Atkin — adoptent un paradigme impératif et séquentiel : elles optimisent le temps de calcul en éliminant destructivement les multiples au fil de l'exécution, effaçant la trace des facteurs multiples d'un même composé. À l'inverse, $\mathcal{S}_{\mu}$ privilégie une représentation déclarative, intemporelle et conservative : le prédicat $\text{MultiplesStricts}$ mémorise simultanément tous les arcs génératifs directs, tandis que l'écriture $(\text{Racines}(N), \text{résidu})$ substitue à l'opacité du codage positionnel en base $b$ une structure de données hybride qui expose immédiatement la texture multiplicative de l'entier.

* **Programmation déclarative, typage statique et interprétation abstraite :** En génie logiciel et en vérification formelle, le cadre proposé rejoint directement les principes de la programmation logique (telle que Datalog) et de l'interprétation abstraite (Cousot & Cousot, 1977). Exprimer le réseau arithmétique sans division ni opérateur modulo permet d'envisager une résolution par propagation de contraintes purement relationnelles. Par ailleurs, la fonction $\text{Racines} : \mathbb{N}_{\ge 2} \to \mathcal{P}_{\text{fini}}(\mathbb{N}_{\ge 2})$ opère exactement comme une fonction d'abstraction projetant des valeurs numériques concrètes vers un domaine abstrait d'invariants finis : sur les entiers composés, la multiplication concrète se traduit directement par l'union ensembliste des signatures ($\text{Racines}(A \cdot B) = \text{Racines}(A) \cup \text{Racines}(B)$), offrant un mécanisme naturel de typage multiplicatif vérifiable statiquement.

Ce positionnement permet ainsi d'articuler la rigueur d'une caractérisation relationnelle des nombres premiers avec les besoins pragmatiques de l'informatique : disposer d'une grammaire déclarative, sans division, capable de représenter, classer et manipuler les entiers par leurs invariants structurels.

## 3. Définition du Système Formel $\mathcal{S}_{\mu}$

Le système opère sur le domaine des entiers naturels $\mathbb{N}_{\ge 2}$ et considère la multiplication usuelle comme une relation primitive déjà donnée sur ce domaine. Il repose sur deux prédicats fondamentaux et un jeu épuré d'axiomes, sans recourir au symbole de division ($\div$), à l'opérateur modulo, à une relation d'ordre explicite pour les axiomes, ni à un axiome d'amorce. Le domaine sous-jacent demeure toutefois l'ensemble ordonné des entiers naturels, restreint ici au sous-ensemble $\mathbb{N}_{\ge 2}$.

### Alphabet et Prédicats

* $\text{EstPremier}(x)$ : Prédicat unaire affirmant que l'entier $x$ n'est pas un multiple strict (il n'est produit par aucune multiplication $a \cdot b$ avec $a, b \in \mathbb{N}_{\ge 2}$), tout en projetant sa marque sur l'ensemble de ses propres multiples stricts.

* $\text{MultiplesStricts}(N, x)$ : Prédicat binaire enregistrant la relation structurelle directe entre un entier composé $N$ — produit par la multiplication sous la forme $N = x \cdot y$ avec $x, y \in \mathbb{N}_{\ge 2}$ — et sa **racine** $x$, via son **co-facteur** $y$. Par construction du système, $N$ est un multiple strict de $x$ et $x$ est nécessairement premier.

### Axiomes de Structure Multiplicative

La structure relationnelle du domaine des entiers par la multiplication est régie par l'équivalence statique suivante :

$$
\forall x \in \mathbb{N}_{\ge 2}, \quad \text{EstPremier}(x) \iff \forall y \in \mathbb{N}_{\ge 2}, \, \text{MultiplesStricts}(x \cdot y, x)
$$

**Axiome de Clôture :**

$$
\forall N, x \in \mathbb{N}_{\ge 2}, \quad \text{MultiplesStricts}(N, x) \implies \left(\text{EstPremier}(x) \land \exists y \in \mathbb{N}_{\ge 2}, \, N = x \cdot y\right)
$$

L'axiome de structure multiplicative ne décrit pas une génération procédurale dans le temps : il établit une **identité structurelle** sur le réseau achevé. Les multiples stricts sont inscrits simultanément dans le réseau à partir de la relation de multiplication $N = x \cdot y$. L'axiome de clôture restreint le domaine de $\text{MultiplesStricts}(N, x)$ aux seuls produits effectifs $x \cdot y$, garantissant que le second argument $x$ est strictement premier et qu'il existe un **co-facteur** $y \in \mathbb{N}_{\ge 2}$ réalisant le produit.

**Bien que les prédicats** $\text{EstPremier}$ **et** $\text{MultiplesStricts}$ **soient définis conjointement, le graphe multiplicatif ne comporte aucune boucle : pour tout** $x, y \in \mathbb{N}_{\geq 2}$**, on a** $x < x \cdot y$ *(remarque méta-théorique, extérieure au langage du système, dont les axiomes n'utilisent aucune relation d'ordre)*. Le co-facteur $y$ étant toujours supérieur ou égal à $2$, l'entier $x$ lui-même n'est jamais comptabilisé parmi ses propres multiples. C'est précisément le sens du qualificatif « stricts ».

> **Définition de la fonction** $\text{Racines}$ **et distinction avec la factorisation répétée :** Alors que la notion classique de *multiple* désigne une relation ouverte et infinie (un premier comme $5$ engendre une infinité de multiples $10, 15, 20, \dots$), la projection inverse établit une **véritable fonction mathématique** bien définie qui retourne un ensemble fini :
>
> $$
> \text{Racines} : \mathbb{N}_{\ge 2} \longrightarrow \mathcal{P}_{\text{fini}}(\mathbb{N}_{\ge 2})
> $$
>
> $$
> \text{Racines}(N) = \{x \in \mathbb{N}_{\ge 2} \mid \text{MultiplesStricts}(N, x)\} = \{d_1, d_2, \dots, d_n\}
> $$
>
> À la différence d'une simple relation descriptive ou d'une décomposition multiplicative avec exposants, $\text{Racines}$ possède les propriétés caractéristiques d'une application ensembliste totale et bien définie :
>
> * **Unicité et finitude de l'image :** À chaque entier donné $N \in \mathbb{N}_{\ge 2}$, la fonction associe un et un seul sous-ensemble fini $\text{Racines}(N)$, chaque racine $x \in \text{Racines}(N)$ étant associée à son **co-facteur** $y \in \mathbb{N}_{\ge 2}$ tel que $N = x \cdot y$.
>
> * **Distinction entre racine ensembliste et facteur premier répété :** Être une racine de $N$ ne signifie pas compter la multiplicité des facteurs dans un produit. Par exemple, dans la factorisation arithmétique classique $50 = 2 \cdot 5 \cdot 5$, le facteur premier $5$ apparaît **deux fois**. Dans $\mathcal{S}_{\mu}$, être une racine de $50$ signifie simplement vérifier l'existence d'un produit direct $50 = x \cdot y$ avec $x$ premier et un co-facteur $y \ge 2$ : puisque $50 = 2 \cdot 25$ (co-facteur $25$) et $50 = 5 \cdot 10$ (co-facteur $10$), la fonction retourne l'ensemble sans répétition $\text{Racines}(50) = \{2, 5\}$ (de même, pour $12 = 2 \cdot 2 \cdot 3$, $\text{Racines}(12) = \{2, 3\}$).
>
> * **Partition complète des entiers par cardinalité :**
>
>   * **Un nombre premier a pour image l'ensemble vide (**$n = 0$**) :** Point de départ irréductible dans le réseau, il ne reçoit aucun lien ($\text{Racines}(p) = \emptyset$, par exemple $\text{Racines}(7) = \emptyset$), mais il *est* racine de chacun de ses multiples stricts.
>
>   * **Un entier composé a pour image un ensemble fini non vide (**$n \ge 1$**) :** Ainsi, $\text{Racines}(6) = \{2, 3\}$ (deux racines), $\text{Racines}(30) = \{2, 3, 5\}$ (trois racines, de sorte que $5$ est l'une des racines de $30$), et une puissance de premier comme $8$ ou $9$ possède un singleton pour image (respectivement $\text{Racines}(8) = \{2\}$ et $\text{Racines}(9) = \{3\}$).
>
> *Note sur le statut logique de* $\text{Racines}$ *:* Dans le langage strict du premier ordre de $\mathcal{S}_\mu$, les objets manipulés sont uniquement des entiers reliés par le prédicat binaire $\text{MultiplesStricts}(N, x)$. La fonction $\text{Racines}(N)$ n'est qu'une écriture ensembliste dérivée qui rassemble en un seul objet fini tous les entiers $x$ vérifiant cette relation pour un $N$ donné, afin d'en faciliter l'usage algébrique et informatique.
>
> **Nuance fondamentale avec la notion de diviseur premier :** Bien que les notions de *racine* et de *diviseur premier* soient proches en apparence, elles diffèrent profondément par leur statut logique, leur sens opératoire et leur extension sur $\mathbb{N}_{\ge 2}$ :
>
> 1. **Asymétrie formelle (**$\text{racine} \implies \text{diviseur premier}$**, mais** $\text{diviseur premier} \not\implies \text{racine}$**) :** Toute racine $x \in \text{Racines}(N)$ vérifie $N = x \cdot y$ avec un co-facteur $y \ge 2$ et $x$ premier, ce qui implique en particulier que $x$ est un diviseur premier de $N$. En revanche, la réciproque est fausse : en arithmétique classique, tout nombre premier comme $7$ est un diviseur premier de lui-même ($7 = 7 \cdot 1$), alors que dans $\mathcal{S}_{\mu}$, $7$ **n'a aucune racine (**$\text{Racines}(7) = \emptyset$**)**, faute de co-facteur $y \in \mathbb{N}_{\ge 2}$ réalisant $7 = x \cdot y$.
>
> 2. **L'équation générative directe** $N = \text{racine} \cdot \text{co-facteur}$ **face au découpage atomique :** Un *diviseur premier* relève d'une opération inverse d'analyse ou de partage : on découpe $N$ en briques atomiques, comme dans $40 = 2 \cdot 2 \cdot 2 \cdot 5$ (trois facteurs $2$ et un facteur $5$, où aucun des deux n'apparaît sous forme de lien binaire direct vers $40$). À l'inverse, on ne parle de *racine* que lorsqu'il existe un **lien génératif direct à deux termes** $N = x \cdot y$ (avec $x$ irréductible et son co-facteur $y \in \mathbb{N}_{\ge 2}$) : ainsi, $2$ est racine de $40$ via la production directe $40 = 2 \cdot 20$ (co-facteur $20$), et $5$ est racine de $40$ via la production directe $40 = 5 \cdot 8$ (co-facteur $8$), d'où $\text{Racines}(40) = \{2, 5\}$.
>
> 3. **Antériorité fondationnelle :** La notion de *diviseur premier* présuppose de savoir déjà ce qu'est un nombre premier et de disposer de la division. À l'inverse, la relation $N = \text{racine} \cdot \text{co-facteur}$ ne s'appuie que sur la multiplication préalable, et c'est l'absence d'une telle écriture ($\text{Racines}(N) = \emptyset$) qui *définit* ce qu'est un nombre premier.
>
> L'appartenance à $\text{Racines}(N)$ traduit ainsi la conservation explicite de la genèse multiplicative directe de $N$ sous deux conditions cumulatives :
>
> 1. **Liaison directe avec le produit global (absence d'intermédiaire composé) :** Un entier composé ne reçoit aucun lien depuis un autre entier composé, et une écriture factorisée à plusieurs termes ne crée pas de lien intermédiaire. Ainsi, dans $20 = 5 \cdot 2 \cdot 2$, le réseau n'enregistre pas un lien indirect entre $5$ et $10$ à l'intérieur de $20$ : la relation $\text{MultiplesStricts}(20, 5)$ relie directement la racine $5$ au produit $20$ (via le co-facteur $4$ dans $20 = 5 \cdot 4$), donnant $\text{Racines}(20) = \{2, 5\}$. De même, $5 \in \text{Racines}(30)$ provient du produit direct $30 = 5 \cdot 6$ (co-facteur $6$), tandis que le co-facteur composé $6$ ne produit aucun lien.
>
> 2. **Irréductibilité propre de la racine :** Chaque élément $d_i \in \text{Racines}(N)$ n'est lui-même produit par aucun autre nombre dans la multiplication sur $\mathbb{N}_{\ge 2}$ ($\text{EstPremier}(d_i)$).
>
> **Statut du co-facteur** $y$ **(« pour tout** $y \in \mathbb{N}_{\ge 2}$ **») :** Dans l'écriture $N = x \cdot y$, le co-facteur $y$ n'est pas mémorisé par cette instance de la relation : il balaie indifféremment tous les entiers $\ge 2$, qu'ils soient **composés** (comme $y = 6$ dans $30 = 5 \cdot 6$ ou $y = 10$ dans $50 = 5 \cdot 10$, où $y$ sert simplement de co-facteur d'accès de $5$ vers $N$) ou **premiers** (comme $y = 2$ dans $10 = 5 \cdot 2$, auquel cas $2$ projette à son tour sa propre relation $\text{MultiplesStricts}(10, 2)$ avec le co-facteur $5$, donnant $\text{Racines}(10) = \{2, 5\}$).
> Alors que le résultat brut d'une multiplication efface traditionnellement les opérandes qui l'ont produit — obligeant à recourir à la division pour retrouver ses constituants — l'ensemble $\text{MultiplesStricts}$ mémorise ainsi de façon permanente les points d'origine irréductibles à partir desquels chaque entier $N$ est construit.
>
> **Justification du domaine** $\mathbb{N}_{\ge 2}$ **et singularité de** $0$ **et** $1$ **:**
> La restriction du domaine de l'application $\text{Racines}$ à $\mathbb{N}_{\ge 2}$ n'est pas une limitation technique, mais une condition structurelle nécessaire à la cohérence du système $\mathcal{S}_\mu$. Au même titre que la division par zéro est indéterminée en arithmétique classique afin de préserver la consistance des opérations, les images $\text{Racines}(0)$ et $\text{Racines}(1)$ sont volontairement **non définies** en raison du statut singulier de ces deux éléments vis-à-vis de la multiplication :
>
> * **Le statut absorbant de** $0$ **:** Puisque $0 = p \cdot 0$ pour tout nombre premier $p$, étendre la recherche de diviseurs premiers à $0$ conduirait à lui attribuer l'ensemble infini de tous les nombres premiers ($\mathbb{P}$), ce qui violerait immédiatement l'axiome de finitude des signatures racinaires et briserait l'unicité de la décomposition générative.
>
> * **Le statut neutre de** $1$ **:** Élément neutre de la multiplication ($1 \cdot x = x$), $1$ est antérieur à toute génération multiplicative et ne résulte d'aucune combinaison de facteurs dans $\mathbb{N}_{\ge 2}$ ; lui associer une signature racinaire le confondrait artificiellement avec la classe vide des nombres premiers ($\emptyset$), alors qu'il ne constitue pas une source génératrice de multiples stricts.
>
> Ainsi, $0$ et $1$ forment les bornes singulières (absorbante et neutre) qui encadrent la structure sans appartenir à sa trame active : $\mathbb{N}_{\ge 2}$ constitue l'unique domaine sur lequel la notion de signature générative finie est intrinsèquement bien définie.
>
> **Positionnement par rapport au support premier classique (**$\text{supp}$**)**
>
> Il convient également de distinguer formellement la fonction $\text{Racines}$ de la notion algébrique de *support premier* d'un entier, classiquement notée $\text{supp}(N) = \{p \in \mathbb{P} \mid p \mid N\}$. Bien que les deux objets coïncident en extension sur les entiers composés, ils diffèrent profondément par leur construction logique, leur comportement sur les nombres premiers et la structure relationnelle qu'ils encodent :
>
> 1. **Inversion de la priorité logique :** Le support premier $\text{supp}(N)$ présuppose de disposer au préalable de la relation de divisibilité ($p \mid N$) et de l'ensemble $\mathbb{P}$ des nombres premiers déjà constitué ; il n'est qu'un sous-ensemble descriptif extrait *a posteriori* de la décomposition d'un entier. À l'inverse, $\text{Racines}(N)$ émerge directement de la seule relation de multiplication stricte ($N = x \cdot y$), sans aucun recours à la division, et constitue précisément l'opérateur qui permet de définir et d'isoler les nombres premiers.
>
> 2. **Rupture de réflexivité et partition des entiers (**$\text{Racines}(N) = \text{supp}(N) \setminus \{N\}$**) :** Parce que la divisibilité est réflexive ($p \mid p$), le support classique associe à tout nombre premier $p$ le singleton $\text{supp}(p) = \{p\}$, ne permettant pas de distinguer par la seule cardinalité un nombre premier d'une puissance de premier (par exemple $\text{supp}(7) = \text{supp}(49) = \{7\}$). Dans $\mathcal{S}_{\mu}$, l'exigence d'un co-facteur $y \in \mathbb{N}_{\ge 2}$ élimine cette réflexivité : sur l'ensemble du domaine $\mathbb{N}_{\ge 2}$, on a exactement $\text{Racines}(N) = \text{supp}(N) \setminus \{N\}$. Cette soustraction ensembliste transforme l'objet en un critère discriminant absolu : l'image est vide ($\emptyset$) si et seulement si $N$ est premier, et non vide dès que $N$ est composé.
>
> 3. **Conservation du lien génératif direct (le co-facteur) :** Enfin, $\text{supp}(N)$ est un ensemble isolé qui se borne à lister les facteurs premiers d'un nombre en effaçant le chemin multiplicatif qui le produit. À l'opposé, chaque élément $x \in \text{Racines}(N)$ demeure indissociable de l'équation binaire directe $N = x \cdot y$ : il ne désigne pas un simple ingrédient atomique, mais l'origine d'un arc génératif direct reliant la racine $x$ au produit $N$ via son co-facteur $y$.

### Axiome d'Émergence Négative et Absence de Circularité

La primauté d'un entier quelconque $N \ge 2$ se résume au fait de ne pas être un multiple strict, c'est-à-dire d'avoir pour image par la fonction $\text{Racines}$ l'ensemble vide :

$$
\forall N \in \mathbb{N}_{\ge 2}, \quad \text{EstPremier}(N) \iff \neg \exists x \in \mathbb{N}_{\ge 2}, \, \text{MultiplesStricts}(N, x) \iff \text{Racines}(N) = \emptyset
$$

Cette formulation repose sur une hiérarchie logique stricte qui écarte toute circularité :

1. **La multiplication précède le système :** L'opération $\cdot$ et l'ensemble de tous les produits $x \cdot y$ sur $\mathbb{N}_{\ge 2}$ constituent un socle préalable indépendant des prédicats de $\mathcal{S}_{\mu}$.

2. **Un multiple strict est un produit de la multiplication :** Par l'axiome de clôture, appartenir au premier argument de $\text{MultiplesStricts}$ exige d'être le résultat d'un produit $x \cdot y$ ($x, y \in \mathbb{N}_{\ge 2}$).

3. **Un premier n'est pas un multiple strict :** Dire que $N$ est premier revient directement à dire qu'il n'est produit par aucune multiplication sur $\mathbb{N}_{\ge 2}$, d'où $\text{Racines}(N) = \emptyset$.

Couplée à l'antériorité de la multiplication, cet axiome verrouille automatiquement l'appartenance au prédicat $\text{EstPremier}$ sans aucun choix arbitraire ni axiome d'amorce :

* D'une part, aucun entier composé ne peut être imposé comme premier : dès lors que $N = x \cdot y$ avec $x$ premier et un co-facteur $y \ge 2$, l'axiome de structure impose $\text{MultiplesStricts}(N, x)$ (donc $x \in \text{Racines}(N)$ et $\text{Racines}(N) \neq \emptyset$), ce qui exclut immédiatement $\text{EstPremier}(N)$.

* D'autre part, l'entier $2$ ne pouvant être produit par aucune multiplication $x \cdot y$ avec $x, y \in \mathbb{N}_{\ge 2}$, il vérifie $\text{Racines}(2) = \emptyset$, ce qui entraîne directement $\text{EstPremier}(2)$.

> **Statut sémantique et caractérisation sur la structure** $(\mathbb{N}_{\ge 2}, \cdot)$ **:**
> Sur le plan purement syntaxique, le couplage entre $\text{EstPremier}$ et $\text{MultiplesStricts}$ opère comme une spécification déclarative mutuelle. Toutefois, $\mathcal{S}_\mu$ n'opère pas dans le vide syntaxique : il s'interprète directement sur la structure arithmétique standard du demi-groupe multiplicatif $(\mathbb{N}_{\ge 2}, \cdot)$, où la multiplication est déjà donnée comme un socle sémantique achevé. Dans cette structure interprétée, la stricte croissance des produits ($x < x \cdot y$ pour tous $x, y \in \mathbb{N}_{\ge 2}$) est une propriété intrinsèque de la relation de multiplication elle-même. Elle fonde la bonne fondation du réseau sans qu'il soit nécessaire d'introduire de symbole d'ordre dans le langage formel, garantissant l'unicité de l'extension des prédicats $\text{EstPremier}$ et $\text{MultiplesStricts}$.

## 4. Conséquences Structurelles : Décomposition Racinaire et Écriture Condensée

Pour tout entier composé $N$, l'ensemble fini $\text{Racines}(N) = \{d_1, d_2, \dots, d_n\}$ ($n \ge 1$) retourné par la fonction $\text{Racines}$ constitue en lui-même sa décomposition canonique racinaire, locale et plate en un seul niveau, déduite de la seule multiplication sans jamais recourir à la division ni quitter le domaine $\mathbb{N}_{\ge 2}$.

### Théorème (Clôture des racines et finitude)

Soit $N$ un entier composé. L'image $\text{Racines}(N)$ est un ensemble fini non vide qui coïncide exactement avec l'ensemble des diviseurs premiers distincts de $N$. Autrement dit, tout nombre premier qui divise $N$ appartient comme élément unique à $\text{Racines}(N)$, et il n'y en a pas d'autres.

*Preuve :*

* Soit $p$ un nombre premier qui divise $N$. On écrit $N = p \cdot y$.

* $y \neq 1$, car $N$ est composé (donc $N \neq p$). De plus $y \neq 0$. Par conséquent, le co-facteur vérifie $y \ge 2$.

* Par l'axiome de structure, $\text{EstPremier}(p)$ donne $\text{MultiplesStricts}(p \cdot y, p)$, c'est-à-dire $\text{MultiplesStricts}(N, p)$. Donc $p \in \text{Racines}(N)$.

* Réciproquement, par l'axiome de clôture, tout élément $x \in \text{Racines}(N)$ est nécessairement premier et divise $N$ (ce qui garantit également la finitude de $\text{Racines}(N)$ pour tout $N$ donné). $\blacksquare$

### Décomposition Racinaire et Écriture Condensée

Pour tout entier composé $N \in \mathbb{N}_{\ge 2}$, en notant $\text{Racines}(N) = \{d_1, d_2, \dots, d_n\}$ ($n \ge 1$) l'ensemble fini non vide retourné par la fonction $\text{Racines}$ :

* soit $N$ s'identifie directement au produit des éléments de $\text{Racines}(N)$ :

$$
N = d_1 \cdot d_2 \cdot \dots \cdot d_n
$$

* soit il existe un unique entier $r \in \mathbb{N}_{\ge 2}$, appelé **résidu**, tel que :

$$
N = d_1 \cdot d_2 \cdot \dots \cdot d_n \cdot r
$$

Distinct des **co-facteurs** individuels $y_i$ propres à chaque lien binaire $N = d_i \cdot y_i$, le résidu global $r$ mesure l'excédent quantitatif qui sépare le produit pur des racines distinctes de l'entier $N$ lui-même. Ce résidu $r$ ne fait intervenir aucun nouveau diviseur premier exogène : $N$ n'a strictement **que** les éléments de $\text{Racines}(N)$ comme diviseurs premiers. En effet, $\text{Racines}(N)$ étant par définition l'ensemble exhaustif de toutes les racines de $N$ :

> 1. Si $r$ est lui-même premier, comme le produit des racines $d_1 \cdot \dots \cdot d_n \ge 2$ (puisque $n \ge 1$), l'égalité $N = (d_1 \cdot \dots \cdot d_n) \cdot r$ garantit que $N$ est un multiple strict de $r$ ($\text{MultiplesStricts}(N, r)$). Par définition de l'ensemble $\text{Racines}(N)$, $r$ **appartient donc déjà à** $\text{Racines}(N)$ (c'est le cas lorsqu'une racine intervient au carré dans $N$, comme $r = 5 \in \{2, 5\}$ pour $N = 50$, ou $r = 2 \in \{2, 3\}$ pour $N = 12$). Il ne peut en aucun cas s'agir d'un premier extérieur à $\text{Racines}(N)$.
>
> 2. Si $r$ est composé, par associativité de la multiplication, toute racine $q \in \text{Racines}(r)$ vérifie également $\text{MultiplesStricts}(N, q)$ et appartient donc déjà à $\text{Racines}(N)$ en vertu du théorème de clôture des racines.

Le réseau épuise ainsi la totalité des familles premières qui constituent $N$ dans l'ensemble fini $\text{Racines}(N)$, le résidu se composant exclusivement des mêmes diviseurs premiers sous forme d'excédent quantitatif.

### Exemples structurels :

* Pour $N = 7$ (premier), $\text{Racines}(7) = \emptyset$ (alors que $7$ est un diviseur premier de lui-même en arithmétique classique).

* Pour $N = 40$, $\text{Racines}(40) = \{2, 5\}$ (issu des liens directs $40 = 2 \cdot 20$ avec le co-facteur $20$ et $40 = 5 \cdot 8$ avec le co-facteur $8$, contrairement au découpage atomique $40 = 2 \cdot 2 \cdot 2 \cdot 5$), avec le résidu global $r = 4$ ($40 = 2 \cdot 5 \cdot 4$).

* Pour $N = 50$, bien que la factorisation répétée s'écrive $50 = 2 \cdot 5 \cdot 5$ (où $5$ apparaît deux fois), la fonction $\text{Racines}$ retourne l'ensemble $\text{Racines}(50) = \{2, 5\}$ (issu des productions directes $50 = 2 \cdot 25$ et $50 = 5 \cdot 10$), accompagné du résidu $r = 5$ ($50 = 2 \cdot 5 \cdot 5$).

* Pour $N = 80$, $\text{Racines}(80) = \{2, 5\}$ (co-facteurs respectifs $40$ et $16$), avec le résidu $r = 8$ ($80 = 2 \cdot 5 \cdot 8$). D'après le théorème de clôture, si un nombre premier divisait le résidu $8$, il diviserait $80$ et appartiendrait déjà à $\text{Racines}(80)$. Comme $8$ ne contient que des $2$, il n'apporte aucun diviseur premier inédit.

* Pour $N = 12$, $\text{Racines}(12) = \{2, 3\}$ ($12 = 2 \cdot 3 \cdot 2$).

* Pour $N = 30$, $\text{Racines}(30) = \{2, 3, 5\}$, fixant l'écriture racinaire pure $30 = 2 \cdot 3 \cdot 5$ (aucun résidu).

### Partition en classes d'équivalence racinaires et parcours interne par le résidu

En tant qu'application bien définie de $\mathbb{N}_{\ge 2}$ vers $\mathcal{P}_{\text{fini}}(\mathbb{N}_{\ge 2})$, la fonction $\text{Racines}$ induit naturellement sur le domaine une relation d'équivalence $\sim$ reliant les entiers qui partagent exactement la même signature irréductible :

$$
\forall A, B \in \mathbb{N}_{\ge 2}, \quad A \sim B \iff \text{Racines}(A) = \text{Racines}(B)
$$

Cette relation opère une partition complète et canonique de $\mathbb{N}_{\ge 2}$ en familles multiplicatives homogènes, présentant trois propriétés structurelles remarquables :

* **Unification des nombres premiers dans la classe vide :** Si la partition des entiers selon leurs facteurs premiers distincts est connue en arithmétique classique (via l'égalité des supports premiers ou des radicaux), la relation induite par $\text{Racines}$ s'en distingue sur un point fondamental. En éliminant la réflexivité sur les nombres premiers ($\text{Racines}(p) = \emptyset$), elle rassemble l'intégralité des nombres premiers au sein d'une **unique classe d'équivalence** (la classe de l'ensemble vide $\{2, 3, 5, 7, 11, \dots\}$), isolant ainsi les sources irréductibles du réseau des différentes familles de multiples composés qu'elles engendrent (telles que la classe $\{2\} = \{4, 8, 16, \dots\}$ ou la classe $\{2, 5\} = \{10, 20, 40, 50, 80, \dots\}$).

* **Stabilité multiplicative interne :** Chaque classe d'équivalence de composés est close par multiplication : si $A \sim B$, alors $\text{Racines}(A \cdot B) = \text{Racines}(A)$, de sorte que le produit $A \cdot B$ demeure dans la même classe d'équivalence sans jamais introduire de racine étrangère.

* **Génération interne d'une classe par variation du résidu :** L'écriture condensée $N = (d_1 \cdot d_2 \cdot \dots \cdot d_n) \cdot r$ éclaire directement l'organisation interne de chaque classe de composés. Le produit pur des racines $R = d_1 \cdot d_2 \cdot \dots \cdot d_n$ constitue le **représentant minimal** de la classe (sans résidu), tandis que le résidu $r$ agit comme la variable de parcours au sein de cette même classe : puisque $r$ est contraint à ne se composer que d'éléments de $\text{Racines}(N)$, multiplier $r$ par n'importe quelle racine $d_i$ engendre un nouvel élément de la même classe d'équivalence (par exemple, à partir du représentant minimal $10 = 2 \cdot 5$ de la classe $\{2, 5\}$, on parcourt la classe via $(2 \cdot 5) \cdot 2 = 20$, $(2 \cdot 5) \cdot 4 = 40$, $(2 \cdot 5) \cdot 5 = 50$, etc.).

> **Signature racinaire ensembliste contre contraction scalaire (le radical classique) :**
> En théorie des nombres, le produit $R = d_1 \cdot d_2 \cdot \dots \cdot d_n$ des facteurs premiers distincts d'un entier composé est classiquement désigné sous le nom de *radical* ($\text{rad}(N)$). Bien que $R$ coïncide numériquement avec le représentant minimal d'une classe d'équivalence de composés dans $\mathcal{S}_\mu$, l'approche racinaire s'en distingue sur deux points essentiels :
>
> 1. **Préservation de l'individualité des liens :** Le radical fusionne les facteurs par multiplication en un scalaire unique (par exemple $\text{rad}(12) = 6$), effaçant la pluralité des arcs génératifs directs. À l'inverse, la signature $\text{Racines}(12) = \{2, 3\}$ conserve l'identité distincte de chaque racine et son lien binaire propre avec $12$.
>
> 2. **Séparation des sources premières :** Le radical étant défini sur tout $\mathbb{N}_{\ge 1}$ par $\text{rad}(p) = p$, il maintient chaque nombre premier dans sa propre classe singleton, alors que $\text{Racines}(p) = \emptyset$ regroupe l'ensemble des sources irréductibles au sein d'une unique classe fondatrice.

> **Contraste avec l'équivalence modulaire classique :** En théorie des nombres, la congruence modulaire ($A \equiv B \pmod m$) constitue l'archétype de la partition des entiers en classes d'équivalence. Toutefois, l'équivalence modulaire repose sur une grille **externe, paramétrique et hybride** : elle dépend du choix arbitraire d'un module $m$ (correspondant au dernier chiffre en base $m$) et mêle multiplication et décalage additif via la division euclidienne ($A = q \cdot m + r$). À l'inverse, la relation $A \sim B$ induite par $\text{Racines}$ définit une partition **intrinsèque, unique et purement multiplicative** : indépendante de tout module externe ou de toute base de numération, elle regroupe les entiers selon leur seule constitution générative au sein du réseau multiplicatif.

> **Remarque — Décomposition du résidu et lien avec les racines classiques :**
> Dans notre système $\mathcal{S}_\mu$, le produit des racines $R = \prod_{p \in \text{Racines}(n)} p$ constitue l'unique repère primitif de la classe d'équivalence de $n$, et tout entier $n \ge 2$ s'écrit sans perte :
>
> $$
> n = \text{résidu} \times R
> $$
>
> On appelle **degré du palier**, noté $k$, le nombre de fois consécutives que l'on peut diviser $n$ par $R$ en obtenant un quotient entier (c'est-à-dire le nombre d'extractions complètes du repère $R$ possibles avant que le quotient ne soit plus divisible par $R$, faute de disposer de toutes les racines nécessaires pour former un étage supplémentaire).
> Ce résidu initial se décompose alors systématiquement (pour tout $k \ge 1$, avec $R^0 = 1$) en deux composantes :
>
> $$
> \text{résidu} = s \cdot R^{k-1}
> $$
>
> * **la part du palier** $R^{k-1}$, qui rassemble les $k-1$ autres extractions successives du repère nécessaires pour atteindre le palier $R^k$ ;
>
> * **le surplus** $s$, qui est le quotient final non divisible par $R$, permettant de lire le nombre comme $s$ « tas » du palier $R^k$ ($n = s \cdot R^k$).
>
> Lorsque ce surplus est neutre ($s = 1$), le résidu se réduit exactement à $R^{k-1}$, et la formule fondatrice $n = \text{résidu} \times R$ devient directement :
>
> $$
> n = R^{k-1} \times R = R^k
> $$
>
> **Le repère** $R$ **est alors directement la racine** $k$**-ième classique de** $n$ ($\sqrt[k]{n} = R$, comme pour $25 = 5^2 \to 5$ ou $900 = 30^2 \to 30$).
>
> Cette séparation permet à la fois de retrouver les racines classiques exactes aux points $R^k$ et de conserver une lecture ordonnée de tous les autres membres d'une classe d'équivalence (par exemple, pour $200$ de repère $R = 10$, deux divisions successives par $10$ donnent $200 \div 10 = 20$ puis $20 \div 10 = 2$, quotient qui n'est plus divisible par $10$, d'où $k = 2$ et $s = 2$ : $200$ se lit comme deux tas du palier $10^2$ de racine carrée $10$).
>
> **En résumé**, pour tout entier $n \ge 2$ de repère primitif $R = \prod_{p \in \text{Racines}(n)} p$, la décomposition $\text{résidu} = s \cdot R^{k-1}$ établit l'équivalence générale :
>
> $$
> n = s \cdot R^k \iff R = \sqrt[k]{\frac{n}{s}}
> $$
>
> Autrement dit, **le produit** $R$ **des racines de** $n$ **constitue toujours une racine** $k$**-ième entière canonique de** $n$**, au surplus exact** $s$ **près** (et une racine $k$-ième classique stricte dès que $s = 1$).

### Articulation avec la Décomposition en Facteurs Premiers : Rôle du Repère, Extraction Uniforme et Passage

Le Théorème Fondamental de l'Arithmétique constitue le socle incontournable de l'étude des entiers : en décomposant tout nombre supérieur à $1$ en un produit unique de puissances de nombres premiers ($n = \prod p_i^{a_i}$), il fournit la représentation atomique la plus fine possible. L'écriture $n = s \cdot R^k$ issue du système $\mathcal{S}_\mu$ ne cherche nullement à concurrencer cette décomposition fondatrice, avec laquelle elle demeure pleinement compatible ; elle propose simplement une **grille de lecture complémentaire**, située à un niveau de regroupement supérieur, afin d'en faciliter l'interprétation structurelle et l'usage quotidien.

#### Du radical numérique au repère structurel : la partition des rôles

En théorie classique des nombres, le produit des facteurs premiers distincts d'un entier est connu sous le nom de *radical*, mais il y est presque exclusivement traité comme une simple fonction numérique destinée à borner des grandeurs dans des démonstrations analytiques. En l'élevant au rang de **repère primitif ($R$)**, le système $\mathcal{S}_\mu$ lui confère un rôle proprement structurel au sein de l'anatomie du nombre :

* **Une condensation sans perte de la signature racinaire :** Parce que $R$ est par construction un produit pur de facteurs premiers distincts (garanti sans facteur carré), il condense l'ensemble $\text{Racines}(n)$ en un entier unique **sans aucune perte d'information**. Il existe ainsi une correspondance exacte à double sens : l'ensemble des racines détermine $R$, et la simple lecture de $R$ permet de retrouver immédiatement et sans ambiguïté les racines premières d'origine (ou l'unique racine première $R = p$ lorsque le nombre est une puissance pure d'un nombre premier). À l'inverse, une écriture classique comme $144 = 12^2$ repose sur une base composée ($12 = 2^2 \cdot 3$) qui mélange facteurs répétés et facteurs simples, tandis que la forme $144 = 4 \cdot 6^2$ isole le repère pur $R = 6 = 2 \cdot 3$.
* **Un socle uniforme $R^k$ toujours composé :** Pour tout entier composé $n$, la fondation $R^k$ n'est jamais un nombre premier. Dès que $n$ possède au moins deux racines distinctes ($m \ge 2$), le repère $R$ est lui-même composé dès le premier palier ($k \ge 1$) ; et lorsque $n$ n'admet qu'une seule racine première ($n = p^a$ avec $a \ge 2$), son statut de nombre composé impose un palier $k = a \ge 2$, faisant basculer $R^k = p^k$ dans le domaine des composés. Tout entier composé s'appuie ainsi nécessairement sur un socle qui est lui-même déjà structuré.
* **Une séparation nette entre identité qualitative et mesure quantitative :** L'écriture $n = s \cdot R^k$ répartit clairement les rôles entre ses trois composantes. Le **repère $R$** porte à lui seul toute l'**identité qualitative** du nombre (de quelles briques premières il est fabriqué) et fixe sa famille d'équivalence. Le **palier $k$** et le **surplus unique $s$** mesurent quant à eux uniquement l'**étage quantitatif** atteint par ce socle et l'**asymétrie** des exposants par rapport à une puissance parfaite $R^k$.

#### Lien avec la racine $k$-ième : la plus grande extraction uniforme des racines

Écrire un entier composé sous la forme $n = R^k \cdot s$ met directement en évidence son lien avec la racine $k$-ième :

$$\sqrt[k]{n} = \sqrt[k]{R^k \cdot s} = R\sqrt[k]{s} \qquad \text{et réciproquement} \qquad R = \sqrt[k]{\frac{n}{s}}$$

Ce geste prolonge une pratique familière de l'arithmétique élémentaire — la mise sous forme irréductible d'un radical, telle que $\sqrt{20} = 2\sqrt{5}$ — tout en opérant selon une logique structurelle distincte des simplifications standards :

* **Les simplifications classiques verrouillent arbitrairement le degré de la racine** (le plus souvent le carré, $k = 2$) et cherchent à extraire le plus grand facteur possible devant le radical, quitte à briser la pureté sans carré de la base ou à laisser une racine première piégée sous le radical. Ainsi, pour $288 = 6^2 \cdot 8$, la réduction scolaire absorbe le carré $2^2$ contenu dans le surplus $s = 8$ pour écrire $\sqrt{288} = 12\sqrt{2}$ (sur une base composée $12 = 2^2 \cdot 3$), tandis que sur $72 = 2 \cdot 6^2$, monter au degré cubique ($\sqrt[3]{72} = 2\sqrt[3]{9}$) permet d'extraire le facteur $2$ mais laisse le facteur $3$ piégé sous le radical.
* **À l'inverse, l'écriture $\sqrt[k]{n} = R\sqrt[k]{s}$ verrouille la base complète des racines ($R$)** et laisse le degré $k$ s'ajuster à l'anatomie du nombre lui-même. Sur $288 = 6^2 \cdot 8$, elle donne $\sqrt{288} = 6\sqrt{8}$, conservant intact le repère sans carré $R = 6$ ; sur $72 = 2 \cdot 6^2$, elle donne $\sqrt{72} = 6\sqrt{2}$, extrayant simultanément les deux racines $\{2, 3\}$ au palier maximal commun $k = 2$.

Formellement, $\sqrt[k]{n} = R\sqrt[k]{s}$ exprime ainsi **la plus grande extraction uniforme de l'ensemble des racines de $n$** : $k$ est le degré maximal auquel le repère primitif $R$ s'extrait d'un seul bloc sans abandonner aucune des briques premières du nombre, et $R$ s'identifie directement à la racine $k$-ième exacte du nombre lorsque son surplus est neutre ($s = 1$).

#### Règle de passage de la factorisation première à l'écriture $s \cdot R^k$

Pour tout entier composé $n \ge 4$, le passage de sa décomposition canonique en facteurs premiers à sa forme condensée dans $\mathcal{S}_\mu$ s'effectue de manière mécanique en quatre étapes. Soit l'écriture atomique :

$$n = p_1^{a_1} \cdot p_2^{a_2} \cdots p_m^{a_m}$$

où $p_1, p_2, \dots, p_m$ désignent des nombres premiers distincts et $a_i \ge 1$ leurs exposants respectifs (avec $m \ge 2$, ou $a_1 \ge 2$ si $m = 1$) :

1. **Extraction de la signature racinaire :** On conserve uniquement l'ensemble des bases premières en faisant abstraction de leurs exposants, soit $\text{Racines}(n) = \{p_1, p_2, \dots, p_m\}$.
2. **Calcul du repère primitif ($R$) :** On effectue le produit simple des éléments de cette signature (en ramenant chaque exposant à $1$), soit $R = \prod_{i=1}^m p_i = p_1 \cdot p_2 \cdots p_m$.
3. **Détermination du degré du palier ($k$) :** On relève le plus petit des exposants de la décomposition, qui fixe le nombre maximal d'extractions complètes du repère $R$ :

$$k = \min(a_1, a_2, \dots, a_m)$$


4. **Isolement du surplus unique ($s$) :** On retranche ce palier $k$ à chacun des exposants initiaux et l'on recombine les facteurs restants :

$$s = \prod_{i=1}^m p_i^{a_i - k}$$



*(Le résidu global de la forme $n = \text{résidu} \times R$ s'en déduit immédiatement par $\text{résidu} = s \cdot R^{k-1} = \prod_{i=1}^m p_i^{a_i - 1}$.)*

Cette construction garantit l'unicité et la propriété structurelle du surplus $s$ : comme $k$ est le minimum des exposants, au moins l'un des écarts $a_i - k$ est nul, ce qui élimine le facteur premier correspondant et assure que $s$ n'est jamais divisible par $R$. Lorsque tous les exposants $a_i$ sont égaux, tous les écarts $a_i - k$ s'annulent : le surplus devient neutre ($s = 1$) et l'entier s'identifie à une puissance pure du repère ($n = R^k$).

Réciproquement, le retour vers la décomposition en facteurs premiers est immédiat : il suffit de décomposer $R$ et $s$ en facteurs premiers, puis d'additionner leurs exposants ($a_i = k + b_i$, où $b_i$ est l'exposant de $p_i$ dans $s$).

#### Application pas à pas sur $N = 90\,000$ et lecture à deux échelles

L'application de cette passerelle sur l'entier $90\,000$ illustre comment le regroupement horizontal révèle une architecture que l'écriture par colonnes tend à masquer :

* **Point de départ atomique :** $90\,000 = 2^4 \cdot 3^2 \cdot 5^4$. Sous cette forme, les facteurs sont dissociés par bases indépendantes et le facteur global $100$ ($2^2 \cdot 5^2$) demeure visuellement dissous.
* **Étape 1 (Signature) :** On relève les bases distinctes : $\text{Racines}(90\,000) = \{2, 3, 5\}$.
* **Étape 2 (Repère primitif) :** On forme leur produit pur : $R = 2 \cdot 3 \cdot 5 = 30$.
* **Étape 3 (Degré du palier) :** Les exposants étant $(4, 2, 4)$, leur minimum vaut $k = \min(4, 2, 4) = 2$, ce qui isole le socle uniforme $30^2 = 2^2 \cdot 3^2 \cdot 5^2$.
* **Étape 4 (Surplus unique) :** En soustrayant $k = 2$ à chaque exposant, il reste $(4-2, \, 2-2, \, 4-2) = (2, 0, 2)$, d'où :

$$s = 2^2 \cdot 3^0 \cdot 5^2 = 2^2 \cdot 5^2 = 100$$


* **Écriture condensée finale :** $90\,000 = 100 \cdot 30^2$ (avec un résidu global de $100 \cdot 30^1 = 3\,000$).

Sous cette forme, le $100$ redevient directement lisible comme un objet entier : $90\,000$ apparaît immédiatement comme **$100$ « tas » du palier $30^2$ ($900$)**. Sa parenté avec $900$ ($1 \cdot 30^2$) et $30$ ($1 \cdot 30^1$) au sein de la même famille $\{2, 3, 5\}$ saute aux yeux, et l'extraction de sa racine carrée en calcul mental devient directe : le palier étant $k = 2$ et le surplus $100$ valant $10^2$, on lit sans effort $\sqrt{90\,000} = 30\sqrt{100} = 30 \cdot 10 = 300$.

Les deux représentations s'articulent ainsi comme deux échelles de lecture complémentaires d'un même entier : un **niveau macroscopique ($s \cdot R^k$)**, qui permet d'appréhender d'un seul regard l'ossature qualitative d'un nombre, de le rattacher à sa famille d'équivalence ou de simplifier des rapports sans manipuler chaque exposant séparément, et un **niveau microscopique ($\prod p_i^{a_i}$)**, auquel on redescend dès qu'il s'agit de disséquer la structure interne du surplus $s$ ou de combiner des entiers relevant de repères primitifs différents.

Au-delà du simple confort de notation, cette double lecture éclaire d'un jour concret le lien direct entre la composition multiplicative d'un entier et la notion générale de racine. L'enseignement traditionnel ancre généralement l'intuition des puissances et des racines dans la géométrie — le côté d'un carré pour $k = 2$, l'arête d'un cube pour $k = 3$ —, un appui visuel qui s'effondre dès que le degré dépasse trois et rejette la racine $k$-ième quelconque dans le domaine des règles purement formelles.

En substituant à cette image géométrique une lecture interne de l'architecture du nombre, l'écriture $n = s \cdot R^k$ transpose au domaine multiplicatif des puissances le principe même de la division euclidienne : tout comme celle-ci sépare ce qui se partage équitablement (le quotient) de ce qui résiste au partage (le reste), la forme $\sqrt[k]{n} = R\sqrt[k]{s}$ attribue à tout entier composé un « quotient racinaire » ($R$) — la base qualitative qui s'extrait proprement au palier uniforme $k$ — et un reste irréductible ($s$) laissé sous le radical. Sans jamais quitter l'arithmétique exacte — l'égalité fondamentale $n = s \cdot R^k$ demeurant tout entière dans $\mathbb{N}$, tandis que le bloc $\sqrt[k]{s}$ reste figé comme un reste symbolique irréductible —, l'extraction de la racine $k$-ième devient ainsi immédiatement intelligible pour tout degré $k \ge 2$, offrant à chaque nombre une forme lisible directement dictée par sa fabrication interne, plutôt que de l'enfermer dans l'alternative entre puissance parfaite et radical opaque.

---

### Généralisation par descente sur le surplus : le Théorème de Stratification Multiplicative

Dans la décomposition $n = s \cdot R^k$ établie ci-dessus pour tout entier composé $n$, le repère primitif $R = \prod_{p \in \text{Racines}(n)} p$ capture en un seul bloc la totalité des racines actives de $n$, tandis que le surplus $s$ rassemble l'excédent quantitatif qui subsiste au-delà du palier uniforme $k$. Lorsque $s > 1$, les racines qui composent $s$ appartiennent nécessairement à $\text{Racines}(n)$ : la multiplication ne créant aucune racine étrangère et la maximalité de $k$ imposant que $R$ ne divise pas $s$, le surplus $s$ est strictement plus petit que $n$ ($1 \le s < n$) et ne mobilise qu'un sous-ensemble strict des racines de $R$.

Une écriture classique qui sépare chaque puissance première $p_i^{a_i}$ découpe un entier en colonnes indépendantes ordonnées par la grandeur des nombres premiers : les exposants $a_i$ y demeurent découplés, de sorte que les niveaux horizontaux d'un entier ne peuvent y être reconstitués qu'*a posteriori*, par un tri externe des exposants et un calcul de différences. À l'inverse, dans $\mathcal{S}_\mu$, le fait de prendre pour objet premier le **repère complet** des racines d'un entier composé couple immédiatement l'ensemble de ses générateurs : il suffit de répéter l'extraction du repère maximal sur chaque surplus successif **tant que celui-ci demeure composé**, et d'arrêter naturellement la descente dès que le surplus atteint $1$ ou un nombre premier $p$ (qui n'a pas de repère puisque $\text{Racines}(p) = \emptyset$).

#### Théorème de stratification multiplicative

Tout entier $N \in \mathbb{N}_{\ge 2}$ admet une **unique** représentation sous la forme :

$$N = R_1^{k_1} \cdot R_2^{k_2} \cdots R_m^{k_m} \cdot s$$

où :

* $m \ge 0$ (avec $m = 0$ et le produit vide égal à $1$ si et seulement si $N$ est premier) ;
* pour chaque $i \in \{1, \dots, m\}$, $k_i \ge 1$ et $R_i > 1$ est un produit sans facteur carré d'une ou plusieurs racines distinctes formant une strate composée ($R_i^{k_i} \ge 4$), tel que, lorsque $m \ge 2$, chaque repère suivant $R_{i+1}$ est un diviseur strict de $R_i$ ($1 < R_{i+1} < R_i$ et $R_{i+1} \mid R_i$) ;
* le **surplus final** $s$ n'est pas composé — c'est-à-dire que $s = 1$ ou que $s = p$ est un nombre premier ($\text{Racines}(p) = \emptyset$) —, et lorsque $m \ge 1$ et $s = p$ est premier, $p$ est un diviseur strict du dernier repère $R_m$ ($p \mid R_m$ et $p < R_m$).

*Démonstration :*

**1. Existence et arrêt sur un surplus non composé ($s = 1$ ou $s$ premier) :**

* *Cas où $N = p$ est premier :* On a $\text{Racines}(p) = \emptyset$ : l'entier $p$ ne possède aucun repère et n'est pas décomposé. La représentation s'écrit directement avec $m = 0$ strate composée et un surplus final $s = p$, soit $N = p$.
* *Cas où $N$ est composé :* L'ensemble $\text{Racines}(N)$ est fini et non vide. En posant le premier repère $R_1 = \prod_{p \in \text{Racines}(N)} p$ et en extrayant le palier maximal $k_1 \ge 1$ tel que $R_1^{k_1}$ divise $N$, on écrit $N = R_1^{k_1} \cdot s_1$ avec $1 \le s_1 < N$ (puisque $R_1^{k_1} \ge 4$, $N$ étant composé). Comme tout diviseur premier de $s_1$ divise $N$, $s_1$ ne fait intervenir aucune racine extérieure à $\text{Racines}(N)$ ; de plus, par maximalité de $k_1$, $R_1$ ne divise pas $s_1$, ce qui garantit qu'au moins une racine de $R_1$ est absente de $s_1$.

Tant que le surplus courant $s_i$ est **composé** ($\text{Racines}(s_i) \neq \emptyset$), on lui applique exactement le même principe : on forme son repère complet $R_{i+1} = \prod_{p \in \text{Racines}(s_i)} p$ et l'on extrait le palier maximal $k_{i+1} \ge 1$ tel que $s_i = R_{i+1}^{k_{i+1}} \cdot s_{i+1}$. À chaque étape :

* le nombre de racines distinctes du surplus diminue strictement ($\vert{}\text{Racines}(s_{i+1})\vert{} < \vert{}\text{Racines}(s_i)\vert{}$) ;
* la valeur du surplus décroît strictement dans $\mathbb{N}_{\ge 1}$ ($N > s_1 > s_2 > \dots \ge 1$).

L'ensemble initial $\text{Racines}(N)$ étant fini, cette descente s'arrête nécessairement en un nombre fini $m \ge 1$ d'étapes dès que le surplus $s = s_m$ cesse d'être composé, c'est-à-dire soit lorsque $s = 1$, soit lorsque $s = p$ est un nombre premier ($\text{Racines}(p) = \emptyset$). Dans ce second cas, $p$ divise $s_{m-1} = R_m^{k_m} \cdot p$, donc $p \in \text{Racines}(s_{m-1})$ et $p \mid R_m$ ; de plus, $p < R_m$ strictement, sans quoi $s_{m-1} = R_m^{k_m + 1}$ contredirait la maximalité de $k_m$. On obtient ainsi :

$$N = R_1^{k_1} \cdot R_2^{k_2} \cdots R_m^{k_m} \cdot s$$

**2. Unicité :**

* *Cas où $N = p$ est premier :* Comme chaque strate $R_i^{k_i}$ d'une représentation valide vérifie $R_i^{k_i} \ge 4$ (composée), aucune strate ne peut diviser le nombre premier $p$. On a nécessairement $m = 0$ et $s = p$.
* *Cas où $N$ est composé :* Supposons que $N$ admette deux représentations stratifiées valides :

$$N = R_1^{k_1} \cdot R_2^{k_2} \cdots R_m^{k_m} \cdot s = Q_1^{l_1} \cdot Q_2^{l_2} \cdots Q_r^{l_r} \cdot s'$$

Puisque $N$ est composé alors que $s$ et $s'$ ne sont pas composés ($1$ ou premiers), on a nécessairement $m \ge 1$ et $r \ge 1$.

* *Unicité du premier repère ($R_1 = Q_1$) :* Par divisibilité stricte emboîtée ($R_{i+1} \mid R_i$) et par la condition $s \mid R_m$ lorsque $s$ est premier, aucune strate ultérieure ni le surplus final $s$ n'introduit de nouvelle racine : les facteurs premiers distincts de $N$ sont exactement ceux qui composent $R_1$, et de même ceux qui composent $Q_1$. Les deux repères étant des produits sans facteur carré des mêmes racines distinctes de $\text{Racines}(N)$, il vient $R_1 = Q_1 = \prod_{p \in \text{Racines}(N)} p$.
* *Unicité de la première hauteur ($k_1 = l_1$) :* Si l'on avait $k_1 < l_1$, la simplification par $R_1^{k_1} = Q_1^{k_1}$ laisserait :

$$R_2^{k_2} \cdots R_m^{k_m} \cdot s = R_1^{l_1 - k_1} \cdot Q_2^{l_2} \cdots Q_r^{l_r} \cdot s'$$



Comme $l_1 - k_1 \ge 1$, $R_1$ diviserait le surplus gauche $s_1 = R_2^{k_2} \cdots R_m^{k_m} \cdot s$. Or :
* si $m = 1$, alors $s_1 = s$ vaut soit $1$ (non divisible par $R_1 > 1$), soit un nombre premier $p < R_1$ (que $R_1$ ne peut pas davantage diviser) ;
* si $m \ge 2$, tout facteur premier de $s_1$ divise $R_2$, et comme $R_1$ est sans facteur carré et $R_2$ en est un diviseur strict, au moins une racine de $R_1$ ne divise pas $R_2$ et donc ne divise pas $s_1$.
Dans les deux cas, $R_1$ ne peut diviser $s_1$. Par symétrie, $k_1 > l_1$ est exclu ; d'où $k_1 = l_1$.


* *Unicité des strates suivantes et du surplus final ($s = s'$) :* En simplifiant par $R_1^{k_1} = Q_1^{l_1}$, il subsiste l'égalité des deux surplus $s_1 = s'_1$. Si $s_1$ n'est pas composé ($s_1 = 1$ ou $s_1$ premier), alors $m = 1$ et $r = 1$ (car $m \ge 2$ rendrait $s_1$ multiple de la strate composée $R_2^{k_2} \ge 4$), d'où $s = s_1 = s'_1 = s'$. Si $s_1$ est composé, en réitérant le même raisonnement de proche en proche jusqu'à l'arrêt sur le surplus non composé, on obtient $m = r$, $R_i = Q_i$ et $k_i = l_i$ pour tout $i \in \{1, \dots, m\}$, ainsi que $s = s'$. $\blacksquare$

> **Remarque — Du théorème pur à l'implémentation logicielle :**
> Sur le plan purement théorique, la descente s'arrête ainsi dès que le surplus $s$ est premier (ou égal à $1$), respectant strictement le fait qu'un nombre premier ne possède ni racines ($\text{Racines}(p) = \emptyset$) ni repère. En revanche, pour manipuler tous les entiers sous une structure de données homogène dans l'implémentation logicielle (`SmuEngine`, Section 6), il suffit d'adopter une simple convention de représentation consistant à noter un éventuel surplus final premier $s = p$ sous la forme d'une strate unitaire $p^1$ ($R_{m+1} = p$, $k_{m+1} = 1$), ramenant uniformément le résidu terminal à $1$.

---


## 5. Applications : Calcul Mental et Informatique Déclarative

Au-delà de son intérêt fondationnel, la formalisation de $\mathcal{S}_{\mu}$ offre des leviers concrets aussi bien pour l'appréhension cognitive des nombres que pour la conception de systèmes logiciels.

### Application cognitive : calcul mental et appréhension structurelle des entiers

Sur le plan cognitif et pédagogique, $\mathcal{S}_{\mu}$ dissocie la **grandeur quantitative** d'un entier — souvent intimidante dans sa représentation positionnelle en base $10$, qui masque l'organisation interne derrière une suite de chiffres — de sa **complexité multiplicative**, mesurée directement par la signature finie $\text{Racines}(N)$. Cette lecture généralise à l'ensemble du réseau l'intuition élémentaire de la **parité** : distinguer un nombre *pair* d'un nombre *impair* revient déjà à tester la présence ou l'absence de la racine $2$ dans $\text{Racines}(N)$, permettant d'anticiper instantanément la divisibilité par $2$ ou la stabilité d'un produit sans effectuer de calcul complet. En étendant ce réflexe à toutes les sources irréductibles, la décomposition par repère primitif $R = \prod_{p \in \text{Racines}(n)} p$ et résidu ($n = s \cdot R^k$) offre des points d'ancrage immédiats pour le calcul mental : reconnaître qu'un grand nombre comme $1024$ appartient à la classe singleton $\{2\}$, ou que $72$ ($2 \cdot 6^2$) et $108$ ($3 \cdot 6^2$) partagent le même repère $R = 6$ au sein de la classe $\{2, 3\}$, rend leurs rapports, simplifications et multiples communs directement lisibles sans recourir à des divisions séquentielles.

### Portée informatique : typage statique, programmation déclarative et mémoire structurelle

En informatique théorique et en génie logiciel, le passage d'une arithmétique procédurale à la grammaire relationnelle de $\mathcal{S}_{\mu}$ ouvre trois axes d'application complémentaires :

* **Programmation déclarative et résolution par contraintes :** Contrairement aux algorithmes impératifs qui égrènent les entiers dans le temps et détruisent l'information intermédiaire (à l'image du crible d'Ératosthène), le prédicat binaire $\text{MultiplesStricts}(N, x)$ définit une base relationnelle statique fondée uniquement sur la multiplication, sans division ni opérateur modulo. Dans un moteur d'inférence logique (type Datalog ou Prolog) ou un solveur par contraintes, la propagation de règles sur ce graphe biparti permet d'élaguer l'espace de recherche et de vérifier des propriétés arithmétiques — telle la primalité par absence d'arc entrant ($\text{Racines}(N) = \emptyset$) — par simple filtrage relationnel.

* **Systèmes de types statiques et vérification à la compilation :** L'application $\text{Racines} : \mathbb{N}_{\ge 2} \to \mathcal{P}_{\text{fini}}(\mathbb{N}_{\ge 2})$ agit comme un foncteur d'abstraction associant à chaque entier un **type multiplicatif** finiment représentable. Chaque classe d'équivalence ($A \sim B \iff \text{Racines}(A) = \text{Racines}(B)$) constituant un invariant clos par produit ($\text{Racines}(A \cdot B) = \text{Racines}(A)$ pour les composés d'une même classe), un analyseur statique peut inférer et garantir des propriétés de stabilité multiplicative au niveau des types, sans évaluer ni factoriser les valeurs numériques à l'exécution.

* **Structures de données et mémoire générative en calcul symbolique :** Là où l'encodage binaire ou décimal compresse un produit en un scalaire opaque — obligeant à payer le coût algorithmique de la factorisation pour en retrouver les constituants —, la représentation d'un entier par le couple $(\text{Racines}(N), \text{résidu})$ préserve sa **mémoire structurelle**. Dans un moteur de calcul symbolique ou incrémental, cette structure favorise les opérations algébriques directes (tests d'invariance de famille, extraction du repère $R$, détection de facteurs communs entre composés par intersection d'ensembles finis) sans basculer vers une arithmétique multiprécision coûteuse.


## 6. De la théorie $\mathcal{S}_\mu$ à l'architecture logicielle : arithmétique morphologique sans division euclidienne

### 1. Périmètre fonctionnel : ce que fait l'application

L'application présentée est un **moteur d'arithmétique rationnelle exacte** fondé sur la théorie $\mathcal{S}_\mu$ et implémenté en Java selon l'architecture **Clprolf**. Elle permet de manipuler des entiers strictement positifs ($\mathbb{N}^*$) et des fractions irréductibles à partir d'entiers bruts, sans jamais recourir aux opérateurs de division euclidienne (`/` et `%`) ni évaluer de grands produits intermédiaires.

Concrètement, le système assure quatre fonctions principales :

1. **Ancrage génératif d'entiers bruts (`SmuNetworkStore`) :** À partir de simples entiers (`long`), le réseau découvre par propagation multiplicative leur première racine générative $r_1$ et leur premier co-facteur $c_1$, puis cristallise leur décomposition sous forme de **strates canoniques emboîtées** (`SmuNumber`).
2. **Simplification morphologique de fractions (`simplify`) :** Qu'elle reçoive deux entiers bruts ou une fraction déjà structurée (`SmuFraction`), l'application réduit la fraction à sa forme irréductible en croisant les ensembles de racines de ses strates et en opérant des scissions orthogonales — annulant d'un seul geste des blocs entiers de facteurs communs.
3. **Composition rationnelle sans débordement intermédiaire (`multiply`) :** La multiplication s'effectue par simple juxtaposition et re-condensation des strates, sans calculer les produits numériques des numérateurs ou dénominateurs.
4. **Traçabilité structurelle pas à pas (`traceMode`) :** L'application expose chaque transformation interne (scissions de strates, racines communes annulées, exposants résiduels et re-canonisation), rendant observable la mécanique morphologique qui remplace le calcul arithmétique classique.

L'enjeu de cette réalisation n'est pas de rivaliser en vitesse brute avec les instructions arithmétiques câblées des processeurs, mais de démontrer comment le **typage structurel intrinsèque** des nombres dans $\mathcal{S}_\mu$ se projette naturellement dans un langage à typage statique pour produire une arithmétique exacte, expressive et exempte de division.

---

### 2. Structuration architecturale avec Clprolf

L'implémentation Java s'appuie sur **Clprolf** (*Clear PROgramming Language and Framework*), un DSL embarqué (EDSL) architectural léger qui agit comme une couche intermédiaire entre la programmation orientée objet classique et les macro-architectures. Clprolf étend le langage hôte au moyen d'annotations déclaratives vérifiées statiquement par ArchUnit, tout en conservant un code 100 % pur Java.

---

### 3. Architecture logicielle et traduction structurelle du modèle $\mathcal{S}_\mu$

L'implémentation de référence du moteur $\mathcal{S}_\mu$ ne repose pas sur une optimisation de l'arithmétique classique, mais sur une traduction directe des invariants structurels de la théorie en structures de données et en opérations combinatoires. En substituant à la manipulation de grandeurs numériques opaques une mécanique des formes génératives, l'architecture élimine intégralement le recours aux opérateurs de division euclidienne (`/` et `%`) ainsi que le calcul de produits intermédiaires.

#### 1. Genèse récursive par première racine et premier co-facteur

Sur le plan théorique, tout entier composé $n \in \mathbb{N}^*$ émerge de la propagation multiplicative à partir de sa première racine générative $r_1$ — identifiée à son plus petit diviseur premier — et de son premier co-facteur $c_1$ (strictement inférieur à $n$), déjà atteint plus tôt dans le processus génératif.

Dans le composant de mémorisation (`SmuNetworkStore`), ce théorème se traduit par une double économie mémoire et calculatoire :

* **Indexation minimale par couple $(r_1, c_1)$ :** Le réseau ne stocke pas de listes explicites de facteurs pour chaque entier. Chaque nœud composé est entièrement déterminé par la référence à sa première racine $r_1$ et à son co-facteur immédiat $c_1$.
* **Héritage structurel en $O(1)$ :** La forme canonique de $c_1$ étant déjà cristallisée dans le réseau, celle de $n$ s'obtient instantanément par héritage de la structure de $c_1$ et insertion d'une occurrence de $r_1$, sans boucle de factorisation ni division d'essai.

#### 2. Strates canoniques emboîtées comme représentation mémoire

 La théorie $\mathcal{S}_\mu$ caractérise tout entier par une suite unique de repères sans facteur carré $R_1, R_2, \dots, R_m$ strictement emboîtés ($R_{i+1} \subset R_i$), chacun associé à un niveau d'exposant $k_i$, suivie d'un surplus final non composé $s$ ($1$ ou premier). Afin de manipuler tous les entiers (y compris les nombres premiers et l'élément neutre $1$) sous une structure de données homogène, l'implémentation adopte la convention de représentation évoquée en Section 4 : un éventuel surplus final premier $s = p$ est encodé comme une strate unitaire $p^1$ ($R_{m+1} = p$, $k_{m+1} = 1$), tandis que l'élément neutre $1$ correspond à une liste vide de strates.


Contrairement à une décomposition classique en facteurs premiers qui atomise l'entier en couples indépendants `(premier, exposant)`, l'entité `SmuNumber` modélise chaque strate comme un **bloc bidimensionnel** (largeur : l'ensemble des racines $R_i$ ; hauteur : l'exposant $k_i$) :
 * **Compression selon la richesse structurelle :** La taille mémoire d'un entier dépend uniquement du nombre d'*exposants distincts* et non du nombre total de facteurs premiers. Un produit tel que $(2 \cdot 3 \cdot 5)^{10}$ occupe une unique strate ($30^{10}$).
 * **Invariant canonique garanti par construction :** L'emboîtement strict est maintenu en interne lors de chaque assemblage (`canonicalize`), interdisant toute représentation dégénérée ou redondante dans le moteur.


#### 3. Multiplication par juxtaposition et simplification par scission orthogonale

Une fois les entiers inscrits dans le réseau sous forme de strates canoniques, les opérations rationnelles dans `SmuEngineImpl` deviennent purement morphologiques :

| Résultat théorique $\mathcal{S}_\mu$ | Traduction logicielle | Gain algorithmique |
| --- | --- | --- |
| **Genèse par propagation** ($n = r_1 \cdot c_1$) | Chaînage $(r_1, c_1)$ dans `SmuNetworkStore` | Suppression totale des opérateurs `/` et `%` ; empreinte mémoire minimale |
| **Emboîtement canonique** ($R_{i+1} \subset R_i$) | Objet `Stratum` soudant les racines de même multiplicité | Complexité bornée par le nombre de strates et non par le nombre de facteurs |
| **Associativité des strates** | Multiplication par simple concaténation et re-condensation | Aucun produit intermédiaire évalué ; immunité contre les débordements d'entiers |
| **Orthogonalité des bases** | Simplification par intersection (`retainAll`) et scission (`splitStratum`) | Annulation par blocs entiers $(r_a \cdots r_b)^k$ en une seule passe |

Lors de la multiplication de deux fractions, le moteur se borne à juxtaposer les listes de strates des numérateurs et des dénominateurs avant de les ré-emboîter. Lors de la simplification, l'intersection des ensembles de racines (`commonRoots`) et le calcul de la hauteur commune $k_{\text{annulé}} = \min(e_{\text{num}}, e_{\text{den}})$ permettent d'extraire d'un seul geste un bloc multifactoriel complet, ne laissant subsister que les résidus orthogonaux (racines épargnées et exposant excédentaire).

---

### 4. Illustration algorithmique : réduction morphologique dans `SmuEngineImpl`

L'extrait ci-dessous illustre la traduction directe de la scission orthogonale en Java. Aucune valeur numérique n'est calculée : le moteur croise uniquement les ensembles de racines des strates du numérateur et du dénominateur jusqu'à épuisement des facteurs communs, puis rétablit l'emboîtement canonique via `canonicalize`.

```java

    @Override
    public SmuFraction simplify(SmuFraction fraction) {
        Objects.requireNonNull(fraction, "The fraction cannot be null");

        List<Stratum> num = new ArrayList<>(fraction.numerator().strata());
        List<Stratum> den = new ArrayList<>(fraction.denominator().strata());

        int step = 0;
        if (traceMode) {
            System.out.println("[S_mu Trace] Start : (" + formatStrata(num) + ") / (" + formatStrata(den) + ")");
        }

        boolean modified;
        do {
            modified = false;
            outerLoop:
            for (int i = 0; i < num.size(); i++) {
                Stratum sNum = num.get(i);
                for (int j = 0; j < den.size(); j++) {
                    Stratum sDen = den.get(j);

                    Set<Long> commonRoots = new TreeSet<>(sNum.roots());
                    commonRoots.retainAll(sDen.roots());

                    if (!commonRoots.isEmpty()) {
                        int kCancelled = Math.min(sNum.exponent(), sDen.exponent());

                        List<Stratum> numResidues = splitStratum(sNum, commonRoots, kCancelled);
                        List<Stratum> denResidues = splitStratum(sDen, commonRoots, kCancelled);

                        step++;
                        if (traceMode) {
                            System.out.println("[S_mu Trace] Step " + step + " : "
                                    + sNum + " vs " + sDen
                                    + " | common=" + commonRoots + " (k=" + kCancelled + ")"
                                    + " -> residues num=" + (numResidues.isEmpty() ? "Ø" : numResidues)
                                    + ", den=" + (denResidues.isEmpty() ? "Ø" : denResidues));
                        }

                        num.remove(i);
                        num.addAll(i, numResidues);

                        den.remove(j);
                        den.addAll(j, denResidues);

                        if (traceMode) {
                            System.out.println("             State  : (" + formatStrata(num) + ") / (" + formatStrata(den) + ")");
                        }

                        modified = true;
                        break outerLoop;
                    }
                }
            }
        } while (modified);

        SmuFraction result = new SmuFraction(canonicalize(num), canonicalize(den));
        if (traceMode) {
            System.out.println("[S_mu Trace] Canonical (" + step + " split(s)) : " + result);
        }
        return result;
    }

```

### 5. Borne du réseau et grandeur générative : le traitement des grands entiers

Dans les applications pratiques du calcul exact — telles que l'algèbre symbolique, la combinatoire ou les probabilités —, les très grands entiers ne surgissent presque jamais sous forme brute, mais sont construits par produits, puissances ou factorielles à partir de petits facteurs élémentaires. Dès lors, la borne supérieure du réseau (`max`) ne limite que la taille de ces briques de base, et non l'échelle des nombres manipulés par le moteur. Comme tout système de numération, $\mathcal{S}_\mu$ donne un accès complet à la grandeur, mais en substituant une *génération multiplicative* à la *génération additive* des systèmes positionnels. Là où un codage binaire classique (de type `BigInteger`) engendre le nombre comme une somme de puissances d'une base externe — ce qui impose de matérialiser chaque rang en mémoire ($\log_2 N$) —, un `SmuNumber` engendre cette même grandeur par produit de ses propres repères sans facteur carré ($R_j^{k_j}$), avec une empreinte mémoire dépendant uniquement du nombre d'*exposants distincts*.

Avant même toute opération rationnelle, la simple **multiplication directe de deux `SmuNumber`** illustre ce gain d'échelle :

* **Affranchissement de tout débordement scalaire :** Deux entiers issus du réseau peuvent être multipliés en chaîne bien au-delà de `Long.MAX_VALUE` sans jamais provoquer de dépassement de capacité tant que `value()` n'est pas invoquée.
* **Coût indépendant de l'ordre de grandeur :** Multiplier deux entiers revient à fusionner leurs ensembles de racines et à additionner leurs exposants, sans jamais exécuter de multiplication bit à bit sur des milliers de chiffres. Une grandeur astronomique telle que $(2 \cdot 3 \cdot 5)^{10\,000}$ se réduit ainsi à une unique strate de quelques dizaines d'octets.
* **Conservation immédiate de la structure :** Contrairement à un produit positionnel qui efface la mémoire de ses diviseurs, le produit de deux `SmuNumber` livre instantanément un entier déjà organisé en strates canoniques emboîtées — permettant d'en lire directement le socle sans facteur carré, le surplus ou les racines $k$-ièmes exactes, avant même d'enchaîner d'éventuelles simplifications de fractions sans allocation de tampons intermédiaires.

---


### 6. La division comme duale de la simplification

Dans cette architecture, la division n'exige aucun algorithme spécifique : elle s'identifie directement à la simplification de fraction. Diviser deux entiers $A$ et $B$ revient à former le rapport $A / B$ puis à lui appliquer l'opérateur `simplify` par scission orthogonale des strates. Lorsque $B$ divise exactement $A$, toutes les strates du dénominateur sont absorbées — laissant un dénominateur vide égal à l'élément neutre $1$ — et le numérateur livre immédiatement le quotient entier déjà structuré, sans division euclidienne. Dans le cas général, le même mécanisme produit la fraction irréductible sans calcul de PGCD, tandis que la division de deux rationnels se ramène à multiplier le dividende par la fraction inversée du diviseur. La multiplication et la division forment ainsi deux opérations parfaitement symétriques : la première fusionne les strates par addition d'exposants, la seconde les scinde par soustraction.

---

### 7. Dépassement des plafonds de la représentation positionnelle : arithmétique exacte au-delà de `BigInteger`

En Java, la classe `BigInteger` possède une limite dure fixée par sa spécification interne (`MAX_MAG_LENGTH`) : elle ne peut pas représenter d'entier nécessitant plus de $2^{31} - 1$ bits (soit environ **646 millions de chiffres décimaux**). Au-delà, la JVM lève immédiatement une `ArithmeticException: BigInteger would overflow supported range`.

Un nombre aussi simple que **$30^{1\,000\,000\,000}$** (soit $(2 \cdot 3 \cdot 5)^{10^9}$) franchit largement cette barrière :

* **Taille réelle :** $\log_2(30) \times 10^9 \approx 4,91 \times 10^9\text{ bits}$, soit près de **1,48 milliard de chiffres décimaux** (plus du double de la capacité maximale de `BigInteger`, et environ 613 Mo de mémoire brute rien que pour stocker ses bits).
* **Représentation dans $\mathcal{S}_\mu$ :** Une unique strate `Stratum(30L, 1_000_000_000)`, qui occupe **12 octets** en mémoire (un `long` et un `int`) et reste manipulable instantanément par le moteur.

### Démonstration en test unitaire (`SmuEngineImplTest`)

Ce test montre à la fois le refus de `BigInteger` et la capacité d'`SmuEngine` à multiplier et simplifier ces grandeurs hors normes de manière exacte :

```java
   @Test
    @DisplayName("Beyond BigInteger limit: exact arithmetic on 30^1_000_000_000 (~1.48 billion digits)")
    void shouldHandleNumbersExceedingBigIntegerSupportedRange() {
        SmuNetworkStore store = new SmuNetworkStoreImpl(100);
        int oneBillion = 1_000_000_000;

        // 1. BigInteger fails immediately (exceeds the supported 2^31 - 1 bit limit)
        assertThrows(
                ArithmeticException.class,
                () -> BigInteger.valueOf(30).pow(oneBillion)
        );

        // 2. Direct structural ingestion via SmuNetworkStore + pow() in O(m)
        SmuNumber n30Pow = engine.pow(store.get(30), oneBillion);
        SmuNumber n6Pow = engine.pow(store.get(6), oneBillion);

        // 3. Exact multiplication and division without ever materializing billions of digits
        SmuNumber product = engine.multiply(n30Pow, n6Pow);
        SmuFraction quotient = engine.divide(n30Pow, n6Pow);

        assertAll(
                () -> assertEquals("30^1000000000 · 6^1000000000", product.toString()),
                () -> assertTrue(quotient.isInteger()),
                () -> assertEquals("5^1000000000", quotient.numerator().toString())
        );
    }
```


Ce cas illustre parfaitement le changement d'échelle : le quotient $\frac{30^{10^9}}{6^{10^9}} = 5^{10^9}$ manipule deux entiers de plus d'un milliard de chiffres pour livrer un résultat de près de 700 millions de chiffres en quelques nanosecondes, alors même qu'aucun des trois termes ne tient dans un `BigInteger`.

### 8. Invariance de la forme canonique par exponentiation

Soit $N \ge 2$ un entier écrit sous sa forme canonique stratifiée $N = \prod_{i=1}^{m} R_i^{k_i}$, où chaque socle $R_i > 1$ est sans facteur carré, les supports premiers vérifient l'emboîtement strict $R_{i+1} \subset R_i$, et $k_i \ge 1$ pour tout $i \in \{1, \dots, m\}$. Pour tout exposant entier $e \ge 1$, l'écriture canonique de $N^e$ dans $\mathcal{S}_\mu$ est donnée directement par :


$$N^e = \prod_{i=1}^{m} R_i^{e \cdot k_i}$$


sans passage par l'état de transit premier ni re-stratification.

**Démonstration.**

1. *Égalité algébrique :* Par commutativité et associativité de la multiplication dans $\mathbb{N}^*$, $\left(\prod_{i=1}^{m} R_i^{k_i}\right)^e = \prod_{i=1}^{m} \left(R_i^{k_i}\right)^e = \prod_{i=1}^{m} R_i^{e \cdot k_i}$.
2. *Invariant structurel des socles :* La suite des bases $(R_1, \dots, R_m)$ étant inchangée, chaque $R_i$ demeure sans facteur carré et la chaîne d'inclusion stricte $R_{i+1} \subset R_i$ est intégralement préservée.
3. *Positivité des exposants :* Comme $k_i \ge 1$ et $e \ge 1$, chaque exposant mis à l'échelle vérifie $e \cdot k_i \ge 1$.

Par unicité de la décomposition stratifiée dans $\mathcal{S}_\mu$, le produit $\prod_{i=1}^{m} R_i^{e \cdot k_i}$ constitue l'unique forme canonique de $N^e$. $\blacksquare$

**Corollaire opératoire (Découplage entre grandeur et coût de calcul).**
Contrairement à la multiplication générale — qui croise des supports premiers distincts et impose une re-stratification —, l'exponentiation agit comme une homothétie verticale des strates en complexité $\mathcal{O}(m)$, indépendante de la valeur de $e$ et de la taille binaire de $N^e$. Couplée à une table de mantisses précalculées en $\mathcal{O}(1)$ (`SmuNetworkStore`), cette propriété permet d'instancier directement des grandeurs exponentielles arbitraires avant de les soumettre à l'élimination exacte par strates (`divide`).

> **Instanciation directe de grandeurs astronomiques via `pow()`.**
> Sur le plan logiciel, l'invariance de la forme canonique par exponentiation offre un mécanisme d'entrée direct pour les entiers de très grande taille, contournant toute matérialisation positionnelle ou factorisation à la volée. En associant la table précalculée `SmuNetworkStore` (accès en $\mathcal{O}(1)$ aux strates d'une mantisse $b$) à l'opérateur `SmuEngine.pow(store.get(b), e)` (mise à l'échelle linéaire des exposants en $\mathcal{O}(m)$), une grandeur de la forme $b^e$ est instanciée sous forme canonique en temps quasi constant, quelle que soit la valeur de $e$, puis immédiatement exploitable par les opérateurs multiplicatifs et de division exacte (`multiply`, `divide`).

---

### 9. Application aux factorielles et aux rapports combinatoires

Au-delà des puissances isolées, la représentation $\mathcal{S}_\mu$ s'applique naturellement au calcul exact de factorielles et de coefficients combinatoires. Une factorielle $n! = \prod_{i=2}^{n} i$ s'assemble par multiplications stratifiées successives à partir des entiers précalculés en $\mathcal{O}(1)$ dans `SmuNetworkStore`, sans jamais matérialiser ses chiffres décimaux. Cette construction opère une compression structurelle immédiate : tous les facteurs premiers compris dans l'intervalle $]\lfloor n/2 \rfloor, n]$ partagent l'exposant $1$ et se regroupent au sein d'un même socle sans facteur carré $R_1$. Sur le plan opératoire, l'évaluation d'un coefficient binomial $\binom{n}{k} = \frac{n!}{k!(n-k)!}$ ne requiert plus d'entrelacer multiplications et divisions pour contenir la croissance des résultats intermédiaires : le numérateur et le dénominateur sont instanciés indépendamment sous forme canonique, puis réduits en un bloc par élimination exacte des strates communes (`divide`). Dans l'implémentation de référence utilisant des identifiants de socles `reference` codés sur 64 bits signés (`long`), ce mécanisme traite directement des grandeurs telles que $50!$ (65 chiffres décimaux, bien au-delà de la capacité des types primitifs) et restitue la valeur exacte $\binom{50}{25} = 126\,410\,606\,437\,752$.

---

### 10. Dualité ensembliste : PGCD et PPCM par strates

Dans $\mathcal{S}_\mu$, tout entier strictement positif s'écrit sous forme d'une suite décroissante de strates sans facteur carré $S_1 \supseteq S_2 \supseteq \dots \supseteq S_k$, où chaque strate associe un ensemble fini de racines premières à une épaisseur (exposant). Cette structure transforme le calcul du PGCD et du PPCM en deux opérations ensemblistes strictement symétriques, exécutées niveau par niveau :

* **Le PGCD comme intersection :** À chaque hauteur de strate, on ne conserve que les racines communes aux deux opérandes ($S_{A, i} \cap S_{B, i}$), extrayant ainsi le noyau multiplicatif partagé.
* **Le PPCM comme union (composition) :** À chaque hauteur de strate, on réunit les racines présentes dans l'un ou l'autre des opérandes ($S_{A, i} \cup S_{B, i}$). Les racines disjointes se composent directement au sein d'une même strate, puis deux strates consécutives devenues identiques fusionnent en additionnant leurs exposants.

**Exemple comparatif sur $12$ et $18$ :**
* Décomposition canonique : $12 = (2 \cdot 3)^1 \cdot 2^1$ et $18 = (2 \cdot 3)^1 \cdot 3^1$.
* **$\text{PGCD}(12, 18)$ :** Intersection au niveau 1 : $\{2, 3\} \cap \{2, 3\} = \{2, 3\}$ ; au niveau 2 : $\{2\} \cap \{3\} = \emptyset$. Résultat : $6^1 = 6$.
* **$\text{PPCM}(12, 18)$ :** Union au niveau 1 : $\{2, 3\} \cup \{2, 3\} = \{2, 3\}$ ; au niveau 2 : $\{2\} \cup \{3\} = \{2, 3\}$. Les deux strates consécutives identiques fusionnent immédiatement en $(2 \cdot 3)^2 = 6^2 = 36$, sans jamais matérialiser le produit intermédiaire $12 \times 18 = 216$.

Sur le plan algorithmique, les deux opérations s'exécutent en une seule passe synchronisée à deux pointeurs sur les listes de strates, en complexité $O(m_A + m_B)$ indépendante de la grandeur numérique des opérandes (par exemple, $\text{PPCM}(30^{10^9}, 6^{10^9}) = 30^{10^9}$ en temps constant).

---

### 11. Addition et soustraction hybrides via le réseau

Une représentation purement multiplicative ne peut pas évaluer directement une somme irréductible de deux grands entiers premiers entre eux (telle que $2^{10^9} + 3^{10^9}$), car l'addition brise la structure en facteurs et fait émerger de nouveaux nombres premiers absents des opérandes initiaux comme de leur produit. En revanche, dans les calculs rationnels courants, les termes partagent presque toujours d'importants blocs multiplicatifs.

Plutôt que d'abandonner la forme stratifiée dès qu'une addition ou une soustraction apparaît, le moteur `SmuEngine` exécute un **pipeline hybride en trois étapes** qui isole l'opération additive sur le plus petit résidu possible :

1. **Alignement et extraction structurelle dans $\mathcal{S}_\mu$ :** Pour calculer $\frac{A}{B} \pm \frac{C}{D}$, le moteur détermine le dénominateur commun $L = \text{PPCM}(B, D)$ par union des strates, ajuste les numérateurs sans développer leurs exposants, puis factorise leur noyau commun $G = \text{PGCD}(\text{num}_1, \text{num}_2)$ en $O(m)$.
2. **Pont scalaire sur les résidus premiers entre eux :** Seuls les quotients réduits $u = \text{num}_1 / G$ et $v = \text{num}_2 / G$ (désormais premiers entre eux) basculent en arithmétique scalaire 64 bits pour évaluer $u + v$ (ou $u - v$, en vérifiant $u > v$ afin de rester dans $\mathbb{Q}_{>0}$).
3. **Réingestion via le `SmuNetworkStore` :** Tant que le résidu $u \pm v$ reste dans la borne du graphe précalculé (par exemple $\le 1\,500\,000$), l'appel `store.get(u ± v)` lui restitue immédiatement sa décomposition en strates en $\mathcal{O}(1)$ ; au-delà de `max` mais tant qu'il tient dans un entier signé 64 bits (`long`), il bascule vers un repli arithmétique (`decomposeOutOfNetwork`) qui factorise ce seul résidu par divisions d'essai et reconstruit sa forme canonique (`SmuNumber.fromPrimeFactorization`). Le moteur remultiplie ensuite ce bloc au facteur massif $G$ et simplifie la fraction obtenue face à $L$.

**Exemple à l'échelle astronomique :**
$$\frac{5 \cdot 35^{10^9}}{12} + \frac{7 \cdot 35^{10^9}}{18} = 35^{10^9} \cdot \left(\frac{3 \cdot 5 + 2 \cdot 7}{6^2}\right) = \frac{35^{10^9} \cdot 29^1}{6^2}$$
Le facteur $35^{10^9}$ (plus d'un milliard de chiffres en écriture décimale) n'est jamais matérialisé : l'addition scalaire ne porte que sur $15 + 14 = 29$, immédiatement réinjecté dans le réseau.

**Dégradation gracieuse à la frontière :** Dans l'implémentation de référence, le franchissement de la table précalculée `max` est d'abord absorbé à moindre coût par `decomposeOutOfNetwork` sur tout résidu tenant sur 64 bits (bien que la factorisation d'essai devienne coûteuse pour un très grand nombre premier proche de `Long.MAX_VALUE`). En revanche, dès que les résidus réduits $u$, $v$ ou leur somme/différence dépassent la capacité 64 bits signée (`Long.MAX_VALUE`, comme dans $2^{10^9} + 3^{10^9}$, où $G = 1$ laisse les deux puissances intactes), le pont scalaire échoue proprement par `ArithmeticException` avant tout calcul massif, signalant le seuil où passer le relais à une représentation classique (positionnelle ou symbolique).

---

### 12. Nombres mixtes et multiplication distributive (`SmuMixedEngine`)

En marge du cœur sans division euclidienne, l'implémentation logicielle propose une couche de confort optionnelle (`SmuMixedNumber` / `SmuMixedEngine`) qui sépare un rationnel strictement positif en une partie entière `SmuNumber` et une partie fractionnaire propre réduite `SmuFraction` ($< 1$), chacune pouvant être absente (`null`) mais jamais les deux afin de préserver l'exclusion de $0$ hors de `SmuNumber`. Si la *conversion* d'une fraction impropre arbitraire réintroduit une division euclidienne dans le pont scalaire 64 bits (et reste donc bornée comme le pont additif de la section précédente), conserver cette séparation entier/fraction permet en revanche de **retarder l'élargissement des résidus** lors d'une multiplication par distributivité :


$$(I_1 + F_1)(I_2 + F_2) = \underbrace{I_1 \cdot I_2}_{\text{100\,\% }\mathcal{S}_\mu} + \underbrace{(I_1 \cdot F_2 + I_2 \cdot F_1)}_{\text{termes croisés}} + \underbrace{F_1 \cdot F_2}_{\text{100\,\% }\mathcal{S}_\mu,\; <\,1}$$

Les blocs $I_1 \cdot I_2$ et $F_1 \cdot F_2$ demeurent purement multiplicatifs (avec $F_1 \cdot F_2 < 1$ automatiquement propre), les termes croisés sont sommés via `SmuEngine.add` *avant* découpage afin de préserver leur PGCD commun, et la retenue finale vers la partie entière est strictement bornée à $0$ ou $1$.

#### Démonstration en test unitaire (`SmuMixedEngineTest`)

Sur $(1\,000\,000 + \frac{1}{3})(1\,000\,000 + \frac{2}{3})$ avec une table précalculée à `1_500_000`, repasser en fractions impropres via `toFraction` déclenche deux additions dont les résidus irréductibles — `3_000_001` (pour $3\,000\,000 + 1$) et `1_500_001` (après factorisation de $2$ dans $3\,000\,000 + 2$) — dépassent la borne de la table. La distributivité reste intégralement dans le réseau précalculé en n'interrogeant que les résidus `3` (somme des termes croisés, qui se simplifie exactement en $10^6$) et `1_000_001` (recomposition $10^6 \cdot (10^6 + 1)$) :

```java
@Test
@DisplayName("Distributive multiplication keeps residues inside the precomputed network")
void shouldMultiplyLargeMixedNumbersViaDistributivity() {
    SmuNetworkStore store = new SmuNetworkStoreImpl(1_500_000);
    SmuEngine engine = new SmuEngineImpl(new SmuEngineWorkerImpl(store), false);
    SmuMixedEngine mixedEngine = new SmuMixedEngineImpl(engine, store);

    // (1_000_000 + 1/3) * (1_000_000 + 2/3) = 1_000_001_000_000 + 2/9
    // Improper fractions yield residues 3_000_001 and 1_500_001 (> 1_500_000).
    // Distributivity only queries residues 3 and 1_000_001 inside the precomputed table.
    SmuMixedNumber x = new SmuMixedNumber(store.get(1_000_000), store.fraction(1, 3));
    SmuMixedNumber y = new SmuMixedNumber(store.get(1_000_000), store.fraction(2, 3));

    SmuMixedNumber result = mixedEngine.multiply(x, y);

    assertAll(
            () -> assertEquals(1_000_001_000_000L, result.integerPart().toExactLong()),
            () -> assertEquals(2L, result.fractionalPart().numerator().toExactLong()),
            () -> assertEquals(9L, result.fractionalPart().denominator().toExactLong())
    );
}
```

### 13. Positionnement théorique : entre numération positionnelle et calcul formel

Sur le plan théorique, le modèle $\mathcal{S}_\mu$ occupe une position singulière à l'intersection de deux paradigmes habituellement disjoints : les systèmes de numération positionnels et les moteurs de calcul formel (CAS). D'une part, les écritures positionnelles classiques garantissent l'**unicité canonique** de la représentation de chaque entier, mais reposent sur une génération *additive* à partir d'une base externe qui rend la structure multiplicative opaque et impose la matérialisation explicite des chiffres. D'autre part, les moteurs de calcul formel préservent la **lisibilité multiplicative** en manipulant des expressions symboliques non évaluées, mais au prix d'une perte de canonicité : un même entier y admet une infinité d'arbres syntaxiques distincts (tels que $18$, $2 \cdot 9$ ou $2 \cdot 3^2$), dont l'équivalence dépend de règles heuristiques de réécriture et d'une représentation interne qui demeure binaire. Le cadre $\mathcal{S}_\mu$ réunit les propriétés structurelles de ces deux approches en instituant un véritable **système de représentation numérique canonique à génération multiplicative** : chaque entier $N \ge 2$ possède une écriture stratifiée unique $\prod_{i=1}^{m} R_i^{k_i}$ ($R_{i+1} \subset R_i$), permettant une arithmétique multiplicative déterministe et exacte directement sur l'anatomie intrinsèque du nombre, sans heuristique symbolique ni explosion mémoire.

---


### 14. Synthèse de l'apport logiciel

En substituant à la divisibilité réflexive une grammaire relationnelle fondée sur l'extraction des racines strictes, le modèle $\mathcal{S}_\mu$ déplace le regard porté sur les entiers naturels : la décomposition en facteurs premiers n'y joue plus le rôle de forme canonique ultime, mais celui d'un simple état de transit au profit d'une anatomie stratifiée ($n = s \cdot R^k$) organisée en socles sans facteur carré strictement emboîtés ($R_{i+1} \subset R_i$).

Cette architecture débouche sur un véritable format de représentation numérique qui éclaire la complémentarité fondamentale entre deux modes de génération de la grandeur. Les systèmes positionnels classiques engendrent le nombre de façon *additive* à partir d'une base externe : ils rendent l'addition irréductible et la comparaison directe d'ordres de grandeur immédiates, au prix d'une opacité complète vis-à-vis des diviseurs et d'un encombrement mémoire proportionnel au nombre de chiffres. À l'inverse, le format stratifié de $\mathcal{S}_\mu$ engendre la grandeur de façon *multiplicative* à partir des repères intrinsèques du nombre : s'il délègue l'addition de résidus premiers entre eux à un pont scalaire borné par le réseau, il excelle dès que la structure multiplicative prime, permettant de multiplier directement des entiers sans débordement tout en conservant immédiatement leur anatomie en strates, leurs racines $k$-ièmes exactes et la compacité des puissances élevées.

L'implémentation de référence `SmuEngine` montre que ces principes se traduisent directement en une mécanique logicielle opérationnelle, capable d'assembler de grands produits d'entiers (`SmuNumber`), d'en extraire le PGCD et le PPCM par simple intersection ou union ensembliste de strates, et d'opérer sur les rationnels en boîte blanche — y compris lors d'additions et de soustractions factorisées au préalable — sans recourir à la division euclidienne. Sans prétendre supplanter l'arithmétique positionnelle dans ses usages courants, cette représentation offre un avantage calculatoire concret dès que l'on manipule de grandes structures multiplicatives — en combinatoire, en calcul formel exact ou dans les chaînes de rapports probabilistes — en évitant à la fois de matérialiser des entiers intermédiaires géants et d'exécuter de coûteux calculs de PGCD sur des milliers de chiffres.

---

## 7. Intemporalité, Mémoire Structurelle et Conclusion

### Approche déclarative statique face aux constructions séquentielles

L'arithmétique de Peano repose sur une approche purement **fonctionnelle** et générative : la fonction successeur $S(n) = n + 1$ (tout comme l'addition et la multiplication définies récursivement comme des fonctions) engendre la suite des entiers sans conserver de mémoire de leur composition multiplicative. De même, le crible d'Ératosthène opère par élimination séquentielle amnésique : dès qu'un composé comme $6$ est rayé par $2$, il est écarté et ignoré lors du passage de $3$, effaçant la trace de ses autres facteurs. C'est parce que les composés sont ainsi écartés lors du tri qu'il devient nécessaire de recourir ensuite à un second processus — la décomposition en facteurs premiers par divisions successives — pour retrouver *a posteriori* leurs facteurs.

À l'inverse, $\mathcal{S}_{\mu}$ envisage le réseau multiplicatif dans son état achevé et intemporel, sans exécution séquentielle ni division. Chaque racine projette l'intégralité de ses multiples stricts par accumulation conservative dans l'ensemble $\text{MultiplesStricts}$, sans effacer les marquages existants : le nombre $6$ conserve simultanément ses deux racines dans l'image finie $\text{Racines}(6) = \{2, 3\}$. Les deux propriétés émergent ainsi d'un même cadre relationnel : les **lacunes** ($\text{Racines}(N) = \emptyset$, les entiers qui ne sont produits par aucune multiplication) caractérisent les nombres premiers, tandis que les **images finies non vides** ($\text{Racines}(N) = \{d_1, \dots, d_n\}$) fixent directement la décomposition racinaire canonique de chaque entier composé.

### Conclusion

Dans $\mathcal{S}_{\mu}$, le réseau multiplicatif est strictement plat : chaque racine $x$ projette directement l'ensemble infini de ses multiples $x \cdot y$ (via ses co-facteurs $y \in \mathbb{N}_{\ge 2}$) sur la trame additive, tandis que la fonction duale $\text{Racines}$ associe en retour à chaque entier donné $N$ un ensemble fini unique de racines. Ce qui rend la distribution des nombres premiers irrégulière en apparence n'est pas un empilement de couches, mais la simple superposition de ces marquages multiplicatifs réguliers sur la progression additive ($+1$).

En détachant la multiplication de sa seule portée calculatoire pour en dégager l'architecture relationnelle sur $\mathbb{N}_{\ge 2}$, $\mathcal{S}_{\mu}$ formalise directement la grammaire du réseau multiplicatif. La fonction $\text{Racines} : \mathbb{N}_{\ge 2} \to \mathcal{P}_{\text{fini}}(\mathbb{N}_{\ge 2})$ y associe à tout entier un objet fini et exact : l'ensemble vide lorsque $N$ est premier (n'étant produit par aucune multiplication dans $\mathbb{N}_{\ge 2}$), et l'ensemble complet de ses racines distinctes lorsque $N$ est composé. L'extraction répétée du repère complet de ces racines sur les surplus composés successifs aboutit au **Théorème de Stratification Multiplicative**, qui dote chaque entier d'une écriture canonique unique en strates emboîtées $N = R_1^{k_1} \cdots R_m^{k_m} \cdot s$ (arrêtée naturellement sur un surplus $s$ égal à $1$ ou premier).

Ce socle mathématique et logique trouve ainsi son prolongement naturel en logique informatique et dans la représentation des données arithmétiques : en incarnant ces invariants sous forme de strates canoniques en mémoire (`SmuEngine`), $\mathcal{S}_{\mu}$ substitue à l'opacité des codages positionnels un format numérique canonique à génération multiplicative, capable de porter une arithmétique rationnelle exacte, sans division euclidienne et affranchie des plafonds des représentations en base fixe.

---

## Disponibilité du code

Le code source complet en Java ainsi que la suite de tests JUnit 5 de **SmuEngine** sont accessibles librement sur GitHub :  
[charleskoffler/math_s_mu — SmuEngine](https://github.com/charleskoffler/math_s_mu/tree/main/sources/java/SmuEngine)

## Références Bibliographiques

* **Cousot, P., & Cousot, R. (1977).** Abstract interpretation: a unified lattice model for static analysis of programs by construction or approximation of fixpoints. *Proceedings of the 4th ACM SIGACT-SIGPLAN Symposium on Principles of Programming Languages (POPL)*, 238–252.
* **Euclide (~300 av. J.-C.).** *Les Éléments*, Livres VII à IX (Arithmétique et théorie des nombres premiers).
* **Hardy, G. H., & Wright, E. M. (2008).** *An Introduction to the Theory of Numbers* (6e éd.). Oxford University Press.
* **Skolem, T. (1930).** Über einige Satzfunktionen in der Arithmetik. *Skrifter utgitt av Det Norske Videnskaps-Akademi i Oslo, I. Matematisk-Naturvidenskapelig Klasse*, 7, 1–28.
* **Koffler, S.** *Axiomatic Formalization of an Object-Oriented Software Topology and Static Domain Verification: The Clprolf Model*. Zenodo Preprint, [https://doi.org/10.5281/zenodo.24652696](https://doi.org/10.5281/zenodo.24652696).
* **Koffler, S. (2026).** *SmuEngine : Implémentation de référence en Java du modèle arithmétique stratifié $S_\mu$* [Logiciel]. GitHub. <https://github.com/charleskoffler/math_s_mu/tree/main/sources/java/SmuEngine>
