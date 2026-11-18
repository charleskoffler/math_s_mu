# Le Système Formel S_mu du Réseau Multiplicatif : Définition des Nombres Premiers par l'Indéductibilité Multiplicative

**Auteur :** Sabri KOFFLER / Chercheur Indépendant

**Version du document :** v1.9

* **Discipline principale :** Métamathématiques
* **Discipline secondaire :** Logique en informatique

**Mots-clés (FR) :** Métamathématiques, S_mu, Indéductibilité multiplicative, Réseau multiplicatif, Émergence négative des nombres premiers, Décomposition racinaire, Système formel relationnel, Logique du premier ordre, Logique déclarative, Invariants structurels

**Keywords (EN) :** Metamathematics, S_mu, Multiplicative irreducibility, Multiplicative network, Negative emergence of prime numbers, Root decomposition, Relational formal system, First-order logic, Declarative logic, Structural invariants


## Résumé (Abstract)

Cet article propose une formalisation déclarative et intemporelle de la qualification des nombres premiers au sein du système formel $\mathcal{S}_{\mu}$. Plutôt que d'envisager la multiplication dans sa seule dimension calculatoire et fonctionnelle, le système la considère comme une relation primitive déjà donnée sur le domaine $\mathbb{N}_{\ge 2}$. Sur ce socle relationnel, un multiple strict est défini comme un entier produit par la multiplication ($N = x \cdot y$ avec $x, y \in \mathbb{N}_{\ge 2}$, où $x$ est la racine et $y$ son co-facteur), et un nombre premier est défini négativement comme un entier qui n'est pas un multiple strict — autrement dit, un entier qui n'est pas produit par la multiplication dans ce domaine. L'antériorité de la multiplication lève toute circularité définitionnelle et fonde un réseau statique et plat. S'affranchissant de toute opération de division ou d'élimination destructrice, le prédicat relationnel $\text{MultiplesStricts}$ permet de définir une véritable fonction $\text{Racines} : \mathbb{N}_{\ge 2} \to \mathcal{P}_{\text{fini}}(\mathbb{N}_{\ge 2})$ qui associe à chaque entier donné $N$ un ensemble fini unique $\text{Racines}(N) = \{d_1, \dots, d_n\}$ : cet ensemble est vide ($\emptyset$) si et seulement si $N$ est premier, et constitue directement pour tout entier composé sa décomposition canonique racinaire plate en un seul niveau, sans exposant ni répétition de multiplicité.

## 1. Introduction et Délimitation Ontologique

Depuis les *Éléments* d'Euclide, la théorie des nombres qualifie traditionnellement les nombres premiers par une propriété intrinsèque liée à la divisibilité : un entier est premier s'il n'admet aucun autre diviseur que $1$ et lui-même. Plus tard, l'avènement de l'analyse complexe (via la fonction $\zeta$ de Riemann) et de l'informatique théorique a orienté la recherche vers la prédiction des densités ou l'optimisation procédurale de cribles temporels.

Plutôt que d'y voir des limites, nous proposons une **description complémentaire** articulée autour de deux axes essentiels de la conceptualisation arithmétique :

* **La perspective ontologique de la composition et l'antériorité de la multiplication :** Le Théorème Fondamental de l'Arithmétique énonce que tout entier supérieur à $1$ se décompose de manière unique en produit de facteurs premiers. Si la tradition mathématique qualifie volontiers les nombres premiers de « briques fondamentales » génératrices des entiers, l'arithmétique usuelle établit au préalable les **fonctions** de succession ($+1$) et de multiplication ($\cdot$) sur le domaine $\mathbb{N}$. Le système $\mathcal{S}_{\mu}$ prend explicitement pour socle cette multiplication déjà donnée : un multiple étant par définition un produit issu de la multiplication, un nombre premier s'y définit simplement comme un entier qui n'est pas produit par la multiplication sur $\mathbb{N}_{\ge 2}$.
* **La perspective structurelle, intemporelle et sans division :** Si la qualification des premiers est traditionnellement abordée à travers le filtre d'algorithmes déroulés dans le temps (boucles, instructions, filtrages par division ou élimination), un système formel gagne à s'affranchir du temps, de la division et de l'exécution pour poser une carte statique d'invariants.

L'objectif du système $\mathcal{S}_{\mu}$ est de poser la grammaire relationnelle du réseau multiplicatif à partir de l'antériorité de la multiplication, en définissant un nombre premier comme un entier qui n'est pas un multiple strict, et d'en déduire simultanément l'empreinte multiplicative exacte des entiers composés sous la forme d'une fonction finie bien définie.

> L'objectif de $\mathcal{S}_\mu$ n'est pas de remettre en cause la validité des définitions arithmétiques classiques, auxquelles il demeure pleinement compatible en extension, mais de proposer une **perspective structurelle complémentaire**. Là où l'approche traditionnelle privilégie la décomposition quantitative, le présent formalisme cherche à associer à chaque entier une **signature multiplicative unique et sans redondance** : un ensemble pur de racines génératrices ($\text{Racines}(N)$), dont chaque élément $x$ demeure indissociable de son **co-facteur** $y \in \mathbb{N}_{\ge 2}$ dans la relation générative $N = x \cdot y$, tout en isolant par l'ensemble vide ($\emptyset$) les entiers premiers qui constituent les sources irréductibles du domaine. Sans prétendre supplanter les outils classiques dans leurs usages habituels, cette réorganisation des primitives offre un cadre déclaratif plus direct dès lors qu'il s'agit d'identifier, de classer ou de relier les entiers selon leur structure générative plutôt que selon leur seule décomposition multiplicative.

---

## 2. Définition du Système Formel $\mathcal{S}_{\mu}$

Le système opère sur le domaine des entiers naturels $\mathbb{N}_{\ge 2}$ et considère la multiplication usuelle comme une relation primitive déjà donnée sur ce domaine. Il repose sur deux prédicats fondamentaux et un jeu épuré d'axiomes, sans recourir au symbole de division ($\div$), à l'opérateur modulo, à une relation d'ordre explicite pour les axiomes, ni à un axiome d'amorce. Les axiomes reposent tout de même, bien sûr, sur l'ensemble ordonné des entiers naturels, et en particulier le sous-ensemble à partir de 2.

### Alphabet et Prédicats

* $\text{EstPremier}(x)$ : Prédicat unaire affirmant que l'entier $x$ n'est pas un multiple strict (il n'est produit par aucune multiplication $a \cdot b$ avec $a, b \in \mathbb{N}_{\ge 2}$), tout en projetant sa marque sur l'ensemble de ses propres multiples stricts.
* $\text{MultiplesStricts}(N, x)$ : Prédicat binaire enregistrant la relation structurelle directe entre un entier composé $N$ — produit par la multiplication sous la forme $N = x \cdot y$ avec $x, y \in \mathbb{N}_{\ge 2}$ — et sa **racine** $x$, via son **co-facteur** $y$. Par construction du système, $N$ est un multiple strict de $x$ et $x$ est nécessairement premier.

### Axiomes de Structure Multiplicative

La structure relationnelle du domaine des entiers par la multiplication est régie par l'équivalence statique suivante :

$$\forall x \in \mathbb{N}_{\ge 2}, \quad \text{EstPremier}(x) \iff \forall y \in \mathbb{N}_{\ge 2}, \, \text{MultiplesStricts}(x \cdot y, x)$$

**Axiome de Clôture :**

$$\forall N, x \in \mathbb{N}_{\ge 2}, \quad \text{MultiplesStricts}(N, x) \implies \left(\text{EstPremier}(x) \land \exists y \in \mathbb{N}_{\ge 2}, \, N = x \cdot y\right)$$

L'axiome de structure multiplicative ne décrit pas une génération procédurale dans le temps : il établit une **identité structurelle** sur le réseau achevé. Les multiples stricts sont inscrits simultanément dans le réseau à partir de la relation de multiplication $N = x \cdot y$. L'axiome de clôture restreint le domaine de $\text{MultiplesStricts}(N, x)$ aux seuls produits effectifs $x \cdot y$, garantissant que le second argument $x$ est strictement premier et qu'il existe un **co-facteur** $y \in \mathbb{N}_{\ge 2}$ réalisant le produit.

**Bien que les prédicats $\text{EstPremier}$ et $\text{MultiplesStricts}$ soient définis conjointement, le graphe multiplicatif ne comporte aucune boucle : pour tout $x, y \in \mathbb{N}_{\geq 2}$, on a $x < x \cdot y$** *(remarque méta-théorique, extérieure au langage du système, dont les axiomes n'utilisent aucune relation d'ordre)*. Le co-facteur $y$ étant toujours supérieur ou égal à $2$, l'entier $x$ lui-même n'est jamais comptabilisé parmi ses propres multiples. C'est précisément le sens du qualificatif « stricts ».

> **Définition de la fonction $\text{Racines}$ et distinction avec la factorisation répétée :** Alors que la notion classique de *multiple* désigne une relation ouverte et infinie (un premier comme $5$ engendre une infinité de multiples $10, 15, 20, \dots$), la projection inverse établit une **véritable fonction mathématique** bien définie qui retourne un ensemble fini :
> 
> $$\text{Racines} : \mathbb{N}_{\ge 2} \longrightarrow \mathcal{P}_{\text{fini}}(\mathbb{N}_{\ge 2})$$
> 
> 
> $$\text{Racines}(N) = \{x \in \mathbb{N}_{\ge 2} \mid \text{MultiplesStricts}(N, x)\} = \{d_1, d_2, \dots, d_n\}$$
> 
> 
> À la différence d'une simple relation descriptive ou d'une décomposition multiplicative avec exposants, $\text{Racines}$ possède les propriétés caractéristiques d'une application ensembliste totale et bien définie :
> * **Unicité et finitude de l'image :** À chaque entier donné $N \in \mathbb{N}_{\ge 2}$, la fonction associe un et un seul sous-ensemble fini $\text{Racines}(N)$, chaque racine $x \in \text{Racines}(N)$ étant associée à son **co-facteur** $y \in \mathbb{N}_{\ge 2}$ tel que $N = x \cdot y$.
> * **Distinction entre racine ensembliste et facteur premier répété :** Être une racine de $N$ ne signifie pas compter la multiplicité des facteurs dans un produit. Par exemple, dans la factorisation arithmétique classique $50 = 2 \cdot 5 \cdot 5$, le facteur premier $5$ apparaît **deux fois**. Dans $\mathcal{S}_{\mu}$, être une racine de $50$ signifie simplement vérifier l'existence d'un produit direct $50 = x \cdot y$ avec $x$ premier et un co-facteur $y \ge 2$ : puisque $50 = 2 \cdot 25$ (co-facteur $25$) et $50 = 5 \cdot 10$ (co-facteur $10$), la fonction retourne l'ensemble sans répétition $\text{Racines}(50) = \{2, 5\}$ (de même, pour $12 = 2 \cdot 2 \cdot 3$, $\text{Racines}(12) = \{2, 3\}$).
> * **Partition complète des entiers par cardinalité :**
>   * **Un nombre premier a pour image l'ensemble vide ($n = 0$) :** Point de départ irréductible dans le réseau, il ne reçoit aucun lien ($\text{Racines}(p) = \emptyset$, par exemple $\text{Racines}(7) = \emptyset$), mais il *est* racine de chacun de ses multiples stricts.
>   * **Un entier composé a pour image un ensemble fini non vide ($n \ge 1$) :** Ainsi, $\text{Racines}(6) = \{2, 3\}$ (deux racines), $\text{Racines}(30) = \{2, 3, 5\}$ (trois racines, de sorte que $5$ est l'une des racines de $30$), et une puissance de premier comme $8$ ou $9$ possède un singleton pour image (respectivement $\text{Racines}(8) = \{2\}$ et $\text{Racines}(9) = \{3\}$).
> 
> 
> *Note sur le statut logique de $\text{Racines}$ :* Dans le langage strict du premier ordre de $\mathcal{S}_\mu$, les objets manipulés sont uniquement des entiers reliés par le prédicat binaire $\text{MultiplesStricts}(N, x)$. La fonction $\text{Racines}(N)$ n'est qu'une écriture ensembliste dérivée qui rassemble en un seul objet fini tous les entiers $x$ vérifiant cette relation pour un $N$ donné, afin d'en faciliter l'usage algébrique et informatique.
> 
> 
> 
> **Nuance fondamentale avec la notion de diviseur premier :** Bien que les notions de *racine* et de *diviseur premier* soient proches en apparence, elles diffèrent profondément par leur statut logique, leur sens opératoire et leur extension sur $\mathbb{N}_{\ge 2}$ :
> 1. **Asymétrie formelle ($\text{racine} \implies \text{diviseur premier}$, mais $\text{diviseur premier} \not\implies \text{racine}$) :** Toute racine $x \in \text{Racines}(N)$ vérifie $N = x \cdot y$ avec un co-facteur $y \ge 2$ et $x$ premier, ce qui implique en particulier que $x$ est un diviseur premier de $N$. En revanche, la réciproque est fausse : en arithmétique classique, tout nombre premier comme $7$ est un diviseur premier de lui-même ($7 = 7 \cdot 1$), alors que dans $\mathcal{S}_{\mu}$, **$7$ n'a aucune racine ($\text{Racines}(7) = \emptyset$)**, faute de co-facteur $y \in \mathbb{N}_{\ge 2}$ réalisant $7 = x \cdot y$.
> 2. **L'équation générative directe $N = \text{racine} \cdot \text{co-facteur}$ face au découpage atomique :** Un *diviseur premier* relève d'une opération inverse d'analyse ou de partage : on découpe $N$ en briques atomiques, comme dans $40 = 2 \cdot 2 \cdot 2 \cdot 5$ (trois facteurs $2$ et un facteur $5$, où aucun des deux n'apparaît sous forme de lien binaire direct vers $40$). À l'inverse, on ne parle de *racine* que lorsqu'il existe un **lien génératif direct à deux termes** $N = x \cdot y$ (avec $x$ irréductible et son co-facteur $y \in \mathbb{N}_{\ge 2}$) : ainsi, $2$ est racine de $40$ via la production directe $40 = 2 \cdot 20$ (co-facteur $20$), et $5$ est racine de $40$ via la production directe $40 = 5 \cdot 8$ (co-facteur $8$), d'où $\text{Racines}(40) = \{2, 5\}$.
> 3. **Antériorité fondationnelle :** La notion de *diviseur premier* présuppose de savoir déjà ce qu'est un nombre premier et de disposer de la division. À l'inverse, la relation $N = \text{racine} \cdot \text{co-facteur}$ ne s'appuie que sur la multiplication préalable, et c'est l'absence d'une telle écriture ($\text{Racines}(N) = \emptyset$) qui *définit* ce qu'est un nombre premier.
> 
> 
> L'appartenance à $\text{Racines}(N)$ traduit ainsi la conservation explicite de la genèse multiplicative directe de $N$ sous deux conditions cumulatives :
> 1. **Liaison directe avec le produit global (absence d'intermédiaire composé) :** Un entier composé ne reçoit aucun lien depuis un autre entier composé, et une écriture factorisée à plusieurs termes ne crée pas de lien intermédiaire. Ainsi, dans $20 = 5 \cdot 2 \cdot 2$, le réseau n'enregistre pas un lien indirect entre $5$ et $10$ à l'intérieur de $20$ : la relation $\text{MultiplesStricts}(20, 5)$ relie directement la racine $5$ au produit $20$ (via le co-facteur $4$ dans $20 = 5 \cdot 4$), donnant $\text{Racines}(20) = \{2, 5\}$. De même, $5 \in \text{Racines}(30)$ provient du produit direct $30 = 5 \cdot 6$ (co-facteur $6$), tandis que le co-facteur composé $6$ ne produit aucun lien.
> 2. **Irréductibilité propre de la racine :** Chaque élément $d_i \in \text{Racines}(N)$ n'est lui-même produit par aucun autre nombre dans la multiplication sur $\mathbb{N}_{\ge 2}$ ($\text{EstPremier}(d_i)$).
> 
> 
> **Statut du co-facteur $y$ (« pour tout $y \in \mathbb{N}_{\ge 2}$ ») :** Dans l'écriture $N = x \cdot y$, le co-facteur $y$ n'est pas mémorisé par cette instance de la relation : il balaie indifféremment tous les entiers $\ge 2$, qu'ils soient **composés** (comme $y = 6$ dans $30 = 5 \cdot 6$ ou $y = 10$ dans $50 = 5 \cdot 10$, où $y$ sert simplement de co-facteur d'accès de $5$ vers $N$) ou **premiers** (comme $y = 2$ dans $10 = 5 \cdot 2$, auquel cas $2$ projette à son tour sa propre relation $\text{MultiplesStricts}(10, 2)$ avec le co-facteur $5$, donnant $\text{Racines}(10) = \{2, 5\}$).
> Alors que le résultat brut d'une multiplication efface traditionnellement les opérandes qui l'ont produit — obligeant à recourir à la division pour retrouver ses constituants — l'ensemble $\text{MultiplesStricts}$ mémorise ainsi de façon permanente les points d'origine irréductibles à partir desquels chaque entier $N$ est construit.
>
> **Justification du domaine $\mathbb{N}_{\ge 2}$ et singularité de $0$ et $1$ :**
> La restriction du domaine de l'application $\text{Racines}$ à $\mathbb{N}_{\ge 2}$ n'est pas une limitation technique, mais une condition structurelle nécessaire à la cohérence du système $\mathcal{S}_\mu$. Au même titre que la division par zéro est indéterminée en arithmétique classique afin de préserver la consistance des opérations, les images $\text{Racines}(0)$ et $\text{Racines}(1)$ sont volontairement **non définies** en raison du statut singulier de ces deux éléments vis-à-vis de la multiplication :
> * **Le statut absorbant de $0$ :** Puisque $0 = p \cdot 0$ pour tout nombre premier $p$, étendre la recherche de diviseurs premiers à $0$ conduirait à lui attribuer l'ensemble infini de tous les nombres premiers ($\mathbb{P}$), ce qui violerait immédiatement l'axiome de finitude des signatures racinaires et briserait l'unicité de la décomposition générative.
> * **Le statut neutre de $1$ :** Élément neutre de la multiplication ($1 \cdot x = x$), $1$ est antérieur à toute génération multiplicative et ne résulte d'aucune combinaison de facteurs dans $\mathbb{N}_{\ge 2}$ ; lui associer une signature racinaire le confondrait artificiellement avec la classe vide des nombres premiers ($\emptyset$), alors qu'il ne constitue pas une source génératrice de multiples stricts.
> 
> 
> Ainsi, $0$ et $1$ forment les bornes singulières (absorbante et neutre) qui encadrent la structure sans appartenir à sa trame active : $\mathbb{N}_{\ge 2}$ constitue l'unique domaine sur lequel la notion de signature générative finie est intrinsèquement bien définie.
>
>**Positionnement par rapport au support premier classique ($\text{supp}$)**
>
>Il convient également de distinguer formellement la fonction $\text{Racines}$ de la notion algébrique de *support premier* d'un entier, classiquement notée $\text{supp}(N) = \{p \in \mathbb{P} \mid p \mid N\}$. Bien que les deux objets coïncident en extension sur les entiers composés, ils diffèrent profondément par leur construction logique, leur comportement sur les nombres premiers et la structure relationnelle qu'ils encodent :
>
>1. **Inversion de la priorité logique :** Le support premier $\text{supp}(N)$ présuppose de disposer au préalable de la relation de divisibilité ($p \mid N$) et de l'ensemble $\mathbb{P}$ des nombres premiers déjà constitué ; il n'est qu'un sous-ensemble descriptif extrait *a posteriori* de la décomposition d'un entier. À l'inverse, $\text{Racines}(N)$ émerge directement de la seule relation de multiplication stricte ($N = x \cdot y$), sans aucun recours à la division, et constitue précisément l'opérateur qui permet de définir et d'isoler les nombres premiers.
>2. **Rupture de réflexivité et partition des entiers ($\text{Racines}(N) = \text{supp}(N) \setminus \{N\}$) :** Parce que la divisibilité est réflexive ($p \mid p$), le support classique associe à tout nombre premier $p$ le singleton $\text{supp}(p) = \{p\}$, ne permettant pas de distinguer par la seule cardinalité un nombre premier d'une puissance de premier (par exemple $\text{supp}(7) = \text{supp}(49) = \{7\}$). Dans $\mathcal{S}_{\mu}$, l'exigence d'un co-facteur $y \in \mathbb{N}_{\ge 2}$ élimine cette réflexivité : sur l'ensemble du domaine $\mathbb{N}_{\ge 2}$, on a exactement $\text{Racines}(N) = \text{supp}(N) \setminus \{N\}$. Cette soustraction ensembliste transforme l'objet en un critère discriminant absolu : l'image est vide ($\emptyset$) si et seulement si $N$ est premier, et non vide dès que $N$ est composé.
>3. **Conservation du lien génératif direct (le co-facteur) :** Enfin, $\text{supp}(N)$ est un ensemble isolé qui se borne à lister les facteurs premiers d'un nombre en effaçant le chemin multiplicatif qui le produit. À l'opposé, chaque élément $x \in \text{Racines}(N)$ demeure indissociable de l'équation binaire directe $N = x \cdot y$ : il ne désigne pas un simple ingrédient atomique, mais l'origine d'un arc génératif direct reliant la racine $x$ au produit $N$ via son co-facteur $y$.

---

### Axiome d'Émergence Négative et Absence de Circularité

La primauté d'un entier quelconque $N \ge 2$ se résume au fait de ne pas être un multiple strict, c'est-à-dire d'avoir pour image par la fonction $\text{Racines}$ l'ensemble vide :

$$\forall N \in \mathbb{N}_{\ge 2}, \quad \text{EstPremier}(N) \iff \neg \exists x \in \mathbb{N}_{\ge 2}, \, \text{MultiplesStricts}(N, x) \iff \text{Racines}(N) = \emptyset$$

Cette formulation repose sur une hiérarchie logique stricte qui écarte toute circularité :

1. **La multiplication précède le système :** L'opération $\cdot$ et l'ensemble de tous les produits $x \cdot y$ sur $\mathbb{N}_{\ge 2}$ constituent un socle préalable indépendant des prédicats de $\mathcal{S}_{\mu}$.
2. **Un multiple strict est un produit de la multiplication :** Par l'axiome de clôture, appartenir au premier argument de $\text{MultiplesStricts}$ exige d'être le résultat d'un produit $x \cdot y$ ($x, y \in \mathbb{N}_{\ge 2}$).
3. **Un premier n'est pas un multiple strict :** Dire que $N$ est premier revient directement à dire qu'il n'est produit par aucune multiplication sur $\mathbb{N}_{\ge 2}$, d'où $\text{Racines}(N) = \emptyset$.

Couplée à l'antériorité de la multiplication, cet axiome verrouille automatiquement l'appartenance au prédicat $\text{EstPremier}$ sans aucun choix arbitraire ni axiome d'amorce :

* D'une part, aucun entier composé ne peut être imposé comme premier : dès lors que $N = x \cdot y$ avec $x$ premier et un co-facteur $y \ge 2$, l'axiome de structure impose $\text{MultiplesStricts}(N, x)$ (donc $x \in \text{Racines}(N)$ et $\text{Racines}(N) \neq \emptyset$), ce qui exclut immédiatement $\text{EstPremier}(N)$.
* D'autre part, l'entier $2$ ne pouvant être produit par aucune multiplication $x \cdot y$ avec $x, y \in \mathbb{N}_{\ge 2}$, il vérifie $\text{Racines}(2) = \emptyset$, ce qui entraîne directement $\text{EstPremier}(2)$.


> **Statut sémantique et caractérisation sur la structure $(\mathbb{N}_{\ge 2}, \cdot)$ :**
> Sur le plan purement syntaxique, le couplage entre $\text{EstPremier}$ et $\text{MultiplesStricts}$ opère comme une spécification déclarative mutuelle. Toutefois, $\mathcal{S}_\mu$ n'opère pas dans le vide syntaxique : il s'interprète directement sur la structure arithmétique standard du demi-groupe multiplicatif $(\mathbb{N}_{\ge 2}, \cdot)$, où la multiplication est déjà donnée comme un socle sémantique achevé. Dans cette structure interprétée, la stricte croissance des produits ($x < x \cdot y$ pour tous $x, y \in \mathbb{N}_{\ge 2}$) est une propriété intrinsèque de la relation de multiplication elle-même. Elle fonde la bonne fondation du réseau sans qu'il soit nécessaire d'introduire de symbole d'ordre dans le langage formel, garantissant l'unicité de l'extension des prédicats $\text{EstPremier}$ et $\text{MultiplesStricts}$.
> 
> 

---

## 3. Conséquences Structurelles : Décomposition Racinaire et Écriture Condensée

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

$$N = d_1 \cdot d_2 \cdot \dots \cdot d_n$$


* soit il existe un unique entier $r \in \mathbb{N}_{\ge 2}$, appelé **résidu**, tel que :

$$N = d_1 \cdot d_2 \cdot \dots \cdot d_n \cdot r$$



Distinct des **co-facteurs** individuels $y_i$ propres à chaque lien binaire $N = d_i \cdot y_i$, le résidu global $r$ mesure l'excédent quantitatif qui sépare le produit pur des racines distinctes de l'entier $N$ lui-même. Ce résidu $r$ ne fait intervenir aucun nouveau diviseur premier exogène : $N$ n'a strictement **que** les éléments de $\text{Racines}(N)$ comme diviseurs premiers. En effet, $\text{Racines}(N)$ étant par définition l'ensemble exhaustif de toutes les racines de $N$ :

> 1. Si $r$ est lui-même premier, comme le produit des racines $d_1 \cdot \dots \cdot d_n \ge 2$ (puisque $n \ge 1$), l'égalité $N = (d_1 \cdot \dots \cdot d_n) \cdot r$ garantit que $N$ est un multiple strict de $r$ ($\text{MultiplesStricts}(N, r)$). Par définition de l'ensemble $\text{Racines}(N)$, $r$ **appartient donc déjà à $\text{Racines}(N)$** (c'est le cas lorsqu'une racine intervient au carré dans $N$, comme $r = 5 \in \{2, 5\}$ pour $N = 50$, ou $r = 2 \in \{2, 3\}$ pour $N = 12$). Il ne peut en aucun cas s'agir d'un premier extérieur à $\text{Racines}(N)$.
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

$$\forall A, B \in \mathbb{N}_{\ge 2}, \quad A \sim B \iff \text{Racines}(A) = \text{Racines}(B)$$

Cette relation opère une partition complète et canonique de $\mathbb{N}_{\ge 2}$ en familles multiplicatives homogènes, présentant trois propriétés structurelles remarquables :

* **Unification des nombres premiers dans la classe vide :** Si la partition des entiers selon leurs facteurs premiers distincts est connue en arithmétique classique (via l'égalité des supports premiers ou des radicaux), la relation induite par $\text{Racines}$ s'en distingue sur un point fondamental. En éliminant la réflexivité sur les nombres premiers ($\text{Racines}(p) = \emptyset$), elle rassemble l'intégralité des nombres premiers au sein d'une **unique classe d'équivalence** (la classe de l'ensemble vide $\{2, 3, 5, 7, 11, \dots\}$), isolant ainsi les sources irréductibles du réseau des différentes familles de multiples composés qu'elles engendrent (telles que la classe $\{2\} = \{4, 8, 16, \dots\}$ ou la classe $\{2, 5\} = \{10, 20, 40, 50, 80, \dots\}$).
* **Stabilité multiplicative interne :** Chaque classe d'équivalence de composés est close par multiplication : si $A \sim B$, alors $\text{Racines}(A \cdot B) = \text{Racines}(A)$, de sorte que le produit $A \cdot B$ demeure dans la même classe d'équivalence sans jamais introduire de racine étrangère.
* **Génération interne d'une classe par variation du résidu :** L'écriture condensée $N = (d_1 \cdot d_2 \cdot \dots \cdot d_n) \cdot r$ éclaire directement l'organisation interne de chaque classe de composés. Le produit pur des racines $R = d_1 \cdot d_2 \cdot \dots \cdot d_n$ constitue le **représentant minimal** de la classe (sans résidu), tandis que le résidu $r$ agit comme la variable de parcours au sein de cette même classe : puisque $r$ est contraint à ne se composer que d'éléments de $\text{Racines}(N)$, multiplier $r$ par n'importe quelle racine $d_i$ engendre un nouvel élément de la même classe d'équivalence (par exemple, à partir du représentant minimal $10 = 2 \cdot 5$ de la classe $\{2, 5\}$, on parcourt la classe via $(2 \cdot 5) \cdot 2 = 20$, $(2 \cdot 5) \cdot 4 = 40$, $(2 \cdot 5) \cdot 5 = 50$, etc.).
  
> **Signature racinaire ensembliste contre contraction scalaire (le radical classique) :**
> En théorie des nombres, le produit $R = d_1 \cdot d_2 \cdot \dots \cdot d_n$ des facteurs premiers distincts d'un entier composé est classiquement désigné sous le nom de *radical* ($\text{rad}(N)$). Bien que $R$ coïncide numériquement avec le représentant minimal d'une classe d'équivalence de composés dans $\mathcal{S}_\mu$, l'approche racinaire s'en distingue sur deux points essentiels :
> 
> 
> 1. **Préservation de l'individualité des liens :** Le radical fusionne les facteurs par multiplication en un scalaire unique (par exemple $\text{rad}(12) = 6$), effaçant la pluralité des arcs génératifs directs. À l'inverse, la signature $\text{Racines}(12) = \{2, 3\}$ conserve l'identité distincte de chaque racine et son lien binaire propre avec $12$.
> 
> 
> 2. **Séparation des sources premières :** Le radical étant défini sur tout $\mathbb{N}_{\ge 1}$ par $\text{rad}(p) = p$, il maintient chaque nombre premier dans sa propre classe singleton, alors que $\text{Racines}(p) = \emptyset$ regroupe l'ensemble des sources irréductibles au sein d'une unique classe fondatrice.
> 
> 


> **Contraste avec l'équivalence modulaire classique :** En théorie des nombres, la congruence modulaire ($A \equiv B \pmod m$) constitue l'archétype de la partition des entiers en classes d'équivalence. Toutefois, l'équivalence modulaire repose sur une grille **externe, paramétrique et hybride** : elle dépend du choix arbitraire d'un module $m$ (correspondant au dernier chiffre en base $m$) et mêle multiplication et décalage additif via la division euclidienne ($A = q \cdot m + r$). À l'inverse, la relation $A \sim B$ induite par $\text{Racines}$ définit une partition **intrinsèque, unique et purement multiplicative** : indépendante de tout module externe ou de toute base de numération, elle regroupe les entiers selon leur seule constitution générative au sein du réseau multiplicatif.

> **Remarque (Lien avec les racines entières classiques, classes d'équivalence et notion de résidu).**
> Dans l’arithmétique usuelle, l’extraction d’une racine entière ($\sqrt[k]{n}$) n’a de sens que sur les puissances exactes ($n = b^k$ avec $k \ge 2$) et varie selon le degré choisi (par exemple, $64$ admet pour racine carrée $8$, pour racine cubique $4$ et pour racine sixième $2$). Dans le système $\mathcal{S}_\mu$, toute puissance conserve la signature de sa base ($\text{Racines}(b^k) = \text{Racines}(b)$) : les composés partageant la même signature forment une **classe d'équivalence** dont l'unique représentant minimal sans facteur carré est le **nombre repère** $R = \prod_{p \in \text{Racines}(n)} p$. Tout composé $n$ s'écrit alors canoniquement $n = s \cdot R^k = r \cdot R$, où $k \ge 1$ désigne le plus grand entier tel que $R^k$ divise $n$, $s \ge 1$ n'admet aucune autre source que celles de $R$, et $r = \text{Résidu}(n) = s \cdot R^{k-1}$ est son **résidu multiplicatif** :
> * **Base réduite à une unique source** (comme $64 = 2^6$) : $\text{Racines}(n)$ se réduit au singleton $\{p\}$ et le repère $R = p$ isole la racine primitive irréductible commune à toutes les puissances de cette source (soit $\{2\}$ pour $64$) ;
> * **Puissances pures du repère ($n = R^k$ avec $k \ge 2$, soit $s = 1$)** : puisque $R = p_1 \cdots p_m$ implique par distributivité des puissances que $R^k = p_1^k \cdots p_m^k$, chaque source apparaît exactement $k$ fois dans $n$ ; comme pour $100 = 10^2 = 2^2 \times 5^2$ dans la classe de $\{2, 5\}$ ($R = 10$), le produit des racines restitue alors directement la racine $k$-ième entière classique de $n$ lui-même ($\sqrt{100} = 10$), tandis que le résidu conserve les $k-1$ autres occurrences de cette racine ($r = R^{k-1}$, soit $10$ pour $100 = 10 \times 10$) ;
> * **Composés mixtes contenant un noyau de puissance ($k \ge 2$ et $s > 1$)** : comme pour $400 = 4 \cdot 10^2$ ou $1800 = 2 \cdot 30^2$, $n$ n'est pas une puissance exacte, mais il embarque un **plus grand noyau de puissance uniforme $R^k$** ($100 = 10^2$ dans $400$, $900 = 30^2$ dans $1800$) : le produit des racines $R$ est alors littéralement la **racine $k$-ième classique de ce noyau maximal contenu dans $n$** ($\sqrt{100} = 10$, $\sqrt{900} = 30$), tandis que le résidu $r = s \cdot R^{k-1}$ absorbe fidèlement le complément ($r = 40$ pour $400 = 40 \cdot 10$, $r = 60$ pour $1800 = 60 \cdot 30$) ;
> * **Composés sans noyau de puissance interne ($k = 1$)** : comme pour $1250 = 2^1 \times 5^4 = 125 \cdot 10^1$ ou $2558 = 1 \cdot 2558^1$, la source la moins présente n'apparaît qu'une fois et arrête la décomposition individuelle au premier palier $R^1$ ($r = s$, soit $r = 125$ pour $1250 = 125 \cdot 10$ et $r = 1$ pour $2558 = 1 \cdot 2558$). Pour autant, le produit des racines $R$ reste pleinement une racine classique à l'échelle de sa famille : il est la **racine $k$-ième entière classique ($\sqrt[k]{R^k} = R$) de toute puissance pure $R^k$ ($k \ge 2$) du produit minimal de sa classe d'équivalence**.
> 
> 
> L’opérateur $\text{Racines}$ prolonge ainsi l'extraction de racine entière à l’ensemble de $\mathbb{N}_{\ge 2}$ (associant $\emptyset$ aux sources) : pour tout composé $n$, le produit de ses racines livre systématiquement une authentique racine $k$-ième classique — directement celle du noyau maximal $R^k$ logé dans $n$ dès que $k \ge 2$, et plus généralement celle des puissances $R^k$ ($k \ge 2$) du produit minimal de sa classe d'équivalence — tout en garantissant sans perte la reconstitution exacte $n = r \cdot R$ grâce au résidu multiplicatif.


> **Application structurelle et logique (typage multiplicatif et raisonnement par invariants) :** Sur le plan logique et informatique, cette partition constitue une application directe du formalisme : elle permet d'associer à chaque entier un **type multiplicatif** abstrait ($\text{Racines}(N)$) et de raisonner par invariants de classe. L'appartenance d'un entier à une classe d'équivalence déterminée renseigne immédiatement sur son comportement opératoire — stabilité sous le produit, conservation de la signature sans calcul effectif ($\text{Racines}(A \cdot B) = \text{Racines}(A)$ dès lors que $A \sim B$), ou compatibilité structurelle avec d'autres entiers — sans qu'il soit nécessaire d'accéder à sa valeur complète, à ses exposants ou à une quelconque opération de division. La connaissance des classes usuelles permet ainsi d'inférer directement les propriétés multiplicatives d'un nombre à partir de sa seule signature racinaire.

---

## 4. Intemporalité, Mémoire Structurelle et Conclusion

### Approche déclarative statique face aux constructions séquentielles

L'arithmétique de Peano repose sur une approche purement **fonctionnelle** et générative : la fonction successeur $S(n) = n + 1$ (tout comme l'addition et la multiplication définies récursivement comme des fonctions) engendre la suite des entiers sans conserver de mémoire de leur composition multiplicative. De même, le crible d'Ératosthène opère par élimination séquentielle amnésique : dès qu'un composé comme $6$ est rayé par $2$, il est écarté et ignoré lors du passage de $3$, effaçant la trace de ses autres facteurs. C'est parce que les composés sont ainsi écartés lors du tri qu'il devient nécessaire de recourir ensuite à un second processus — la décomposition en facteurs premiers par divisions successives — pour retrouver *a posteriori* leurs facteurs.

À l'inverse, $\mathcal{S}_{\mu}$ envisage le réseau multiplicatif dans son état achevé et intemporel, sans exécution séquentielle ni division. Chaque racine projette l'intégralité de ses multiples stricts par accumulation conservative dans l'ensemble $\text{MultiplesStricts}$, sans effacer les marquages existants : le nombre $6$ conserve simultanément ses deux racines dans l'image finie $\text{Racines}(6) = \{2, 3\}$. Les deux propriétés émergent ainsi d'un même cadre relationnel : les **lacunes** ($\text{Racines}(N) = \emptyset$, les entiers qui ne sont produits par aucune multiplication) caractérisent les nombres premiers, tandis que les **images finies non vides** ($\text{Racines}(N) = \{d_1, \dots, d_n\}$) fixent directement la décomposition racinaire canonique de chaque entier composé.

### Conclusion

Dans $\mathcal{S}_{\mu}$, le réseau multiplicatif est strictement plat : chaque racine $x$ projette directement l'ensemble infini de ses multiples $x \cdot y$ (via ses co-facteurs $y \in \mathbb{N}_{\ge 2}$) sur la trame additive, tandis que la fonction duale $\text{Racines}$ associe en retour à chaque entier donné $N$ un ensemble fini unique de racines. Ce qui rend la distribution des nombres premiers irrégulière en apparence n'est pas un empilement de couches, mais la simple superposition de ces marquages multiplicatifs réguliers sur la progression additive ($+1$).

En détachant la multiplication de sa seule portée calculatoire pour en dégager l'architecture relationnelle sur $\mathbb{N}_{\ge 2}$, $\mathcal{S}_{\mu}$ formalise directement la grammaire du réseau multiplicatif. La fonction $\text{Racines} : \mathbb{N}_{\ge 2} \to \mathcal{P}_{\text{fini}}(\mathbb{N}_{\ge 2})$ y associe à tout entier un objet fini et exact : l'ensemble vide lorsque $N$ est premier (n'étant produit par aucune multiplication dans $\mathbb{N}_{\ge 2}$), et l'ensemble complet de ses racines distinctes lorsque $N$ est composé.