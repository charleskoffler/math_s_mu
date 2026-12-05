<!-- Article application du système S-mu. V2.2 EN COURS
AJOUT DE "DISCUSSION". -->
> **De la factorisation atomique à la stratification canonique du surplus.** Si l'écriture fondamentale $N = s \cdot R_1^{k_1}$ isole immédiatement le socle sans facteur carré $R_1$ et son exposant commun maximal $k_1$, le surplus résiduel $s$, dès lors qu'il excède $1$, demeure un entier scalaire opaque, impropre à une manipulation structurelle directe. Afin de lever cette opacité sans recourir à la division euclidienne, le modèle $\mathcal{S}_\mu$ applique itérativement le même opérateur de condensation à chaque surplus engendré ($s_1 = s_2 \cdot R_2^{k_2}$, et ainsi de suite), jusqu'à épuisement complet sur l'élément neutre $1$. Cette canonisation substitue à la décomposition arithmétique classique « à plat » en facteurs premiers isolés une écriture stratifiée unique, $N = \prod_{i=1}^{m} R_i^{k_i}$, ordonnée selon une chaîne stricte de divisibilité entre repères ($R_m \mid \dots \mid R_2 \mid R_1$). L'entier dispose ainsi d'une anatomie intégralement déployée en paliers homogènes, rendant chaque strate immédiatement confrontable et scindable lors des calculs rationnels.

******************************************************
### Résumé (Abstract)

#### Version française

**Résumé**

L'arithmétique rationnelle exacte repose traditionnellement sur une évaluation numérique globale suivie de divisions euclidiennes successives afin d'extraire le plus grand commun diviseur (PGCD) avant toute simplification. Bien qu'efficace sur des opérandes de taille modérée, cette approche opère comme une « boîte noire » numérique opaque et s'expose à une explosion de la taille binaire lors de la manipulation de grands exposants. Cet article présente l'implémentation logicielle de référence du formalisme arithmétique stratifié $\mathcal{S}_\mu$, conçue sous le paradigme Clprolf (*Class-Role-Object-Like Framework*). En déployant les entiers horizontalement sous la forme d'une suite ordonnée de *repères* sans facteur carré affectés d'exposants scalaires uniformes ($R_i^{k_i}$), la réduction d'une fraction devient un processus purement local de réécriture ensembliste. La séparation architecturale stricte entre des entités mathématiques passives et immuables (`Strate`, `NombreSmu`, `FractionSmu`) et un agent de réécriture actif (`MoteurSmuImpl`) élève le code au rang de spécification exécutable. Nous détaillons le protocole opérationnel *balayer, scinder, réinitialiser*, la re-canonisation par tampon de fusion additif (`depuisExposants`), ainsi que la preuve formelle de terminaison. L'architecture résultante élimine tout calcul de PGCD et toute division euclidienne, tout en produisant des traces d'exécution « boîte blanche » directement intelligibles pour l'humain.

**Mots-clés :** Arithmétique stratifiée $\mathcal{S}_\mu$, paradigme Clprolf, simplification exacte des fractions, réécriture sans division, arithmétique boîte blanche, spécification exécutable.

---

#### English Version

**Abstract**

Exact rational arithmetic traditionally relies on global numerical evaluation followed by Euclidean divisions to compute the greatest common divisor (GCD) prior to fraction reduction. While effective for moderate-sized operands, this approach operates as an opaque numerical "black box" and suffers from bit-length explosion when handling large exponents. This paper presents the reference software implementation of the $\mathcal{S}_\mu$ stratified arithmetic formalism, engineered under the Clprolf paradigm (*Class-Role-Object-Like Framework*). By representing integers horizontally as nested sequences of square-free *repères* raised to uniform scalar exponents ($R_i^{k_i}$), fraction reduction becomes a purely local, set-theoretic rewriting process. Enforcing a strict architectural separation between passive, immutable mathematical entities (`Strate`, `NombreSmu`, `FractionSmu`) and an active rewriting agent (`MoteurSmuImpl`) elevates the codebase into a rigorous executable specification. We detail the *scan-split-reset* operational protocol, re-canonicalization via an additive merge buffer (`depuisExposants`), and a formal termination proof. The resulting architecture eliminates global GCD computation and Euclidean division while producing transparent, human-intelligible "white-box" execution traces.

**Keywords:** $\mathcal{S}_\mu$ stratified arithmetic, Clprolf paradigm, exact fraction reduction, division-free rewriting, white-box arithmetic, executable specification.

---

******************************************************
## Version française : De la génération additive à la stratification canonique

### 1. Construire les entiers par addition et héritage

Plutôt que de casser un nombre en le divisant par des diviseurs potentiels, le modèle $\mathcal{S}_\mu$ construit les entiers de manière ascendante, par pure progression additive ($n = p \cdot \text{coFacteur}$) :

* **Émergence des nombres premiers :** Un entier sans antécédent dans le réseau additif est premier.
* **Héritage des composés :** Lorsqu'un multiple $n$ est atteint à partir d'un premier $p$ et d'un `coFacteur` plus petit, il hérite directement de la structure déjà connue de ce `coFacteur`, à laquelle s'ajoute simplement le facteur $p$. Aucune division ni aucun modulo ne sont nécessaires.

### 2. L'écriture fondamentale $N = s \cdot R^k$ et le rôle central du surplus

À partir des racines premières obtenues par héritage, $\mathcal{S}_\mu$ condense chaque entier selon l'identité fondamentale :


$$N = s_1 \cdot R_1^{k_1}$$

* **Le bloc principal $R_1^{k_1}$ :** $R_1$ est le produit de toutes les racines premières distinctes de $N$ (un repère sans facteur carré) et $k_1$ est leur plus petit exposant commun.
* **Le premier surplus $s_1$ :** C'est l'élément central du modèle. Il capture tout ce qui dépasse de ce socle uniforme $R_1^{k_1}$. Par exemple, pour $360 = 2^3 \cdot 3^2 \cdot 5^1$, le bloc principal prélève $30^1 = 2^1 \cdot 3^1 \cdot 5^1$ et laisse le premier surplus **$s_1 = 2^2 \cdot 3^1 = 12$**, d'où l'écriture $360 = 12 \cdot 30^1$.

### 3. La descente récursive : de $s_0$ à l'arrêt garanti sur $s_m = 1$

La décomposition $N = s_1 \cdot R_1^{k_1}$ pose un problème pratique : si le premier surplus $s_1$ reste un simple entier brut ($12$), le moteur ne peut pas le manipuler sans retomber dans des divisions classiques. En identifiant l'entier de départ $N$ au surplus initial $s_0$, $\mathcal{S}_\mu$ applique un **unique mécanisme récursif** à chaque surplus engendré :

$$\begin{aligned} N = s_0 &= s_1 \cdot R_1^{k_1} \\ s_1 &= s_2 \cdot R_2^{k_2} \\ &\;\;\vdots \\ s_{m-1} &= s_m \cdot R_m^{k_m} \quad \text{avec } s_m = 1 \end{aligned}$$

* **Terminaison garantie :** Dès que $s_i > 1$, son repère $R_{i+1}$ est strictement supérieur à $1$ (avec $k_{i+1} \ge 1$), imposant $s_{i+1} < s_i$. On obtient une suite strictement décroissante d'entiers positifs ($N = s_0 > s_1 > \dots > s_m = 1$) qui aboutit nécessairement à l'élément neutre $1$ en un nombre fini d'étapes.
* **Illustration sur $360$ :**
* $s_0 = 360 \ (2^3 \cdot 3^2 \cdot 5^1) = 12 \cdot 30^1$, ce qui isole le premier surplus $s_1 = 2^2 \cdot 3^1 = 12$
* $s_1 = 12 \ (2^2 \cdot 3^1) = 2 \cdot 6^1$, ce qui isole le surplus suivant $s_2 = 2^1 = 2$
* $s_2 = 2 \ (2^1) = 1 \cdot 2^1$, ce qui aboutit à $s_3 = 1$ (condition d'arrêt)


* **Écriture canonique :** Par substitution, on obtient $360 = 30^1 \cdot 6^1 \cdot 2^1$, où la première strate porte le socle principal ($30^1$) et les strates suivantes (`[6^1, 2^1]`) qualifient intégralement le surplus $s_1$.

#### Lecture directe en facteurs premiers parenthésés

En n'utilisant que les facteurs premiers et des parenthèses pour regrouper chaque strate d'exposant commun, le contraste avec la décomposition classique apparaît à l'œil nu :

$$\begin{aligned} \textbf{Facteurs premiers :} \quad 360 &= 2^3 \cdot 3^2 \cdot 5^1 \\ \textbf{Écriture } \mathcal{S}_\mu \textbf{ :} \quad 360 &= (2 \cdot 3 \cdot 5)^1 \cdot (2 \cdot 3)^1 \cdot (2)^1 \end{aligned}$$

Les parenthèses permettent également de visualiser directement le premier surplus $s_1$ puis l'emboîtement complet jusqu'à $s_3 = 1$ :

* **Isolement du premier surplus $s_1$ :** $360 = \underbrace{\big((2 \cdot 3)^1 \cdot (2)^1\big)}_{s_1} \cdot \underbrace{(2 \cdot 3 \cdot 5)^1}_{R_1^{k_1}}$
* **Descente complète jusqu'à $1$ :** $360 = \Big(\big(1 \cdot (2)^1\big) \cdot (2 \cdot 3)^1\Big) \cdot (2 \cdot 3 \cdot 5)^1$
* **Cas d'un exposant commun supérieur à $1$ (exemple de $72$) :**

$$72 = 2^3 \cdot 3^2 \quad \Longleftrightarrow \quad 72 = (2 \cdot 3)^2 \cdot (2)^1 = \big(1 \cdot (2)^1\big) \cdot (2 \cdot 3)^2$$



Alors que la factorisation classique regroupe les facteurs *verticalement* par base première ($2^3$, $3^2$, $5^1$), l'écriture $\mathcal{S}_\mu$ découpe l'entier *horizontalement* par paliers d'exposants partagés, faisant apparaître une inclusion stricte des ensembles parenthésés : $(2) \subset (2 \cdot 3) \subset (2 \cdot 3 \cdot 5)$.

| Critère | Décomposition classique | Stratification canonique $\mathcal{S}_\mu$ |
| --- | --- | --- |
| **Forme canonique** | $N = p_1^{a_1} \cdot p_2^{a_2} \cdots p_r^{a_r}$ *(à plat)* | $N = R_1^{k_1} \cdot R_2^{k_2} \cdots R_m^{k_m}$ *(emboîtée)* |
| **Brique de base** | Le facteur premier isolé $p_i$ | Le repère sans facteur carré $R_i$ |
| **Construction** | Divisions successives | Réseau additif et héritage des co-facteurs |
| **Structure interne** | Colonnes de bases croissantes ($p_1 < \dots < p_r$) | Chaîne de divisibilité ($R_m \mid \dots \mid R_2 \mid R_1$) |
| **Lisibilité** | Multiplicité de chaque facteur premier | Socle $R_1^{k_1}$ + anatomie complète du surplus $s_1$ |

### 4. Calculer sans diviser : la scission de strates

Une fois le numérateur et le dénominateur exprimés sous forme de strates, la simplification d'une fraction se résume à un jeu d'intersection sur les racines :

* Lorsque deux strates (en haut et en bas) partagent des racines premières, ces racines communes s'annulent à hauteur du plus petit exposant partagé.
* Les racines épargnées restent en place et forment une nouvelle strate résiduelle. Le calcul d'un produit comme $\frac{35}{90} \times \frac{72}{100}$ aboutit ainsi directement à $\frac{7^1}{5^2} = \frac{7}{25}$, sans calcul de PGCD ni division euclidienne.

---

## English Version: From Additive Generation to Canonical Stratification

### 1. Building Integers Through Addition and Inheritance

Rather than breaking a number down by testing divisors, the $\mathcal{S}_\mu$ model constructs integers bottom-up through pure additive progression ($n = p \cdot \text{coFactor}$):

* **Emergence of primes:** Any integer with no incoming links in the additive network is prime.
* **Co-factor inheritance:** When a composite number $n$ is reached from a prime $p$ and a smaller `coFactor`, it inherits the already computed structure of that `coFactor` and simply increments the exponent of $p$. No division or modulo operations are ever required.

### 2. The Fundamental Form $N = s \cdot R^k$ and the Central Role of Surplus

Using the prime roots gathered through inheritance, $\mathcal{S}_\mu$ condenses each integer into its core identity:


$$N = s_1 \cdot R_1^{k_1}$$

* **The principal block $R_1^{k_1}$:** $R_1$ is the product of all distinct prime roots of $N$ (a square-free base, or *repère*) and $k_1$ is their smallest shared exponent.
* **The primary surplus $s_1$:** This is the centerpiece of the representation. It captures everything extending beyond the uniform base $R_1^{k_1}$. For instance, given $360 = 2^3 \cdot 3^2 \cdot 5^1$, the principal block extracts $30^1 = 2^1 \cdot 3^1 \cdot 5^1$ and leaves the primary surplus **$s_1 = 2^2 \cdot 3^1 = 12$**, yielding $360 = 12 \cdot 30^1$.

### 3. Recursive Descent: From $s_0$ to Guaranteed Termination at $s_m = 1$

While $N = s_1 \cdot R_1^{k_1}$ captures the macroscopic structure of $N$, leaving the primary surplus $s_1$ as a raw integer ($12$) would force the engine back into classical division during fraction arithmetic. By identifying the starting integer $N$ with the initial surplus $s_0$, $\mathcal{S}_\mu$ applies a **single recursive rule** to every generated surplus:

$$\begin{aligned} N = s_0 &= s_1 \cdot R_1^{k_1} \\ s_1 &= s_2 \cdot R_2^{k_2} \\ &\;\;\vdots \\ s_{m-1} &= s_m \cdot R_m^{k_m} \quad \text{with } s_m = 1 \end{aligned}$$

* **Guaranteed termination:** Whenever $s_i > 1$, its base $R_{i+1}$ is strictly greater than $1$ (with $k_{i+1} \ge 1$), forcing $s_{i+1} < s_i$. This yields a strictly decreasing sequence of positive integers ($N = s_0 > s_1 > \dots > s_m = 1$) that inevitably reaches the neutral element $1$ in a finite number of steps.
* **Example with $360$:**
* $s_0 = 360 \ (2^3 \cdot 3^2 \cdot 5^1) = 12 \cdot 30^1$, isolating the primary surplus $s_1 = 2^2 \cdot 3^1 = 12$
* $s_1 = 12 \ (2^2 \cdot 3^1) = 2 \cdot 6^1$, isolating the next surplus $s_2 = 2^1 = 2$
* $s_2 = 2 \ (2^1) = 1 \cdot 2^1$, reaching $s_3 = 1$ (stopping condition)


* **Canonical form:** By substitution, we obtain $360 = 30^1 \cdot 6^1 \cdot 2^1$, where the leading stratum holds the principal block ($30^1$) and the trailing strata (`[6^1, 2^1]`) fully qualify the primary surplus $s_1$.

#### Direct Reading via Parenthesized Prime Factors

Using nothing more than prime factors and parentheses to group each shared-exponent stratum makes the contrast with classical prime factorization immediately visible:

$$\begin{aligned} \textbf{Prime factorization:} \quad 360 &= 2^3 \cdot 3^2 \cdot 5^1 \\ \mathcal{S}_\mu \textbf{ notation:} \quad 360 &= (2 \cdot 3 \cdot 5)^1 \cdot (2 \cdot 3)^1 \cdot (2)^1 \end{aligned}$$

Nested parentheses also expose the primary surplus $s_1$ and the full recursive descent down to $s_3 = 1$:

* **Isolating primary surplus $s_1$:** $360 = \underbrace{\big((2 \cdot 3)^1 \cdot (2)^1\big)}_{s_1} \cdot \underbrace{(2 \cdot 3 \cdot 5)^1}_{R_1^{k_1}}$
* **Full recursive descent to $1$:** $360 = \Big(\big(1 \cdot (2)^1\big) \cdot (2 \cdot 3)^1\Big) \cdot (2 \cdot 3 \cdot 5)^1$
* **When a shared exponent exceeds $1$ (example with $72$):**

$$72 = 2^3 \cdot 3^2 \quad \Longleftrightarrow \quad 72 = (2 \cdot 3)^2 \cdot (2)^1 = \big(1 \cdot (2)^1\big) \cdot (2 \cdot 3)^2$$



Whereas classical factorization groups factors *vertically* by prime base ($2^3$, $3^2$, $5^1$), the $\mathcal{S}_\mu$ representation slices the integer *horizontally* into shared-exponent layers, revealing a strict set inclusion across parenthesized groups: $(2) \subset (2 \cdot 3) \subset (2 \cdot 3 \cdot 5)$.

| Feature | Classical Factorization | $\mathcal{S}_\mu$ Canonical Stratification |
| --- | --- | --- |
| **Canonical form** | $N = p_1^{a_1} \cdot p_2^{a_2} \cdots p_r^{a_r}$ *(flat)* | $N = R_1^{k_1} \cdot R_2^{k_2} \cdots R_m^{k_m}$ *(nested)* |
| **Building block** | Isolated prime factor $p_i$ | Square-free base (*repère*) $R_i$ |
| **Generation** | Trial division | Additive network and co-factor inheritance |
| **Ordering relation** | Increasing prime bases ($p_1 < \dots < p_r$) | Strict divisibility chain ($R_m \mid \dots \mid R_2 \mid R_1$) |
| **Immediate insight** | Individual prime multiplicities | Principal base $R_1^{k_1}$ + full anatomy of surplus $s_1$ |

### 4. Division-Free Arithmetic: Strata Scission

Once both numerator and denominator are expressed as strata, simplifying a fraction reduces to intersecting root sets:

* Whenever a numerator stratum and a denominator stratum share prime roots, those common roots cancel out up to their minimum shared exponent.
* Any spared roots remain intact as a smaller residual stratum. Evaluating a product such as $\frac{35}{90} \times \frac{72}{100}$ resolves directly to $\frac{7^1}{5^2} = \frac{7}{25}$, without computing a GCD or performing a single numerical division.
****************************************************************
> **Exactitude arithmétique et précision structurelle du modèle $\mathcal{S}_\mu$.** Sur le plan numérique, la représentation stratifiée garantit une exactitude rationnelle absolue : contrairement aux calculs en virgule flottante sujets aux erreurs d'arrondi ou aux produits d'entiers naïfs exposés aux dépassements de capacité (*overflow*) avant réduction, la scission des strates à la volée maintient des grandeurs bornées et exactes à chaque étape du calcul. Mais le véritable gain de $\mathcal{S}_\mu$ face à la décomposition classique en facteurs premiers réside dans sa **précision structurelle** : là où la factorisation traditionnelle disperse l'information selon les multiplicités locales de chaque base première, la stratification en révèle immédiatement la géométrie multiplicative globale. Elle expose en lecture directe le radical maximal sans facteur carré ($R_1$), le statut *square-free* de l'entier (au cœur de la fonction $\mu$ de Möbius), l'existence d'une puissance parfaite (condensée en une strate unique $R_1^{k_1}$) ainsi que l'anatomie complète du surplus $s_1$ — tout en assurant l'ensemble de ces propriétés et opérations rationnelles sans jamais recourir à la division.

> **Arithmetic Accuracy and Structural Precision of the $\mathcal{S}_\mu$ Model.** Numerically, the stratified representation guarantees absolute rational exactness: unlike floating-point arithmetic prone to rounding errors, or naive integer products exposed to overflow prior to reduction, on-the-fly strata scission keeps values bounded and exact at every step of the computation. However, the primary advantage of $\mathcal{S}_\mu$ over classical prime factorization lies in its **structural precision**: whereas traditional factorization scatters information across the local multiplicities of individual prime bases, stratification immediately exposes the integer's global multiplicative geometry. It directly reveals the maximal square-free radical ($R_1$), the integer's square-free status (central to the Möbius $\mu$ function), the presence of a perfect power (condensed into a single stratum $R_1^{k_1}$), as well as the complete anatomy of the primary surplus $s_1$—all while guaranteeing these structural properties and rational operations without ever resorting to division.
**********************************************************************
L'architecture des données du modèle $\mathcal{S}_\mu$ repose sur trois entités immuables (`record` Java dans le package `org.clprolf.smu.entities`) alimentées par un référentiel pré-calculé (`ReseauSmuStoreImpl`). Aucune donnée redondante ni valeur intermédiaire non canonique n'est stockée en mémoire.

### 1. `Strate` : la brique élémentaire $R^k$

Représente un bloc multiplicatif homogène où toutes les racines premières partagent exactement la même puissance :

* **`long repere` :** le produit $R$ des facteurs premiers de la strate, garanti sans facteur carré ($\mu(R) \neq 0$).
* **`int exposant` :** la multiplicité commune $k \ge 1$ appliquée à l'ensemble du repère.
* **`Set<Long> racines` :** l'ensemble trié et non modifiable (`TreeSet`) des nombres premiers qui divisent $R$. Cet attribut permet au moteur d'opérer par pure intersection d'ensembles lors des scissions de fractions, sans jamais diviser `repere`.

### 2. `NombreSmu` : l'entier stratifié $N = s_1 \cdot R_1^{k_1}$

Modélise tout entier naturel $N \ge 1$ à partir d'un unique champ :

* **`List<Strate> strates` :** la liste immuable des strates canoniques $[R_1^{k_1}, R_2^{k_2}, \dots, R_m^{k_m}]$, ordonnées par repères strictement décroissants ($R_1 > R_2 > \dots > R_m$ avec $R_{i+1} \mid R_i$).
* **Index `0` (`blocPrincipal`) :** porte le socle maximal sans facteur carré $R_1^{k_1}$.
* **Indices `1` à `m - 1` (`stratesSurplus`) :** encodent directement le premier surplus $s_1$ sous forme déjà stratifiée, évitant de stocker un entier brut qu'il faudrait re-décomposer.
* **Liste vide :** représente l'élément neutre multiplicatif $1$.



### 3. `FractionSmu` : le quotient rationnel exact

Encapsule un nombre rationnel positif sans perte de précision ni conversion flottante :

* **`NombreSmu numerateur` :** la stratification canonique du numérateur.
* **`NombreSmu denominateur` :** la stratification canonique du dénominateur. Une fois la fraction réduite par `MoteurSmuImpl`, les ensembles de `racines` du numérateur et du dénominateur sont strictement disjoints.

### 4. `ReseauSmuStoreImpl` : le graphe génératif en mémoire

Côté données de travail (`workers`), le store maintient le réseau additif construit jusqu'à une borne $N_{\max}$ :

* **Table d'indexation des entiers ($1 \dots N_{\max}$) :** associe chaque entier $n$ à son instance `NombreSmu` déjà condensée.
* **Table des facteurs premiers / co-facteurs :** mémorise les relations multiplicatives générées par addition pure lors de l'initialisation du réseau, permettant de reconstruire la carte des exposants d'un entier sans division ni modulo.

---

| Classe / Record | Données stockées | Invariant garanti |
| --- | --- | --- |
| **`Strate`** | `repere`, `exposant`, `racines` | $R = \prod_{p \in \text{racines}} p$ est sans facteur carré et $k \ge 1$. |
| **`NombreSmu`** | `strates` | Emboîtement strict $R_m \mid \dots \mid R_2 \mid R_1$ ; $N = \prod R_i^{k_i}$. |
| **`FractionSmu`** | `numerateur`, `denominateur` | Après réduction, $\text{racines}(\text{num}) \cap \text{racines}(\text{den}) = \emptyset$. |
| **`ReseauSmuStoreImpl`** | Index $n \mapsto \text{NombreSmu}$ | Construction 100 % additive sans opérateur `/` ni `%`. |




The data architecture of the $\mathcal{S}_\mu$ model relies on three immutable entities (Java `record` types in the `org.clprolf.smu.entities` package) fed by a precomputed repository (`ReseauSmuStoreImpl`). Neither redundant data nor non-canonical intermediate values are stored in memory.

### 1. `Strate`: the elementary building block $R^k$

Represents a homogeneous multiplicative block in which all prime roots share the exact same power:

* **`long repere`:** the product $R$ of the stratum's prime factors, guaranteed to be square-free ($\mu(R) \neq 0$).
* **`int exposant`:** the shared multiplicity $k \ge 1$ applied to the entire base (*repère*).
* **`Set<Long> racines`:** the sorted, unmodifiable set (`TreeSet`) of prime numbers dividing $R$. This attribute allows the engine to operate via pure set intersection during fraction scission without ever dividing `repere`.

### 2. `NombreSmu`: the stratified integer $N = s_1 \cdot R_1^{k_1}$

Models any positive integer $N \ge 1$ from a single field:

* **`List<Strate> strates`:** the immutable list of canonical strata $[R_1^{k_1}, R_2^{k_2}, \dots, R_m^{k_m}]$, ordered by strictly decreasing bases ($R_1 > R_2 > \dots > R_m$ with $R_{i+1} \mid R_i$).
* **Index `0` (`blocPrincipal`):** holds the maximal square-free core $R_1^{k_1}$.
* **Indices `1` to `m - 1` (`stratesSurplus`):** directly encode the primary surplus $s_1$ in an already-stratified form, avoiding the need to store a raw integer that would later have to be re-decomposed.
* **Empty list:** represents the multiplicative identity $1$.



### 3. `FractionSmu`: the exact rational quotient

Encapsulates a positive rational number with zero precision loss and no floating-point conversion:

* **`NombreSmu numerateur`:** the canonical stratification of the numerator.
* **`NombreSmu denominateur`:** the canonical stratification of the denominator. Once reduced by `MoteurSmuImpl`, the `racines` sets of the numerator and denominator are strictly disjoint.

### 4. `ReseauSmuStoreImpl`: the in-memory generative graph

On the worker side (`workers`), the store maintains the additive network built up to an upper bound $N_{\max}$:

* **Integer lookup table ($1 \dots N_{\max}$):** maps each integer $n$ to its already-condensed `NombreSmu` instance.
* **Prime factor / co-factor table:** stores the multiplicative relations generated purely by addition during network initialization, allowing an integer's exponent map to be reconstructed without division or modulo operations.

---

| Class / Record | Stored Data | Guaranteed Invariant |
| --- | --- | --- |
| **`Strate`** | `repere`, `exposant`, `racines` | $R = \prod_{p \in \text{racines}} p$ is square-free and $k \ge 1$. |
| **`NombreSmu`** | `strates` | Strict nesting $R_m \mid \dots \mid R_2 \mid R_1$; $N = \prod R_i^{k_i}$. |
| **`FractionSmu`** | `numerateur`, `denominateur` | After reduction, $\text{racines}(\text{num}) \cap \text{racines}(\text{den}) = \emptyset$. |
| **`ReseauSmuStoreImpl`** | Index $n \mapsto \text{NombreSmu}$ | 100% additive construction with no `/` or `%` operators. |

********************************************
Dans l'exemple de `Main`, l'agent principal (`MoteurSmuImpl`) calcule le produit $\frac{35}{90} \times \frac{72}{100}$ sans jamais effectuer la moindre division (`/`) ni le moindre modulo (`%`). Tout repose sur une règle unique : **l'intersection des ensembles `racines**` entre une strate du numérateur et une strate du dénominateur, suivie d'une simple soustraction d'exposants.

### État initial : mise en commun des strates

L'agent reçoit les deux fractions déjà stratifiées par `ReseauSmuStoreImpl` et fusionne leurs listes de strates :

$$\frac{35^1}{30^1 \cdot 3^1} \times \frac{6^2 \cdot 2^1}{10^2} \longrightarrow \frac{35^1 \cdot 6^2 \cdot 2^1}{30^1 \cdot 3^1 \cdot 10^2}$$

En facteurs premiers (`racines`), l'agent manipule deux listes de blocs :

* **Numérateur :** $(5 \cdot 7)^1 \cdot (2 \cdot 3)^2 \cdot (2)^1$
* **Dénominateur :** $(2 \cdot 3 \cdot 5)^1 \cdot (3)^1 \cdot (2 \cdot 5)^2$

---

### Déroulement des 5 scissions successives de l'agent

À chaque confrontation entre une strate haute et une strate basse, l'agent calcule l'intersection $I = \text{racines}_{\text{num}} \cap \text{racines}_{\text{den}}$. Dès que $I \neq \emptyset$, il annule l'exposant commun $k_{\text{comm}} = \min(k_{\text{num}}, k_{\text{den}})$ et reconstruit chaque `repere` restant uniquement en multipliant ses racines survivantes.

#### 1. Confrontation de $35^1$ et $30^1$ (simplification partielle)

* **Ensembles :** $\{5, 7\} \cap \{2, 3, 5\} = \{5\}$, avec $k_{\text{comm}} = \min(1, 1) = 1$.
* **Scission :** On retire $\{5\}$ des deux côtés. Au numérateur il reste $\{7\} \to 7^1$ ; au dénominateur il reste $\{2, 3\} \to 6^1$.
* **État de la fraction :**

$$\frac{7^1 \cdot 6^2 \cdot 2^1}{6^1 \cdot 3^1 \cdot 10^2}$$



#### 2. Confrontation de $6^2$ et $6^1$ (absorption d'exposant)

* **Ensembles :** $\{2, 3\} \cap \{2, 3\} = \{2, 3\}$, avec $k_{\text{comm}} = \min(2, 1) = 1$.
* **Scission :** Les racines sont identiques ; on soustrait simplement $1$ aux exposants. Le bloc $6^2$ devient $6^{2-1} = 6^1$, tandis que $6^1$ tombe à l'exposant $0$ et disparaît.
* **État de la fraction :**

$$\frac{7^1 \cdot 6^1 \cdot 2^1}{3^1 \cdot 10^2}$$



#### 3. Confrontation de $6^1$ et $3^1$ (inclusion totale d'un repère)

* **Ensembles :** $\{2, 3\} \cap \{3\} = \{3\}$, avec $k_{\text{comm}} = \min(1, 1) = 1$.
* **Scission :** Au numérateur, $\{2, 3\} \setminus \{3\} = \{2\} \to 2^1$. Au dénominateur, $\{3\} \setminus \{3\} = \emptyset$, la strate $3^1$ s'efface.
* **État de la fraction :**

$$\frac{7^1 \cdot 2^1 \cdot 2^1}{10^2}$$



#### 4. Confrontation de $2^1$ et $10^2$ (scission asymétrique d'une strate)

* **Ensembles :** $\{2\} \cap \{2, 5\} = \{2\}$, avec $k_{\text{comm}} = \min(1, 2) = 1$.
* **Scission :** C'est l'opération la plus emblématique de $\mathcal{S}_\mu$. Le bloc $2^1$ du numérateur est entièrement consommé. Au dénominateur, la strate $10^2$ se fend en deux morceaux :
* la racine commune $\{2\}$ voit son exposant réduit à $2 - 1 = 1 \to 2^1$ ;
* la racine non partagée $\{5\}$ conserve son exposant intact $\to 5^2$.


* **État de la fraction :**

$$\frac{7^1 \cdot 2^1}{5^2 \cdot 2^1}$$



#### 5. Confrontation du second $2^1$ et $2^1$ (annulation exacte)

* **Ensembles :** $\{2\} \cap \{2\} = \{2\}$, avec $k_{\text{comm}} = \min(1, 1) = 1$.
* **Scission :** Les deux strates $2^1$ s'annulent mutuellement et disparaissent des deux listes.
* **État final :**

$$\frac{7^1}{5^2}$$



---

### Bilan des opérations de l'agent

| Étape | Strates confrontées | Racines communes ($I$) | Exposant annulé | Fraction résultante |
| --- | --- | --- | --- | --- |
| **0** | *(Initialisation)* | — | — | $(35^1 \cdot 6^2 \cdot 2^1) / (30^1 \cdot 3^1 \cdot 10^2)$ |
| **1** | $35^1$ vs $30^1$ | $\{5\}$ | $1$ | $(7^1 \cdot 6^2 \cdot 2^1) / (6^1 \cdot 3^1 \cdot 10^2)$ |
| **2** | $6^2$ vs $6^1$ | $\{2, 3\}$ | $1$ | $(7^1 \cdot 6^1 \cdot 2^1) / (3^1 \cdot 10^2)$ |
| **3** | $6^1$ vs $3^1$ | $\{3\}$ | $1$ | $(7^1 \cdot 2^1 \cdot 2^1) / (10^2)$ |
| **4** | $2^1$ vs $10^2$ | $\{2\}$ | $1$ | $(7^1 \cdot 2^1) / (5^2 \cdot 2^1)$ |
| **5** | $2^1$ vs $2^1$ | $\{2\}$ | $1$ | $(7^1) / (5^2)$ |

À l'issue de l'étape 5, l'agent vérifie l'invariant d'irréductibilité : l'union des racines du numérateur ($\{7\}$) et celle du dénominateur ($\{5\}$) sont strictement disjointes ($\{7\} \cap \{5\} = \emptyset$). Il re-condense chaque côté via `NombreSmu.depuisExposants` et retourne la `FractionSmu` canonique `(7^1) / (5^2)`, dont l'évaluation purement multiplicative redonne `7/25`.


In the `Main` example, the primary agent (`MoteurSmuImpl`) computes the product $\frac{35}{90} \times \frac{72}{100}$ without ever performing a single division (`/`) or modulo (`%`) operation. Everything relies on a single rule: **the intersection of the `racines` sets** between a numerator stratum and a denominator stratum, followed by a simple exponent subtraction.

### Initial State: Pooling the Strata

The agent receives both fractions already stratified by `ReseauSmuStoreImpl` and merges their lists of strata:

$$\frac{35^1}{30^1 \cdot 3^1} \times \frac{6^2 \cdot 2^1}{10^2} \longrightarrow \frac{35^1 \cdot 6^2 \cdot 2^1}{30^1 \cdot 3^1 \cdot 10^2}$$

In terms of prime factors (`racines`), the agent manipulates two lists of blocks:

* **Numerator:** $(5 \cdot 7)^1 \cdot (2 \cdot 3)^2 \cdot (2)^1$
* **Denominator:** $(2 \cdot 3 \cdot 5)^1 \cdot (3)^1 \cdot (2 \cdot 5)^2$

---

### Walkthrough of the Agent's 5 Successive Scissions

At each confrontation between a top stratum and a bottom stratum, the agent computes the intersection $I = \text{racines}_{\text{num}} \cap \text{racines}_{\text{den}}$. Whenever $I \neq \emptyset$, it cancels out the shared exponent $k_{\text{comm}} = \min(k_{\text{num}}, k_{\text{den}})$ and reconstructs each remaining `repere` strictly by multiplying its surviving roots.

#### 1. Confrontation of $35^1$ and $30^1$ (partial simplification)

* **Sets:** $\{5, 7\} \cap \{2, 3, 5\} = \{5\}$, with $k_{\text{comm}} = \min(1, 1) = 1$.
* **Scission:** We remove $\{5\}$ from both sides. In the numerator, $\{7\} \to 7^1$ remains; in the denominator, $\{2, 3\} \to 6^1$ remains.
* **Fraction state:**

$$\frac{7^1 \cdot 6^2 \cdot 2^1}{6^1 \cdot 3^1 \cdot 10^2}$$



#### 2. Confrontation of $6^2$ and $6^1$ (exponent absorption)

* **Sets:** $\{2, 3\} \cap \{2, 3\} = \{2, 3\}$, with $k_{\text{comm}} = \min(2, 1) = 1$.
* **Scission:** The roots are identical; we simply subtract $1$ from the exponents. The $6^2$ block becomes $6^{2-1} = 6^1$, while $6^1$ drops to exponent $0$ and vanishes.
* **Fraction state:**

$$\frac{7^1 \cdot 6^1 \cdot 2^1}{3^1 \cdot 10^2}$$



#### 3. Confrontation of $6^1$ and $3^1$ (complete base inclusion)

* **Sets:** $\{2, 3\} \cap \{3\} = \{3\}$, with $k_{\text{comm}} = \min(1, 1) = 1$.
* **Scission:** In the numerator, $\{2, 3\} \setminus \{3\} = \{2\} \to 2^1$. In the denominator, $\{3\} \setminus \{3\} = \emptyset$, so the $3^1$ stratum is eliminated.
* **Fraction state:**

$$\frac{7^1 \cdot 2^1 \cdot 2^1}{10^2}$$



#### 4. Confrontation of $2^1$ and $10^2$ (asymmetric stratum scission)

* **Sets:** $\{2\} \cap \{2, 5\} = \{2\}$, with $k_{\text{comm}} = \min(1, 2) = 1$.
* **Scission:** This is the most emblematic operation of $\mathcal{S}_\mu$. The numerator's $2^1$ block is completely consumed. In the denominator, the $10^2$ stratum splits into two pieces:
* the shared root $\{2\}$ has its exponent reduced to $2 - 1 = 1 \to 2^1$;
* the unshared root $\{5\}$ keeps its exponent intact $\to 5^2$.


* **Fraction state:**

$$\frac{7^1 \cdot 2^1}{5^2 \cdot 2^1}$$



#### 5. Confrontation of the second $2^1$ and $2^1$ (exact cancellation)

* **Sets:** $\{2\} \cap \{2\} = \{2\}$, with $k_{\text{comm}} = \min(1, 1) = 1$.
* **Scission:** Both $2^1$ strata cancel each other out and disappear from both lists.
* **Final state:**

$$\frac{7^1}{5^2}$$



---

### Summary of the Agent's Operations

| Step | Confronted Strata | Shared Roots ($I$) | Cancelled Exponent | Resulting Fraction |
| --- | --- | --- | --- | --- |
| **0** | *(Initialization)* | — | — | $(35^1 \cdot 6^2 \cdot 2^1) / (30^1 \cdot 3^1 \cdot 10^2)$ |
| **1** | $35^1$ vs $30^1$ | $\{5\}$ | $1$ | $(7^1 \cdot 6^2 \cdot 2^1) / (6^1 \cdot 3^1 \cdot 10^2)$ |
| **2** | $6^2$ vs $6^1$ | $\{2, 3\}$ | $1$ | $(7^1 \cdot 6^1 \cdot 2^1) / (3^1 \cdot 10^2)$ |
| **3** | $6^1$ vs $3^1$ | $\{3\}$ | $1$ | $(7^1 \cdot 2^1 \cdot 2^1) / (10^2)$ |
| **4** | $2^1$ vs $10^2$ | $\{2\}$ | $1$ | $(7^1 \cdot 2^1) / (5^2 \cdot 2^1)$ |
| **5** | $2^1$ vs $2^1$ | $\{2\}$ | $1$ | $(7^1) / (5^2)$ |

At the end of step 5, the agent satisfies the irreducibility invariant: the union of the numerator's roots ($\{7\}$) and that of the denominator ($\{5\}$) are strictly disjoint ($\{7\} \cap \{5\} = \emptyset$). It re-condenses each side via `NombreSmu.depuisExposants` and returns the canonical `FractionSmu` `(7^1) / (5^2)`, whose purely multiplicative evaluation yields `7/25`.
***************************************
**Version française**

Contrairement aux algorithmes classiques de calcul fractionnaire — qu'ils reposent sur l'algorithme d'Euclide (cascades de divisions euclidiennes et risque de débordement intermédiaire lors des produits) ou sur la décomposition traditionnelle en facteurs premiers (qui exige encore des divisions par essais successifs pour isoler chaque puissance de nombre premier $p^k$ atome par atome) —, le modèle $\mathcal{S}_\mu$ élimine à la fois la division et la multiplication de tout le raisonnement algébrique. D'une part, le réseau se génère de proche en proche par de simples incréments additifs (`ReseauSmuStoreImpl`), révélant les strates de repères sans facteur carré ($R_i^{k_i}$) sans recourir à la moindre division d'essai ni au moindre produit. D'autre part, au sein de l'agent principal (`MoteurSmuImpl`), multiplier deux fractions se réduit à une concaténation de listes de strates, diviser revient à inverser ces listes avant de les concaténer, simplifier opère exclusivement par intersection d'ensembles (`racines`) et soustraction d'exposants, et re-canoniser le résultat consiste uniquement à additionner les exposants survivants. Dès lors, le calcul effectif du produit des racines pour évaluer la valeur numérique d'un repère ($R = \prod p_i$) ou d'une fraction finale n'est plus une nécessité opératoire, mais une simple projection facultative destinée à la lecture humaine : de bout en bout, $\mathcal{S}_\mu$ convertit l'arithmétique multiplicative en pure manipulation d'ensembles et en additions d'exposants.

---

**English version**

Unlike classical fraction-arithmetic algorithms—whether they rely on Euclid's algorithm (cascades of Euclidean divisions and the risk of intermediate overflow during multiplication) or on traditional prime factorization (which still requires trial divisions to extract each prime power $p^k$ atom by atom)—the $\mathcal{S}_\mu$ model eliminates both division and multiplication from the entire algebraic reasoning process. On the one hand, the network is generated incrementally through simple additive steps (`ReseauSmuStoreImpl`), uncovering strata of square-free *repères* ($R_i^{k_i}$) without ever resorting to trial divisions or products. On the other hand, within the primary agent (`MoteurSmuImpl`), multiplying two fractions reduces to concatenating lists of strata, dividing merely swaps those lists before concatenation, simplifying operates exclusively via set intersections (`racines`) and exponent subtraction, and re-canonicalizing the result consists solely of adding the surviving exponents. Consequently, actually computing the product of the roots to evaluate the numerical value of a *repère* ($R = \prod p_i$) or a final fraction is no longer an operational requirement, but an optional final projection for human readability: end-to-end, $\mathcal{S}_\mu$ transforms multiplicative arithmetic into pure set manipulation and exponent addition.
********************************************
Dans l'architecture du système, `MoteurSmuImpl` agit comme un **moteur de réécriture d'état gouverné par des règles** : il ne calcule pas une formule de bout en bout, il fait converger deux listes de strates vers un point fixe irréductible par transformations locales successives.

Expliquer précisément ce mécanisme dans ton papier est capital, car c'est lui qui garantit à la fois la **sûreté d'exécution** en mémoire et la **preuve d'irréductibilité** du résultat.

---

### 1. Le cycle en trois temps de l'agent : Balayer, Scinder, Réinitialiser

La méthode `simplifier` repose sur deux boucles imbriquées pilotées par un drapeau d'état (`do ... while (modification)`). Le travail de l'agent obéit à un protocole strict :

1. **Exploration ordonnée (le balayage cartésien) :** L'agent fixe la première strate du numérateur (`i = 0`) et la confronte successivement à chaque strate du dénominateur (`j = 0, 1, 2...`). Tant que l'intersection $I = \text{racines}(N_i) \cap \text{racines}(D_j)$ est vide, il ignore la paire sans modifier les listes et passe à la strate suivante. Une fois toutes les strates du dénominateur testées sans succès, il incrémente `i` et recommence.
2. **Interruption et mutation atomique (la scission) :** Dès la **première** intersection non vide ($I \neq \emptyset$), l'agent suspend l'exploration. Il consomme l'exposant partagé $k_{\text{comm}} = \min(k_i, k_j)$, remplace les deux strates confrontées par leurs résidus éventuels ($0$, $1$ ou $2$ nouvelles strates par côté), bascule `modification = true` et sort immédiatement des boucles internes (`break`).
3. **Réinitialisation à l'origine `(0, 0)` :** Plutôt que de poursuivre le balayage avec des curseurs devenus instables, l'agent relance l'exploration depuis le tout début des deux listes (`i = 0, j = 0`).

---

### 2. Pourquoi ce retour à zéro est indispensable (3 garanties)

Ce mécanisme de « redémarrage immédiat après chaque scission » n'est pas un détail d'implémentation, il assure trois propriétés mathématiques et algorithmiques :

* **Neutralisation des décalages d'index lors des scissions asymétriques :** Lorsqu'une strate composée se fend en deux morceaux distincts (par exemple $10^2$ confronté à $2^1$ qui éclate en $2^1$ et $5^2$), la taille de la liste augmente et tous les index suivants sont décalés. Repartir de `(0, 0)` élimine tout risque de sauter une strate ou de corrompre l'itération.
* **Prise en charge immédiate des résidus fraîchement créés :** Une strate résiduelle nouvellement insérée (comme le $2^1$ issu de la scission de $6^1$) peut posséder une racine commune avec une strate située plus tôt dans la liste d'en face. Le retour à `(0, 0)` garantit qu'elle entre immédiatement dans le cycle de confrontation.
* **Certificat constructif d'irréductibilité (condition d'arrêt) :** L'agent ne s'arrête que lorsqu'un **balayage complet** de toutes les paires $(i, j)$ s'achève sans déclencher la moindre scission (`modification == false`). Cette passe blanche finale constitue la preuve mécanique que $\left(\bigcup \text{racines}_{\text{num}}\right) \cap \left(\bigcup \text{racines}_{\text{den}}\right) = \emptyset$ : la fraction est garantie irréductible avant même la phase de canonisation.

---

### 3. La séparation des rôles dans le paradigme Clprolf

C'est à ce niveau précis que le découpage Clprolf prend tout son sens :

* Les **`entities`** (`Strate`, `NombreSmu`, `FractionSmu`) restent des structures de données passives et atomiques qui ne savent pas se simplifier elles-mêmes.
* L'**`agent`** (`MoteurSmuImpl`) détient seul la dynamique de décision : il observe les ensembles `racines`, déclenche la scission dès qu'une intersection apparaît, et orchestre la convergence des listes jusqu'à l'équilibre.

Within the system architecture, `MoteurSmuImpl` operates as a **rule-driven state-rewriting engine**: rather than evaluating an arithmetic formula end-to-end, it drives two lists of strata toward an irreducible fixed point through local, atomic transformations.

### 1. The Agent's Three-Phase Cycle: Scan, Split, and Reset

The `simplifier` procedure relies on two nested loops governed by a state flag (`do ... while (modified)`). At each iteration, the agent enforces a strict three-phase protocol:

1. **Ordered Exploration (Cartesian Scan):** The agent selects the first numerator stratum (`i = 0`) and confronts it sequentially against every denominator stratum (`j = 0, 1, 2...`). Whenever the root intersection $I = \text{racines}(N_i) \cap \text{racines}(D_j)$ is empty, the pair is bypassed without mutating either list. Once all denominator strata have been tested without a match, `i` increments and the scan continues.
2. **Interruption and Atomic Mutation (Stratum Scission):** Upon detecting the **first** non-empty intersection ($I \neq \emptyset$), the agent halts the scan. It extracts the shared exponent $k_{\text{comm}} = \min(k_i, k_j)$, replaces each colliding stratum in place with its surviving residues ($0$, $1$, or $2$ new strata per side), flags `modified = true`, and exits both loops immediately (`break`).
3. **Origin Reset `(0, 0)`:** Rather than advancing cursors whose positions have shifted, the agent restarts the exploration from the head of both lists (`i = 0, j = 0`).

### 2. Algorithmic and Mathematical Guarantees of the Reset

Restarting from `(0, 0)` after every single scission is not a mere implementation convenience; it secures three foundational properties:

* **Elimination of Index-Shift Hazards:** When a composite stratum splits into two distinct components (for instance, $10^2$ colliding with $2^1$ and cleaving into $2^1$ and $5^2$), the list grows and all subsequent indices shift. Resetting to `(0, 0)` eliminates any risk of skipping elements or corrupting list traversal.
* **Immediate Cross-Checking of Fresh Residues:** A newly detached residual stratum (such as $2^1$ cleaved from $6^1$) may share prime roots with an earlier stratum in the opposing list. Returning to `(0, 0)` guarantees that newly created fragments enter the confrontation cycle immediately.
* **Constructive Certificate of Irreducibility:** The agent terminates only when a **full pass** across all $(i, j)$ pairs completes without triggering a single scission (`modified == false`). This final clean sweep serves as a mechanical proof that $\left(\bigcup \text{racines}_{\text{num}}\right) \cap \left(\bigcup \text{racines}_{\text{den}}\right) = \emptyset$, certifying that the fraction is strictly irreducible before canonicalization even begins.

### 3. Formal Operational Logic

```text
procedure SIMPLIFY(numStrata, denStrata):
    do:
        modified <- false
        outerLoop:
        for i from 0 to length(numStrata) - 1:
            for j from 0 to length(denStrata) - 1:
                common <- numStrata[i].racines ∩ denStrata[j].racines
                if common ≠ ∅:
                    kComm <- min(numStrata[i].exponent, denStrata[j].exponent)
                    numResidues <- splitStratum(numStrata[i], common, kComm)
                    denResidues <- splitStratum(denStrata[j], common, kComm)

                    replace numStrata[i] with numResidues
                    replace denStrata[j] with denResidues

                    modified <- true
                    break outerLoop   // Reset scan to (0, 0)
    while modified

    return canonicalize(numStrata), canonicalize(denStrata)

```

### 4. Role Separation in the Clprolf Paradigm

This execution model highlights the clean architectural boundary enforced by Clprolf:

* **Entities (`Strate`, `NombreSmu`, `FractionSmu`):** Passive, immutable structural carriers that hold square-free *repères* and exponents without embedding reduction logic.
* **Agent (`MoteurSmuImpl`):** Encapsulates the decision dynamics—observing `racines` intersections, executing local scissions, and orchestrating convergence to canonical equilibrium.

*********************************************************
**Version française**

Cette uniformité de l'exposant $k$ au sein de chaque strate confère à l'algorithme de scission une **simplicité cognitive** et une transparence rarement atteintes en arithmétique exacte. Là où les algorithmes euclidiens opèrent comme une « boîte noire » numérique — produisant des restes intermédiaires opaques dépourvus de sens structurel —, le moteur $\mathcal{S}_\mu$ instaure une véritable **arithmétique « boîte blanche »** (*explainable arithmetic*). Parce que l'extraction d'une intersection $I$ engendre systématiquement au plus deux résidus homogènes ($R \setminus I$ à l'exposant $k$, et $I$ à l'exposant résiduel $k - k_{\text{comm}}$), la mécanique de réduction se résume à deux différences d'ensembles et une soustraction scalaire, sans branchements conditionnels complexes ni cas limites hétérogènes. Il en résulte un isomorphisme direct entre le formalisme mathématique et son exécution logicielle dans `MoteurSmuImpl` : chaque étape du journal d'exécution (*trace mode*) se lit comme un diagramme de Venn dynamique reproduisant le raisonnement d'un mathématicien qui simplifie en croix sur le papier, rendant l'ensemble du calcul immédiatement auditable, vérifiable et intelligible pour l'humain.

---

**English version**

This uniformity of the exponent $k$ within each stratum endows the scission algorithm with a **cognitive simplicity** and transparency rarely achieved in exact arithmetic. Whereas Euclidean algorithms operate as a numerical "black box"—generating opaque intermediate remainders devoid of structural meaning—the $\mathcal{S}_\mu$ engine establishes a genuine **white-box arithmetic**. Because extracting a root intersection $I$ consistently yields at most two homogeneous residues ($R \setminus I$ at exponent $k$, and $I$ at the residual exponent $k - k_{\text{comm}}$), the reduction logic reduces to two set differences and a single scalar subtraction, free of tangled conditional branches or heterogeneous edge cases. The result is a direct isomorphism between the mathematical formalism and its software execution in `MoteurSmuImpl`: every step recorded by the execution trace reads like a dynamic Venn diagram mirroring a mathematician cross-canceling factors by hand, rendering the entire computation immediately auditable, verifiable, and human-intelligible.
******************************************
**Version française**

**Le tampon de fusion additif : pourquoi la re-canonisation n'est pas une factorisation classique**

À l'issue de la boucle de scission, la phase de canonisation (`canoniser`) agrège les strates survivantes dans une table intermédiaire associant chaque racine première à son exposant cumulé ($p \mapsto \sum k$), avant de reconstruire les strates finales via l'opérateur d'épluchage horizontal (`depuisExposants`). Bien que cette structure intermédiaire rappelle visuellement l'écriture verticale en facteurs premiers ($\prod p_i^{\alpha_i}$), son rôle algorithmique en est l'exact opposé. Dans les approches classiques, la décomposition en facteurs premiers constitue un processus coûteux de *découverte* reposant sur des divisions par essais successifs pour extraire les facteurs d'un entier opaque. Dans le moteur $\mathcal{S}_\mu$, l'ensemble des racines est déjà explicitement isolé au sein des résidus issus des scissions : aucune recherche de diviseur n'a lieu. Cette table agit exclusivement comme un **tampon de fusion additif** (*merge buffer*). Les scissions successives ayant fragmenté certains repères composés en blocs séparés (produisant par exemple une forme éclatée telle que $2^1 \cdot 3^1 \cdot 2^1$), la table se borne à additionner les exposants des racines identiques. L'opérateur `depuisExposants` re-stratifie ensuite ce bilan par soustractions successives du minimum, ressoudant les résidus en repères emboîtés ($R_{i+1} \mid R_i$, soit $6^1 \cdot 2^1$) et garantissant l'unicité canonique de la fraction sans la moindre multiplication ni division.

---

**English version**

**The Additive Merge Buffer: Why Re-Canonicalization Is Not Classical Factorization**

Once the scission loop terminates, the canonicalization phase (`canoniser`) aggregates surviving strata into an intermediate map pairing each prime root with its cumulative exponent ($p \mapsto \sum k$), before rebuilding the final strata via the horizontal peeling operator (`depuisExposants`). While this intermediate map visually resembles vertical prime factorization ($\prod p_i^{\alpha_i}$), its algorithmic role is fundamentally different. In classical methods, prime factorization is an expensive *discovery* process driven by trial divisions to extract unknown factors from an opaque integer. In the $\mathcal{S}_\mu$ engine, all prime roots are already explicitly known and isolated within the surviving residual strata; no divisor search ever takes place. Instead, this map operates strictly as an **additive merge buffer**. Because local scissions fragment composite *repères* into scattered pieces (for instance, yielding an unmerged state such as $2^1 \cdot 3^1 \cdot 2^1$), the buffer merely sums the exponents of identical roots. The `depuisExposants` operator then re-stratifies this tally through iterative minimum-exponent subtraction, welding the fragments back into nested square-free *repères* ($R_{i+1} \mid R_i$, yielding $6^1 \cdot 2^1$) and guaranteeing the canonical uniqueness of the output fraction without a single multiplication or division.

*********************************************
**Version française**

**Dissolution locale des facteurs communs : la simplification sans calcul de PGCD**

Dans l'arithmétique rationnelle classique, la réduction d'une fraction $A / B$ à sa forme irréductible est indissociable du calcul préalable du plus grand commun diviseur, $\text{PGCD}(A, B)$, typiquement obtenu par l'algorithme d'Euclide. Cette approche impose une **résolution globale et opaque** : avant même de pouvoir simplifier la fraction, il faut reconstruire la valeur numérique complète des deux termes, exécuter une suite de divisions euclidiennes coûteuses sur des entiers potentiellement massifs, puis diviser $A$ et $B$ par le résultat obtenu. Le calcul passe ainsi par l'extraction d'un scalaire intermédiaire dont la structure interne demeure totalement invisible.

Le paradigme $\mathcal{S}_\mu$ renverse cette logique en substituant à la recherche d'un diviseur global une **dissolution locale par contact ensembliste**. Au sein de `MoteurSmuImpl`, le PGCD n'est jamais calculé, matérialisé ni invoqué : il s'évapore progressivement au gré des confrontations entre strates. Dès lors que deux strates en vis-à-vis partagent au moins une racine première ($I = \text{racines}(N_i) \cap \text{racines}(D_j) \neq \emptyset$), les facteurs communs s'annulent sur place par simple soustraction des exposants ($k_{\text{comm}} = \min(k_i, k_j)$). Bien que le produit cumulé des blocs $I^{k_{\text{comm}}}$ éliminés au fil des itérations corresponde mathématiquement à $\text{PGCD}(A, B)$, le moteur n'a jamais besoin d'en évaluer la valeur numérique pour atteindre l'état irréductible. La simplification cesse ainsi d'être un problème de division arithmétique pour devenir un processus pur de **réécriture structurelle**, exempt de tout risque de dépassement de capacité (*overflow*) lié à l'évaluation d'entiers géants.

---

**English version**

**Local Dissolution of Common Factors: Fraction Reduction Without GCD Computation**

In classical rational arithmetic, reducing a fraction $A / B$ to its lowest terms is inseparable from first computing the greatest common divisor, $\text{GCD}(A, B)$, typically via the Euclidean algorithm. This standard workflow enforces a **global and opaque resolution**: before any reduction can occur, the full numerical values of both numerator and denominator must be materialized, subjected to a sequence of costly Euclidean divisions over potentially massive integers, and subsequently divided by the resulting scalar. Reduction thus relies on extracting an intermediate integer whose internal prime structure remains entirely hidden.

The $\mathcal{S}_\mu$ paradigm inverts this model by replacing global divisor discovery with **local dissolution through set-theoretic contact**. Within `MoteurSmuImpl`, the GCD is never computed, instantiated, or invoked; instead, it evaporates incrementally through pairwise strata confrontations. Whenever two opposing strata share at least one prime root ($I = \text{racines}(N_i) \cap \text{racines}(D_j) \neq \emptyset$), the shared factors cancel out in place via scalar exponent subtraction ($k_{\text{comm}} = \min(k_i, k_j)$). Although the cumulative product of the eliminated blocks $I^{k_{\text{comm}}}$ across iterations is mathematically equal to $\text{GCD}(A, B)$, the engine never needs to evaluate its numerical value to reach an irreducible form. Fraction simplification is thereby transformed from an arithmetic division problem into a pure **structural rewriting process**, completely immune to integer-overflow hazards associated with evaluating large composite numbers.
*************************************
Voici le plan directeur complet de l'article d'application, structuré pour un format de publication scientifique (type *SoftwareX*, *Journal of Open Source Software* ou *Science of Computer Programming*). Chaque section intègre et articule les briques conceptuelles, mathématiques et architecturales établies précédemment.

---

## Plan complet de l'article d'application

### Titre proposé

* **FR :** *Implémentation de l’arithmétique stratifiée $\mathcal{S}_\mu$ sous le paradigme Clprolf : un moteur de réécriture « boîte blanche » pour la simplification exacte des fractions sans division*
* **EN :** *Implementing $\mathcal{S}_\mu$ Stratified Arithmetic under the Clprolf Paradigm: A White-Box Rewriting Engine for Exact Division-Free Fraction Reduction*

---

### 1. Introduction et motivation : au-delà de l'arithmétique « boîte noire »

* **Rappel du formalisme $\mathcal{S}_\mu$ :** Transition de la factorisation verticale classique ($\prod p_i^{\alpha_i}$) vers la décomposition horizontale en strates sans facteur carré à exposant uniforme ($R_i^{k_i}$).
* **Le verrou des implémentations classiques :** Pourquoi les représentations rationnelles standards (comme `BigFraction`) restent prisonnières de l'évaluation numérique globale et des divisions euclidiennes successives pour le calcul du PGCD.
* **Contribution de l'article :** Présentation de l'architecture logicielle du moteur $\mathcal{S}_\mu$ en Java/Clprolf, démontrant comment la séparation stricte entre ontologie mathématique et agent de réécriture produit une spécification exécutable transparente, immunisée contre l'overflow et directement auditable.

### 2. Architecture logicielle : de la POO classique à la spécification exécutable Clprolf

* **Critique de l'approche orientée objet traditionnelle :** Risque de dilution de la logique mathématique dans des entités mutables (`fraction.simplifier()`, `strate.scinderAvec()`), rendant la preuve de terminaison et l'auditabilité difficiles.
* **Le découpage architectural Clprolf :**
* **Les `entities` (ontologie statique et immuable) :** `Strate`, `NombreSmu` et `FractionSmu` modélisent fidèlement les définitions axiomatiques sans embarquer de comportement algorithmique.
* **L'`agent` (dynamique de décision) :** `MoteurSmuImpl` détient l'exclusivité des règles d'inférence, de mutation locale et de convergence.


* **Contrat d'exécution sans effet de bord :** Analyse de la signature `FractionSmu simplifier(FractionSmu)` qui isole l'espace de travail éphémère (`ArrayList<Strate>`) tout en préservant l'immutabilité des entités d'entrée.

### 3. Encodage des invariants mathématiques dans les structures de données

* **Le rôle du `TreeSet<Long>` pour les repères :**
* Garantir par construction l'axiome « sans facteur carré » ($\mu(R) \neq 0$) via l'unicité ensembliste (`Set`).
* Imposer un ordre canonique croissant déterministe ($2, 3, 5\dots$), indispensable pour la reproductibilité des traces d'exécution et l'égalité structurelle des strates.


* **L'invariant d'uniformité de l'exposant $k$ :** Comment le partage d'un exposant scalaire unique par toutes les racines d'une strate permet d'opérer par différences et intersections d'ensembles (`retainAll`, `removeAll`) plutôt que par calculs arithmétiques.

### 4. Mécanique de l'agent `MoteurSmuImpl` : le cycle « Balayer, Scinder, Réinitialiser »

* **Dissolution locale vs calcul global du PGCD :** Démonstration de l'évaporation progressive des facteurs communs par contact ensembliste ($I = \text{racines}(N_i) \cap \text{racines}(D_j)$) sans jamais calculer ni matérialiser $\text{PGCD}(A, B)$.
* **Protocole opérationnel et pseudo-code formel :**
1. *Balayage cartésien ordonné* des strates du numérateur face à celles du dénominateur.
2. *Scission atomique* dès la première intersection non vide : extraction de $k_{\text{comm}} = \min(k_i, k_j)$ et génération d'au plus deux résidus homogènes par côté.
3. *Réinitialisation à l'origine `(0, 0)*` via `break outerLoop`.


* **Garanties formelles du retour à zéro :** Élimination des décalages d'index lors des scissions asymétriques, prise en charge immédiate des résidus fraîchement créés et certificat constructif d'irréductibilité lors de la passe blanche finale (`modified == false`).

### 5. Re-canonisation par tampon de fusion additif (`depuisExposants`)

* **Le traducteur géométrique (`depuisExposants`) :** Mécanisme d'épluchage horizontal par soustractions successives du minimum ($\min(\alpha)$) permettant de convertir une table de multiplicités en strates emboîtées ($R_{i+1} \mid R_i$).
* **Démystification de l'étape intermédiaire :** Distinction fondamentale entre la factorisation classique (processus coûteux de *découverte* de diviseurs par essais) et le **tampon de fusion additif** (*merge buffer*) de `canoniser`, qui se borne à additionner les exposants de racines déjà isolées pour ressouder les résidus fragmentés (ex. $2^1 \cdot 3^1 \cdot 2^1 \to 6^1 \cdot 2^1$).

### 6. Arithmétique « boîte blanche » (*Explainable Arithmetic*) et traçabilité

* **Isomorphisme code-mathématiques :** Comment la structure de `scinderStrate` reflète directement la partition d'un diagramme de Venn.
* **Étude de cas pas à pas (Trace Mode) :** Déroulement complet d'une réduction complexe illustrant la lisibilité humaine de chaque état intermédiaire, par contraste avec l'opacité des restes de la division euclidienne.

### 7. Évaluation, limites et perspectives

* **Domaine de pertinence :** Supériorité structurelle sur les produits symboliques, les grands exposants et les calculs exacts où la décomposition en strates est disponible ou construite par multiplication (concaténation de strates en $\mathcal{O}(1)$).
* **Complexité et terminaison :** Preuve de terminaison stricte par décroissance de la somme totale des exposants et analyse de la complexité en fonction du nombre de strates (et non de la taille binaire des entiers).
* **Perspectives :** Extension aux opérations additives, parallélisation des confrontations de strates et intégration dans des systèmes de calcul formel (CAS).

---
********************************************
### Version française

#### 1. Introduction et motivation : au-delà de l'arithmétique « boîte noire »

La manipulation exacte des nombres rationnels constitue un pilier fondamental du calcul formel, de l'arithmétique multiprécision et des systèmes de preuve. Dans les bibliothèques logicielles standards (telles que `BigFraction` en Java ou `fractions.Fraction` en Python), la simplification d'une fraction $A / B$ repose invariablement sur un paradigme numérique global : évaluer les valeurs entières du numérateur et du dénominateur, extraire leur plus grand commun diviseur $\text{PGCD}(A, B)$ par l'algorithme d'Euclide, puis effectuer deux divisions entières exactes. Bien que très performante sur des entiers de taille modérée, cette approche opère comme une véritable **« boîte noire » arithmétique**. D'une part, la succession de divisions euclidiennes génère des restes intermédiaires opaques, dépourvus de toute signification structurelle quant à la composition multiplicative des nombres manipulés. D'autre part, le recours préalable à la matérialisation numérique de $A$ et $B$ expose les calculs symboliques ou à grands exposants à une explosion de la taille binaire des opérandes, rendant la réduction coûteuse et vulnérable aux dépassements de capacité (*overflow*).

Le formalisme arithmétique $\mathcal{S}_\mu$, introduit dans nos travaux précédents, propose un renversement géométrique de cette représentation. Plutôt que d'organiser un entier verticalement selon ses facteurs premiers individuels ($\prod p_i^{\alpha_i}$), le modèle $\mathcal{S}_\mu$ le déploie horizontalement sous la forme d'une suite ordonnée de **strates** emboîtées $R_1^{k_1} \cdot R_2^{k_2} \cdots R_m^{k_m}$, où chaque *repère* $R_i$ est un produit sans facteur carré ($\mu(R_i) \neq 0$) affecté d'un exposant scalaire **uniforme** $k_i$. Sur le plan théorique, cette stratification transforme la simplification rationnelle en un processus purement local de confrontation et de scission d'ensembles de racines, éliminant tout recours à la division euclidienne et au calcul préalable du PGCD.

Toutefois, le passage d'une théorie algébrique élégante à une implémentation logicielle rigoureuse soulève un défi architectural majeur. Dans une approche orientée objet classique, la logique de simplification tend à se disperser au sein des structures de données elles-mêmes (via des méthodes mutables sur les fractions ou les strates), brouillant la frontière entre la définition statique des objets mathématiques et la dynamique de leur transformation. Pour préserver la pureté formelle du modèle $\mathcal{S}_\mu$, cet article présente son implémentation de référence conçue selon le **paradigme Clprolf** (*Class-Role-Object-Like Framework*). En imposant une séparation stricte entre des **entités** passives et immuables (`Strate`, `NombreSmu`, `FractionSmu`) et un **agent** de réécriture actif (`MoteurSmuImpl`), l'architecture logicielle devient le miroir isomorphe de la spécification mathématique.

Les contributions de cet article d'application sont triples :

1. **Une spécification exécutable rigoureuse :** Nous montrons comment le découpage architectural Clprolf et l'encodage des invariants dans des structures ordonnées (`TreeSet`) garantissent par construction les axiomes du modèle $\mathcal{S}_\mu$, éliminant tout effet de bord lors des réductions.
2. **Un moteur de réécriture sans PGCD ni division :** Nous détaillons le protocole opérationnel de l'agent `MoteurSmuImpl` (*balayer, scinder, réinitialiser*) ainsi que son opérateur de re-canonisation par tampon de fusion additif (`depuisExposants`), prouvant comment les facteurs communs s'évaporent localement sans évaluation numérique globale.
3. **Une arithmétique « boîte blanche » (*explainable arithmetic*) :** Nous illustrons comment l'uniformité de l'exposant au sein de chaque strate produit une trace d'exécution directement intelligible pour l'humain, offrant une transparence et une auditabilité inédites pour l'enseignement, la vérification formelle et le calcul symbolique.

---

### English Version

#### 1. Introduction and Motivation: Beyond "Black-Box" Arithmetic

The exact manipulation of rational numbers is a foundational pillar of computer algebra, arbitrary-precision arithmetic, and formal proof systems. In standard software libraries (such as Java's `BigFraction` or Python's `fractions.Fraction`), reducing a fraction $A / B$ invariably relies on a global numerical paradigm: materializing the integer values of both numerator and denominator, extracting their greatest common divisor $\text{GCD}(A, B)$ via the Euclidean algorithm, and performing two exact integer divisions. While efficient for moderate-sized integers, this workflow operates as an opaque **arithmetic "black box."** On the one hand, repeated Euclidean divisions produce intermediate remainders devoid of any structural meaning regarding the multiplicative composition of the operands. On the other hand, requiring full numerical evaluation prior to reduction exposes symbolic computations and high-exponent expressions to operand bit-length explosion, increasing computational cost and vulnerability to integer-overflow hazards.

The $\mathcal{S}_\mu$ arithmetic formalism, introduced in our foundational work, establishes a geometric inversion of this representation. Rather than organizing an integer vertically by individual prime powers ($\prod p_i^{\alpha_i}$), the $\mathcal{S}_\mu$ model unfolds it horizontally into a nested sequence of **strata** $R_1^{k_1} \cdot R_2^{k_2} \cdots R_m^{k_m}$, where each *repère* $R_i$ is a square-free product ($\mu(R_i) \neq 0$) raised to a **uniform** scalar exponent $k_i$. Theoretically, this stratification transforms rational simplification into a purely local process of set-theoretic confrontation and scission across root sets, entirely eliminating Euclidean division and global GCD computation.

Translating an elegant algebraic theory into a rigorous software implementation nevertheless presents a critical architectural challenge. Under conventional object-oriented design, reduction logic tends to scatter across data structures themselves (through mutable methods embedded within fraction or stratum classes), blurring the boundary between the static definition of mathematical objects and the dynamics of their transformation. To preserve the formal purity of the $\mathcal{S}_\mu$ model, this paper presents its reference implementation engineered under the **Clprolf paradigm**. By enforcing a strict separation between passive, immutable **entities** (`Strate`, `NombreSmu`, `FractionSmu`) and an active rewriting **agent** (`MoteurSmuImpl`), the software architecture serves as a direct isomorphic mirror of the mathematical specification.

The contributions of this application paper are threefold:

1. **A Rigorous Executable Specification:** We demonstrate how Clprolf's architectural separation and the encoding of invariants within ordered collections (`TreeSet`) enforce the axioms of the $\mathcal{S}_\mu$ model by construction, ensuring side-effect-free fraction reduction.
2. **A Division-Free, GCD-Free Rewriting Engine:** We detail the operational protocol of the `MoteurSmuImpl` agent (*scan, split, and reset*) alongside its additive merge-buffer re-canonicalization operator (`depuisExposants`), establishing how common factors dissolve locally without global numerical evaluation.
3. **White-Box Arithmetic:** We illustrate how exponent uniformity within each stratum yields a human-intelligible execution trace, providing unprecedented transparency and auditability for education, formal verification, and symbolic computation.
******************************************

### Version française

#### 7. Évaluation formelle : preuve de terminaison, complexité et domaine de pertinence

Au-delà de sa lisibilité architecturale, l'implémentation de l'agent `MoteurSmuImpl` repose sur des garanties mathématiques strictes qui assurent l'arrêt systématique de la boucle de réécriture et bornent le coût des opérations indépendamment de la grandeur numérique des opérandes.

##### 7.1. Preuve de terminaison de la boucle de réécriture

Soit un état intermédiaire du moteur composé d'une liste de strates au numérateur $\mathcal{N} = [N_1, \dots, N_p]$ et d'une liste au dénominateur $\mathcal{D} = [D_1, \dots, D_q]$, où chaque strate $S$ possède un repère fini non vide $R(S)$ et un exposant entier strictement positif $k(S) \in \mathbb{N}^*$.

Définissons le **potentiel total de multiplicité** $\Phi(\mathcal{N}, \mathcal{D})$ comme la somme des degrés pondérés de toutes les strates présentes dans les deux listes :


$$\Phi(\mathcal{N}, \mathcal{D}) = \sum_{S \in \mathcal{N}} \vert{}R(S)\vert{} \cdot k(S) + \sum_{S \in \mathcal{D}} \vert{}R(S)\vert{} \cdot k(S)$$

où $\vert{}R(S)\vert{} \ge 1$ désigne le nombre de racines premières distinctes du repère de la strate $S$. Par construction, $\Phi(\mathcal{N}, \mathcal{D}) \in \mathbb{N}$ est un entier naturel fini.

À chaque itération de la boucle `do ... while (modified)` où une intersection non vide $I = R(N_i) \cap R(D_j) \neq \emptyset$ est détectée (impliquant $\vert{}I\vert{} \ge 1$ et $k_{\text{comm}} = \min(k(N_i), k(D_j)) \ge 1$), l'opération de scission remplace $N_i$ et $D_j$ par leurs résidus respectifs :

* Pour $N_i$, les racines restantes $R(N_i) \setminus I$ conservent l'exposant $k(N_i)$, tandis que les racines communes $I$ voient leur exposant réduit à $k(N_i) - k_{\text{comm}}$. La contribution de $N_i$ au potentiel varie donc de :

$$\Delta \Phi_{N_i} = \left(\vert{}R(N_i) \setminus I\vert{} \cdot k(N_i) + \vert{}I\vert{} \cdot (k(N_i) - k_{\text{comm}})\right) - \vert{}R(N_i)\vert{} \cdot k(N_i) = -\vert{}I\vert{} \cdot k_{\text{comm}}$$


* Symétriquement, la contribution de $D_j$ varie exactement de $\Delta \Phi_{D_j} = -\vert{}I\vert{} \cdot k_{\text{comm}}$.

La variation globale du potentiel à chaque scission est par conséquent :


$$\Delta \Phi = \Phi_{\text{après}} - \Phi_{\text{avant}} = -2 \cdot \vert{}I\vert{} \cdot k_{\text{comm}} \le -2$$

La fonction $\Phi$ constitue un **variant de boucle** entier, borné inférieurement par $0$ et strictement décroissant d'au moins $2$ unités à chaque mutation. La boucle `simplifier` termine donc nécessairement en au plus $\lfloor \Phi_0 / 2 \rfloor$ scissions, sans possibilité de cycle infini malgré la réinitialisation systématique des curseurs à `(0, 0)`.

##### 7.2. Complexité algorithmique : indépendance vis-à-vis de la taille binaire

Contrairement aux algorithmes euclidiens dont le coût dépend de la valeur numérique des entiers (ou de leur longueur binaire $\log_2 N$), la complexité de `MoteurSmuImpl` est gouvernée exclusivement par la **structure combinatoire des strates** :

* **Nombre de scissions :** Soit $\Omega(A \cdot B) = \sum \alpha_i$ le nombre total de facteurs premiers (comptés avec multiplicité) du numérateur et du dénominateur initiaux. Puisque chaque scission élimine au moins un facteur commun au numérateur et au dénominateur ($\vert{}I\vert{} \cdot k_{\text{comm}} \ge 1$), le nombre total de scissions $K$ est strictement borné par $K \le \min(\Omega(A), \Omega(B))$.
* **Coût d'une itération :** Soit $m$ le nombre maximal de strates actives par liste et $r$ la cardinalité maximale d'un repère. Entre deux scissions, le balayage cartésien teste au plus $m^2$ paires de strates. Chaque test d'intersection et chaque scission sur des ensembles ordonnés (`TreeSet`) s'exécute en $\mathcal{O}(r)$ opérations élémentaires. Le coût total de la phase de réduction est ainsi de l'ordre de $\mathcal{O}(K \cdot m^2 \cdot r)$.
* **Coût de la re-canonisation (`depuisExposants`) :** L'agrégation dans le tampon de fusion additif parcourt linéairement les strates survivantes en $\mathcal{O}(m \cdot r)$, et l'épluchage horizontal reconstruit les strates canoniques en $\mathcal{O}(m_{\text{final}} \cdot r)$.

L'exposant $k$ n'intervient que par des comparaisons (`min`) et des soustractions scalaires : une strate $R^{10^9}$ se simplifie exactement dans le même temps qu'une strate $R^2$, là où l'évaluation numérique classique provoquerait une saturation immédiate de la mémoire.

##### 7.3. Domaine de pertinence et limites opérationnelles

Cette analyse met en évidence la complémentarité entre l'arithmétique $\mathcal{S}_\mu$ et les bibliothèques rationnelles classiques :

| Critère | Arithmétique classique (`BigFraction`) | Moteur $\mathcal{S}_\mu$ (`MoteurSmuImpl`) |
| --- | --- | --- |
| **Multiplication de fractions** | $\mathcal{O}(n \log n)$ (produit d'entiers) + PGCD | $\mathcal{O}(1)$ (concaténation des listes de strates) |
| **Grands exposants ($R^{10^6}$)** | Explosion mémoire / temps exponentiel | Coût constant (exposant scalaire) |
| **Addition de fractions ($A/B + C/D$)** | Native (mise au même dénominateur) | Coûteuse (nécessite une re-stratification de somme) |
| **Lisibilité des étapes** | Opaque (restes euclidiens) | Totale (traces ensemblistes « boîte blanche ») |

Le moteur $\mathcal{S}_\mu$ excelle ainsi dans les environnements où les nombres sont construits par **composition multiplicative, élévation à la puissance ou calcul symbolique** (systèmes de calcul formel, vérification de preuves, enseignement de l'arithmétique), tandis que les opérations purement additives sur des entiers denses non factorisés restent le domaine privilégié des représentations positionnelles classiques.

---

### English Version

#### 7. Formal Evaluation: Termination Proof, Complexity, and Scope of Applicability

Beyond its architectural clarity, the `MoteurSmuImpl` agent is backed by strict mathematical guarantees that ensure deterministic termination of the rewriting loop and bound operational costs independently of the numerical magnitude of the operands.

##### 7.1. Termination Proof of the Rewriting Loop

Consider an intermediate engine state consisting of a numerator strata list $\mathcal{N} = [N_1, \dots, N_p]$ and a denominator strata list $\mathcal{D} = [D_1, \dots, D_q]$, where each stratum $S$ holds a finite non-empty *repère* $R(S)$ and a strictly positive integer exponent $k(S) \in \mathbb{N}^*$.

Define the **total multiplicity potential** $\Phi(\mathcal{N}, \mathcal{D})$ as the sum of weighted degrees across all strata in both lists:


$$\Phi(\mathcal{N}, \mathcal{D}) = \sum_{S \in \mathcal{N}} \vert{}R(S)\vert{} \cdot k(S) + \sum_{S \in \mathcal{D}} \vert{}R(S)\vert{} \cdot k(S)$$

where $\vert{}R(S)\vert{} \ge 1$ denotes the number of distinct prime roots in the *repère* of stratum $S$. By construction, $\Phi(\mathcal{N}, \mathcal{D}) \in \mathbb{N}$ is a finite non-negative integer.

At every iteration of the `do ... while (modified)` loop in which a non-empty intersection $I = R(N_i) \cap R(D_j) \neq \emptyset$ is detected (implying $\vert{}I\vert{} \ge 1$ and $k_{\text{comm}} = \min(k(N_i), k(D_j)) \ge 1$), the scission operation replaces $N_i$ and $D_j$ with their respective residues:

* For $N_i$, the untouched roots $R(N_i) \setminus I$ retain exponent $k(N_i)$, whereas the shared roots $I$ have their exponent reduced to $k(N_i) - k_{\text{comm}}$. The contribution of $N_i$ to the potential therefore changes by:

$$\Delta \Phi_{N_i} = \left(\vert{}R(N_i) \setminus I\vert{} \cdot k(N_i) + \vert{}I\vert{} \cdot (k(N_i) - k_{\text{comm}})\right) - \vert{}R(N_i)\vert{} \cdot k(N_i) = -\vert{}I\vert{} \cdot k_{\text{comm}}$$


* Symmetrically, the contribution of $D_j$ changes by exactly $\Delta \Phi_{D_j} = -\vert{}I\vert{} \cdot k_{\text{comm}}$.

The net change in potential at each scission step is consequently:


$$\Delta \Phi = \Phi_{\text{after}} - \Phi_{\text{before}} = -2 \cdot \vert{}I\vert{} \cdot k_{\text{comm}} \le -2$$

The function $\Phi$ acts as a non-negative integer **loop variant**, bounded below by $0$ and strictly decreasing by at least $2$ units upon every mutation. Consequently, the `simplifier` loop is guaranteed to terminate in at most $\lfloor \Phi_0 / 2 \rfloor$ scissions, precluding infinite loops despite resetting the scan cursors to `(0, 0)` after each mutation.

##### 7.2. Algorithmic Complexity: Independence from Bit-Length Magnitude

Unlike Euclidean algorithms whose runtime scales with the numerical magnitude of the integers (or their binary bit-length $\log_2 N$), the complexity of `MoteurSmuImpl` is governed purely by the **combinatorial structure of the strata**:

* **Number of Scissions:** Let $\Omega(A \cdot B) = \sum \alpha_i$ denote the total number of prime factors (counted with multiplicity) in the initial numerator and denominator. Since each scission cancels at least one shared prime factor from both sides ($\vert{}I\vert{} \cdot k_{\text{comm}} \ge 1$), the total number of scissions $K$ is strictly bounded by $K \le \min(\Omega(A), \Omega(B))$.
* **Per-Iteration Cost:** Let $m$ be the maximum number of active strata per list and $r$ be the maximum cardinality of a *repère*. Between two scissions, the Cartesian scan inspects at most $m^2$ strata pairs. Each intersection check and scission over ordered sets (`TreeSet`) executes in $\mathcal{O}(r)$ elementary operations, yielding an overall reduction complexity of $\mathcal{O}(K \cdot m^2 \cdot r)$.
* **Re-Canonicalization Cost (`depuisExposants`):** Aggregation into the additive merge buffer traverses surviving strata linearly in $\mathcal{O}(m \cdot r)$, and horizontal peeling reconstructs the canonical strata in $\mathcal{O}(m_{\text{final}} \cdot r)$.

Crucially, the exponent $k$ participates solely through scalar comparisons (`min`) and subtractions: a stratum $R^{10^9}$ reduces in the exact same time as $R^2$, whereas classical numerical evaluation would trigger immediate memory exhaustion.

##### 7.3. Scope of Applicability and Operational Trade-Offs

This complexity profile highlights the structural complementarity between $\mathcal{S}_\mu$ arithmetic and conventional rational libraries:

| Criterion | Classical Arithmetic (`BigFraction`) | $\mathcal{S}_\mu$ Engine (`MoteurSmuImpl`) |
| --- | --- | --- |
| **Fraction Multiplication** | $\mathcal{O}(n \log n)$ (integer product) + GCD | $\mathcal{O}(1)$ (strata list concatenation) |
| **Large Exponents ($R^{10^6}$)** | Memory explosion / exponential cost | Constant cost (scalar exponent) |
| **Fraction Addition ($A/B + C/D$)** | Native (common denominator) | Costly (requires sum re-stratification) |
| **Step Traceability** | Opaque (Euclidean remainders) | Full ("white-box" set-theoretic traces) |

The $\mathcal{S}_\mu$ engine therefore excels in domains where rational quantities arise from **multiplicative composition, exponentiation, or symbolic manipulation** (computer algebra systems, formal proof assistants, and arithmetic pedagogy), whereas purely additive workloads over dense, unfactored integers remain the natural province of classical positional representations.
**************************************
Voici les sections restantes (Sections 2, 3, 4, 5 et 6) rédigées de manière complète et détaillée au format Markdown, en français et en anglais, pour compléter ton manuscrit :

---

### Section 2 : Architecture logicielle — de la POO classique à la spécification exécutable Clprolf

#### Version française

#### 2. Architecture logicielle : de la POO classique à la spécification exécutable Clprolf

Dans une implémentation orientée objet traditionnelle, les structures mathématiques tendent à se transformer en classes utilitaires surchargées où la représentation des données et la logique de mutation cohabitent (par exemple via des méthodes `fraction.simplifier()` ou `strate.scinderAvec(autreStrate)`). Ce couplage fort disperse la responsabilité des transformations d'état, obscurcit les preuves de terminaison et rend l'audit formel du code complexe.

Sous le paradigme **Clprolf** (*Class-Role-Object-Like Framework*), l'architecture logicielle reflète explicitement la séparation fondamentale entre l'ontologie mathématique statique et les règles d'inférence dynamiques :

* **Les entités passives (`entity`) :** Les classes `Strate`, `NombreSmu` et `FractionSmu` incarnent les définitions mathématiques pures et immuables du formalisme $\mathcal{S}_\mu$. Elles portent exclusivement les invariants structurels (les ensembles de racines sans facteur carré et leurs exposants associés) sans embarquer de comportement algorithmique.
* **L'agent de réécriture actif (`agent`) :** La classe `MoteurSmuImpl` constitue l'unique acteur doté de la « conscience » opérationnelle du calcul. C'est elle qui observe les strates en vis-à-vis, déclenche les scissions locales, orchestre les réinitialisations de curseurs et reconstruit les formes canoniques.

Ce découpage garantit un contrat d'exécution strictement dépourvu d'effet de bord. Comme l'illustre la signature d'entrée de l'agent, l'entité `FractionSmu` fournie en paramètre n'est jamais altérée : le moteur copie uniquement ses listes de strates dans deux espaces de travail éphémères (`ArrayList<Strate>`) avant d'engager la boucle de réécriture :

```java
public FractionSmu simplifier(FractionSmu fraction) {
    List<Strate> num = new ArrayList<>(fraction.numerateur().strates());
    List<Strate> den = new ArrayList<>(fraction.denominateur().strates());
    // Boucle locale de balayage, scission et réinitialisation...
}

```

Le code cesse ainsi d'être une simple implémentation procédurale pour devenir une **spécification exécutable** : toute preuve portant sur la dynamique de simplification se circonscrit exclusivement à l'agent `MoteurSmuImpl`.

#### English Version

#### 2. Software Architecture: From Standard OOP to an Executable Clprolf Specification

In a standard object-oriented implementation, mathematical structures often become bloated utility classes where data representation and state mutation coexist (e.g., via methods such as `fraction.simplify()` or `stratum.splitWith(other)`). Such tight coupling scatters state-transformation responsibilities, obscures termination proofs, and complicates formal code auditing.

Under the **Clprolf** paradigm (*Class-Role-Object-Like Framework*), the software architecture explicitly mirrors the separation between static mathematical ontology and dynamic inference rules:

* **Passive Entities (`entity`):** `Strate`, `NombreSmu`, and `FractionSmu` encapsulate pure, immutable mathematical definitions of the $\mathcal{S}_\mu$ formalism. They hold structural invariants (square-free root sets and their associated exponents) without embedding reduction logic.
* **Active Rewriting Agent (`agent`):** `MoteurSmuImpl` acts as the sole computational actor possessing operational awareness. It inspects opposing strata, triggers local scissions, manages cursor resets, and reconstructs canonical forms.

This separation enforces a strictly side-effect-free execution contract. As illustrated by the agent's entry point, the input `FractionSmu` entity is never mutated; instead, its strata lists are copied into ephemeral local workspaces (`ArrayList<Strate>`) before rewriting begins:

```java
public FractionSmu simplifier(FractionSmu fraction) {
    List<Strate> num = new ArrayList<>(fraction.numerateur().strates());
    List<Strate> den = new ArrayList<>(fraction.denominateur().strates());
    // Local scan-split-reset rewriting loop...
}

```

The codebase thus transcends a mere procedural implementation to serve as an **executable specification**: any formal proof regarding reduction dynamics is strictly confined to the `MoteurSmuImpl` agent.

---

### Section 3 : Encodage des invariants mathématiques dans les structures de données

#### Version française

#### 3. Encodage des invariants mathématiques dans les structures de données

Un choix de conception central de notre implémentation consiste à représenter le *repère* premier $R$ de chaque `Strate` à l'aide de la structure ordonnée `TreeSet<Long>` de Java. Loin de constituer une simple commodité de stockage, cette collection garantit par construction deux axiomes fondamentaux du modèle $\mathcal{S}_\mu$ :

1. **Verrou structurel « sans facteur carré » ($\mu(R) \neq 0$) :** Parce qu'un ensemble (`Set`) interdit physiquement tout doublon, aucun facteur premier ne peut apparaître avec une multiplicité supérieure à $1$ au sein d'une même strate. Par voie de conséquence, tout sous-ensemble extrait par intersection ($I$) ou par différence ($R \setminus I$) demeure automatiquement un repère sans facteur carré valide.
2. **Ordre canonique déterministe :** Contrairement aux tables de hachage (`HashSet`) dont l'ordre de parcours dépend de codes de hachage internes imprévisibles, le `TreeSet` maintient les racines premières triées selon leur ordre naturel croissant ($2, 3, 5, 7, \dots$). Ce déterminisme assure une reproductibilité stricte des traces d'exécution ainsi qu'une comparaison d'égalité structurelle immédiate entre strates.

De surcroît, parce que toutes les racines d'une même strate partagent un **exposant scalaire uniforme** $k$, les opérations ensemblistes standards (`retainAll` pour l'intersection, `removeAll` pour la différence) s'appliquent d'un seul tenant à des blocs entiers de facteurs premiers, évitant toute itération arithmétique facteur par facteur.

#### English Version

#### 3. Encoding Mathematical Invariants in Data Structures

A central design choice in our implementation is representing the prime *repère* $R$ of each `Strate` using Java's `TreeSet<Long>`. Rather than serving as a mere storage convenience, this ordered set structure enforces two foundational axioms of the $\mathcal{S}_\mu$ model by construction:

1. **Square-Free Guarantee ($\mu(R) \neq 0$):** Because a `Set` physically forbids duplicate elements, no prime factor can ever appear with multiplicity greater than $1$ within a single stratum. Consequently, any subset obtained via set intersection ($I$) or set difference ($R \setminus I$) automatically remains a valid square-free *repère*.
2. **Deterministic Canonical Ordering:** Unlike hash-based collections (`HashSet`) whose iteration order depends on internal hash codes, `TreeSet` maintains prime roots in strict ascending natural order ($2, 3, 5, 7, \dots$). This determinism guarantees reproducible execution traces and immediate structural equality checks across strata.

Furthermore, because all roots within a stratum share a **uniform scalar exponent** $k$, standard set-theoretic operations (`retainAll` for intersection, `removeAll` for difference) apply uniformly across entire groups of prime factors simultaneously, avoiding atom-by-atom arithmetic comparisons.

---

### Section 4 : Mécanique de l'agent `MoteurSmuImpl` — le cycle « Balayer, Scinder, Réinitialiser »

#### Version française

#### 4. Mécanique de l'agent `MoteurSmuImpl` : le cycle « Balayer, Scinder, Réinitialiser »

##### 4.1. Dissolution locale vs calcul global du PGCD

Dans l'arithmétique rationnelle classique, la réduction d'une fraction $A / B$ impose de matérialiser les valeurs entières complètes pour calculer $\text{PGCD}(A, B)$ par divisions euclidiennes successives. Le paradigme $\mathcal{S}_\mu$ renverse cette approche en substituant à la recherche d'un diviseur global une **dissolution locale par contact ensembliste**. Au sein de `MoteurSmuImpl`, le PGCD n'est jamais calculé ni instancié. Dès que deux strates opposées $N_i$ et $D_j$ partagent au moins une racine première ($I = R(N_i) \cap R(D_j) \neq \emptyset$), les facteurs communs s'annulent sur place par soustraction scalaire des exposants :

$$k_{\text{comm}} = \min\big(k(N_i), k(D_j)\big)$$

Bien que le produit cumulé des blocs $I^{k_{\text{comm}}}$ éliminés au fil des itérations corresponde mathématiquement à $\text{PGCD}(A, B)$, le moteur n'a jamais besoin d'en évaluer la valeur numérique pour atteindre une forme irréductible.

##### 4.2. Protocole opérationnel de réécriture

Durant la phase de simplification, `MoteurSmuImpl` exécute une boucle déterministe en trois temps (*balayer, scinder, réinitialiser*) :

1. **Balayage cartésien ordonné :** L'agent parcourt les couples de strates $(N_i, D_j)$ du numérateur et du dénominateur jusqu'à détecter la première paire présentant une intersection non vide $I = R(N_i) \cap R(D_j) \neq \emptyset$.
2. **Scission atomique :** La strate $N_i$ est remplacée par au plus deux résidus homogènes : les racines intactes $R(N_i) \setminus I$ à l'exposant $k(N_i)$, et les racines communes $I$ à l'exposant résiduel $k(N_i) - k_{\text{comm}}$ (s'il est strictement positif). La partition symétrique est appliquée à $D_j$.
3. **Réinitialisation à l'origine `(0, 0)` :** Dès qu'une scission a lieu, l'agent interrompt immédiatement les boucles imbriquées (`break outerLoop`) et relance l'exploration depuis le début des listes.

Cette réinitialisation systématique élimine tout risque de décalage d'index lors des scissions asymétriques (où une strate peut éclater en deux résidus tandis que son vis-à-vis disparaît intégralement) et garantit que les résidus fraîchement créés sont immédiatement confrontés aux autres strates. Lorsqu'un balayage complet s'achève sans aucune mutation (`modified == false`), l'absence d'intersection entre toutes les paires $(N_i, D_j)$ constitue un **certificat constructif d'irréductibilité**.

#### English Version

#### 4. Rewriting Mechanics: Scan-Split-Reset and GCD Evaporation

##### 4.1. Local Dissolution vs. Global GCD Computation

In classical rational arithmetic, simplifying $A/B$ requires materializing full integer values to compute $\text{GCD}(A, B)$ via Euclidean division. The $\mathcal{S}_\mu$ paradigm inverts this model by replacing global divisor discovery with **local dissolution through set-theoretic contact**. Within `MoteurSmuImpl`, the GCD is never computed, instantiated, or invoked. Whenever two opposing strata $N_i$ and $D_j$ share at least one prime root ($I = R(N_i) \cap R(D_j) \neq \emptyset$), the shared factors cancel out in place via scalar exponent subtraction:

$$k_{\text{comm}} = \min\big(k(N_i), k(D_j)\big)$$

Although the cumulative product of the eliminated blocks $I^{k_{\text{comm}}}$ across iterations equals $\text{GCD}(A, B)$, the engine never evaluates its numerical value to reach an irreducible form.

##### 4.2. The Scan-Split-Reset Protocol

During the rewriting phase, `MoteurSmuImpl` executes a deterministic *scan-split-reset* loop:

1. **Ordered Cartesian Scan:** Iterate over numerator strata $N_i$ and denominator strata $D_j$ to locate the first pair with a non-empty intersection $I = R(N_i) \cap R(D_j) \neq \emptyset$.
2. **Atomic Scission:** Replace $N_i$ with at most two homogeneous residues: untouched roots $R(N_i) \setminus I$ at exponent $k(N_i)$, and shared roots $I$ at residual exponent $k(N_i) - k_{\text{comm}}$ (if strictly positive). Apply the symmetric partition to $D_j$.
3. **Cursor Reset:** Immediately break out of the nested loops (`break outerLoop`) and restart scanning from $(i=0, j=0)$.

Resetting the scan cursors after each scission prevents index-shift anomalies caused by asymmetric strata replacements (where one stratum may expand into two residues while its counterpart vanishes completely) and guarantees that newly created residues are immediately eligible for further cancellations. A full scan completing with `modified == false` serves as a **constructive certificate of irreducibility**.

---

### Section 5 : Re-canonisation par tampon de fusion additif (`depuisExposants`)

#### Version française

#### 5. Re-canonisation par tampon de fusion additif (`depuisExposants`)

À l'issue de la boucle de scission, les scissions locales successives peuvent laisser subsister des strates aux repères fragmentés (par exemple, une forme non fusionnée telle que $2^1 \cdot 3^1 \cdot 2^1$). Pour restaurer l'emboîtement canonique décroissant des repères ($R_{i+1} \mid R_i$), la routine `canoniser` agrège les racines survivantes dans une table intermédiaire associant chaque facteur premier à son exposant cumulé ($p \mapsto \sum k$), avant d'invoquer l'opérateur d'épluchage horizontal `depuisExposants`.

Bien que cette table intermédiaire rappelle visuellement l'écriture verticale en facteurs premiers ($\prod p_i^{\alpha_i}$), son rôle algorithmique en est l'exact opposé :

* **En arithmétique classique**, la factorisation est un processus coûteux de *découverte* reposant sur des divisions par essais successifs pour extraire des diviseurs inconnus d'un entier opaque.
* **Dans `MoteurSmuImpl**`, toutes les racines premières sont déjà connues et isolées au sein des résidus survivants ; aucune recherche de diviseur n'a lieu.

Cette structure agit exclusivement comme un **tampon de fusion additif** (*merge buffer*) : elle se borne à additionner les exposants des racines identiques, après quoi `depuisExposants` soustrait itérativement l'exposant actif minimal $\min(\alpha)$ pour ressouder les fragments en strates canoniques emboîtées (par exemple $2^1 \cdot 3^1 \cdot 2^1 \to 6^1 \cdot 2^1$), sans la moindre multiplication ni division.

#### English Version

#### 5. Re-Canonicalization via the Additive Merge Buffer (`depuisExposants`)

Once the scission loop terminates, surviving strata may exhibit fragmented *repères* (for example, an unmerged state such as $2^1 \cdot 3^1 \cdot 2^1$). To restore canonical nested inclusion ($R_{i+1} \mid R_i$), the `canoniser` routine aggregates surviving roots into an intermediate map $p \mapsto \sum k$ before invoking the horizontal peeling operator `depuisExposants`.

While this intermediate map visually resembles vertical prime factorization ($\prod p_i^{\alpha_i}$), its algorithmic role is fundamentally opposite:

* **In classical arithmetic**, factorization is an expensive *discovery* process relying on trial divisions to extract unknown divisors from an opaque integer.
* **In `MoteurSmuImpl**`, all prime roots are already known and isolated within the surviving residues; no divisor search ever occurs.

Instead, this map operates strictly as an **additive merge buffer**: it merely sums the exponents of identical roots, after which `depuisExposants` iteratively subtracts the minimum active exponent $\min(\alpha)$ to weld the fragments back into nested canonical strata (e.g., $2^1 \cdot 3^1 \cdot 2^1 \to 6^1 \cdot 2^1$) without a single multiplication or division.

---

### Section 6 : Arithmétique « boîte blanche » (*Explainable Arithmetic*) et traçabilité

#### Version française

#### 6. Arithmétique « boîte blanche » (*Explainable Arithmetic*) et traçabilité

L'uniformité de l'exposant $k$ au sein de chaque strate confère à l'algorithme de scission une **simplicité cognitive** et une transparence rarement atteintes en arithmétique exacte. Là où les algorithmes euclidiens opèrent comme une « boîte noire » numérique — produisant des restes intermédiaires opaques dépourvus de sens structurel —, le moteur $\mathcal{S}_\mu$ instaure une véritable **arithmétique « boîte blanche »** (*explainable arithmetic*).

Parce que l'extraction d'une intersection $I$ engendre systématiquement au plus deux résidus homogènes ($R \setminus I$ à l'exposant $k$, et $I$ à l'exposant résiduel $k - k_{\text{comm}}$), la logique de réduction se résume à deux différences d'ensembles et une soustraction scalaire, sans branchements conditionnels complexes ni cas limites hétérogènes. Il en résulte un isomorphisme direct entre le formalisme mathématique et son exécution logicielle : chaque étape enregistrée par le journal d'exécution (*trace mode*) se lit comme un diagramme de Venn dynamique reproduisant le raisonnement d'un mathématicien qui simplifie en croix sur le papier.

**Exemple illustratif d'exécution pas à pas :**
Soit la réduction de la fraction $\frac{30^2 \cdot 6^1}{15^2 \cdot 2^1}$ (correspondant numériquement à $\frac{5400}{450} = 12$) :

1. **État initial :** Numérateur `[(2·3·5)^2, (2·3)^1]` | Dénominateur `[(3·5)^2, (2)^1]`.
2. **Scission 1 :** Confrontation de `(2·3·5)^2` et `(3·5)^2`. Intersection $I = \{3, 5\}$, $k_{\text{comm}} = 2$. Le bloc `(3·5)^2` s'annule intégralement des deux côtés ; il subsiste `(2)^2` au numérateur.
* *État intermédiaire :* Numérateur `[(2)^2, (2·3)^1]` | Dénominateur `[(2)^1]`.


3. **Scission 2 :** Confrontation de `(2)^2` et `(2)^1`. Intersection $I = \{2\}$, $k_{\text{comm}} = 1$. Le dénominateur devient vide (`1`), et il reste `(2)^1` au numérateur.
* *État résiduel avant fusion :* Numérateur `[(2)^1, (2·3)^1]` | Dénominateur `[]`.


4. **Re-canonisation (`depuisExposants`) :** Le tampon additif cumule `{2: 2, 3: 1}`, et l'épluchage horizontal produit la forme canonique irréductible `(2·3)^1 · (2)^1` soit **$6^1 \cdot 2^1$** ($= 12$).

Chaque transition demeure immédiatement auditable, vérifiable et intelligible pour l'humain, offrant un support privilégié pour l'enseignement de l'arithmétique, la vérification formelle et le débogage symbolique.

#### English Version

#### 6. White-Box Arithmetic and Execution Traceability

This uniformity of the exponent $k$ within each stratum endows the scission algorithm with a **cognitive simplicity** and transparency rarely achieved in exact arithmetic. Whereas Euclidean algorithms operate as a numerical "black box"—generating opaque intermediate remainders devoid of structural meaning—the $\mathcal{S}_\mu$ engine establishes a genuine **white-box arithmetic**.

Because extracting a root intersection $I$ consistently yields at most two homogeneous residues ($R \setminus I$ at exponent $k$, and $I$ at $k - k_{\text{comm}}$), the reduction logic reduces to two set differences and a single scalar subtraction, free of tangled conditional branches or heterogeneous edge cases. The result is a direct isomorphism between the mathematical formalism and its software execution: every step recorded by the execution trace reads like a dynamic Venn diagram mirroring a mathematician cross-canceling factors by hand.

**Step-by-Step Execution Trace Example:**
Consider reducing the fraction $\frac{30^2 \cdot 6^1}{15^2 \cdot 2^1}$ (numerically $\frac{5400}{450} = 12$):

1. **Initial State:** Numerator `[(2·3·5)^2, (2·3)^1]` | Denominator `[(3·5)^2, (2)^1]`.
2. **Scission 1:** Confrontation of `(2·3·5)^2` and `(3·5)^2`. Intersection $I = \{3, 5\}$, $k_{\text{comm}} = 2$. The block `(3·5)^2` cancels completely on both sides, leaving `(2)^2` in the numerator.
* *Intermediate State:* Numerator `[(2)^2, (2·3)^1]` | Denominator `[(2)^1]`.


3. **Scission 2:** Confrontation of `(2)^2` and `(2)^1`. Intersection $I = \{2\}$, $k_{\text{comm}} = 1$. The denominator becomes empty (`1`), leaving `(2)^1` in the numerator.
* *Residual State Before Merging:* Numerator `[(2)^1, (2·3)^1]` | Denominator `[]`.


4. **Re-Canonicalization (`depuisExposants`):** The additive buffer tallies `{2: 2, 3: 1}`, and horizontal peeling yields the irreducible canonical form `(2·3)^1 · (2)^1`, i.e., **$6^1 \cdot 2^1$** ($= 12$).

Every transition remains immediately auditable, verifiable, and human-intelligible, providing a valuable foundation for arithmetic education, formal verification, and symbolic debugging.

****************************


### Conclusion

#### Version française

#### 8. Conclusion et perspectives

En associant la stratification horizontale du modèle $\mathcal{S}_\mu$ à la discipline architecturale du paradigme Clprolf, ce travail démontre que la simplification exacte des fractions peut être réalisée sous la forme d'un système de réécriture transparent, déterministe et totalement affranchi de la division euclidienne. Le découpage strict entre des entités passives portant les invariants structurels (`Strate`, `NombreSmu`, `FractionSmu`) et un agent de réécriture autonome (`MoteurSmuImpl`) transforme l'implémentation logicielle en un miroir isomorphe de la théorie mathématique.

Sur le plan algorithmique, la combinaison du cycle *balayer, scinder, réinitialiser* et du tampon de fusion additif (`depuisExposants`) permet de dissoudre localement les facteurs communs sans jamais matérialiser le PGCD ni évaluer numériquement des exposants potentiellement massifs. Comme l'établit la décroissance stricte du potentiel de multiplicité ($\Delta \Phi \le -2$), la convergence vers la forme irréductible canonique est garantie en un nombre fini d'étapes, tout en générant une trace « boîte blanche » directement lisible et auditable.

Ces résultats ouvrent plusieurs perspectives prometteuses :

* **Calcul formel et assistants de preuve :** L'intégration du moteur $\mathcal{S}_\mu$ comme noyau arithmétique certifié pour la manipulation d'expressions symboliques à grands exposants, où la génération de certificats constructifs d'irréductibilité facilite la vérification formelle.
* **Extension aux opérations additives et parallélisation :** L'étude d'algorithmes hybrides combinant la stratification $\mathcal{S}_\mu$ pour les produits et puissances avec des représentations positionnelles pour les sommes denses, ainsi que l'exploration du parallélisme massif lors de la détection d'intersections entre strates indépendantes.
* **Didactique des mathématiques :** L'exploitation de la trace d'exécution « boîte blanche » comme outil pédagogique interactif permettant de visualiser la structure multiplicative des nombres et la simplification des fractions sans l'opacité des algorithmes euclidiens classiques.

---

#### English Version

#### 8. Conclusion and Future Work

By uniting the horizontal stratification of the $\mathcal{S}_\mu$ model with the architectural discipline of the Clprolf paradigm, this work demonstrates that exact fraction simplification can be realized as a transparent, deterministic rewriting system entirely free of Euclidean division. Enforcing a strict boundary between passive entities carrying structural invariants (`Strate`, `NombreSmu`, `FractionSmu`) and an autonomous rewriting agent (`MoteurSmuImpl`) elevates the software implementation into an isomorphic mirror of the underlying mathematical theory.

Algorithmically, combining the *scan-split-reset* rewriting loop with the additive merge buffer (`depuisExposants`) dissolves common factors locally without ever materializing the GCD or numerically evaluating potentially massive exponents. As established by the strict decrease of the multiplicity potential ($\Delta \Phi \le -2$), convergence to the canonical irreducible form is guaranteed in finitely many steps while producing a human-intelligible, auditable "white-box" execution trace.

These findings open several promising avenues for future research:

* **Computer Algebra and Proof Assistants:** Integrating the $\mathcal{S}_\mu$ engine as a certified arithmetic kernel for symbolic expressions involving large exponents, where constructive irreducibility certificates directly support formal verification.
* **Additive Extensions and Parallelization:** Investigating hybrid evaluation strategies that pair $\mathcal{S}_\mu$ stratification for products and powers with positional representations for dense sums, alongside parallel intersection detection across independent strata pairs.
* **Mathematics Education:** Leveraging the white-box execution trace as an interactive pedagogical tool to visualize the multiplicative anatomy of integers and rational reduction without the opacity of classical Euclidean algorithms.
*******************************
## Discussion (Version française)

### 1. Une écriture intrinsèquement récursive et bien fondée

La pertinence de l'écriture fondamentale $n = s \cdot R^k$ adoptée dans le modèle $\mathcal{S}_\mu$ se manifeste d'abord par sa nature récursive. Dès lors qu'un entier $n$ est supérieur ou égal à $2$, son bloc principal vérifie nécessairement $R^k \ge 2$ (au sens large, c'est-à-dire au moins égal à $2$), ce qui impose mécaniquement que le surplus $s$ soit strictement inférieur à $n$. Ce surplus n'est donc jamais un résidu opaque à analyser de zéro : il désigne un entier strictement antérieur dans l'ordre naturel, déjà résolu et porteur de sa propre anatomie stratifiée ($s = s_2 \cdot R_2^{k_2}$, matérialisée par `stratesSurplus()`). La même décroissance stricte gouverne la génération du réseau (`ReseauSmuStoreImpl`), où tout facteur premier $p$ au moins égal à $2$ garantit un `coFacteur` strictement inférieur à $n$. L'écriture $n = s \cdot R^k$ porte ainsi en elle-même la preuve de sa terminaison et de sa cohérence inductive.

### 2. Émergence sans division de la décomposition horizontale

Contrairement aux approches analytiques classiques qui fragmentent un entier de haut en bas par divisions successives et tests de modulo, la construction du réseau $\mathcal{S}_\mu$ opère de bas en haut par pure projection additive (`multiple += p`). La factorisation première n'est pas recherchée pour elle-même : elle émerge comme un sous-produit naturel de la propagation additive et de la stratification par exposants minimaux (`exposantMin`). Une fois la table construite, chaque entier dispose d'une lecture horizontale où les facteurs premiers sont déjà regroupés par couches d'exposants communs — par exemple $6^1 \cdot 2^2$ pour $24$ — sans qu'aucune division n'ait été exécutée.

### 3. Invariance structurelle plutôt que simple mise en cache

Réduire l'héritage des strates via le `coFacteur` à un simple mécanisme de mise en cache reviendrait à confondre un effet d'exécution avec son fondement théorique. Un cache mémorise arbitrairement un résultat coûteux pour éviter de le recalculer ; ici, la réutilisation des strates déjà construites dans `this.table[coFacteur]` est légitimée par un **invariant structurel** propre à $\mathcal{S}_\mu$ et par l'ordre bien fondé de la construction. Ce n'est pas une astuce opportuniste ajoutée a posteriori : c'est la traduction directe du fait que la structure multiplicative d'un entier hérite fidèlement des strates de ses co-facteurs antérieurs.

### 4. Ancrage sur $R^k$, confrontation des racines et émergence de blocs cohérents

En extrayant à chaque étape l'exposant minimal commun aux racines actives (`depuisExposants`), le modèle ancre immédiatement le bloc principal $R^k$ et confronte les racines de $n$ à celles du surplus $s$. Ce mécanisme permet d'isoler d'un seul tenant des blocs composés porteurs de sens structurel — tel $10^5 = 100\,000$ lorsque les racines $2$ et $5$ partagent un même exposant minimal — plutôt que de disperser l'information en une liste plate de facteurs élémentaires. Si le comportement du système donne à l'observation l'impression d'une forme d'« intelligence » capable de reconnaître des blocs pertinents et d'éviter les calculs redondants, cette propriété ne relève d'aucun hasard : elle découle directement du choix de représentation formalisé par $\mathcal{S}_\mu$.

---

## Discussion (English Version)

### 1. An Intrinsically Recursive and Well-Founded Notation

The relevance of the fundamental representation $n = s \cdot R^k$ adopted in the $\mathcal{S}_\mu$ model is first demonstrated by its built-in recursive structure. Whenever an integer $n$ is at least $2$, its principal block necessarily satisfies $R^k$ at least $2$, which forces the surplus $s$ to be strictly less than $n$. Consequently, $s$ is never an opaque remainder requiring fresh factorization: it is an integer strictly preceding $n$, already resolved upstream with its own stratified anatomy ($s = s_2 \cdot R_2^{k_2}$, captured by `stratesSurplus()`). The exact same strict descent governs network generation (`ReseauSmuStoreImpl`), where every prime factor $p$ at least $2$ guarantees a `coFacteur` strictly less than $n$. The notation $n = s \cdot R^k$ therefore carries within itself the proof of its termination and inductive soundness.

### 2. Division-Free Emergence of Horizontal Factorization

Unlike classical top-down analytical methods that break down an integer through repeated trial divisions and modulo operations, the $\mathcal{S}_\mu$ network builds structure from the bottom up via pure additive projection (`multiple += p`). Prime factorization is not computed as an isolated goal; it emerges naturally from additive propagation combined with minimal-exponent stratification (`exposantMin`). Once the table is populated, every integer possesses a horizontal representation in which prime factors are already condensed into shared-exponent layers—such as $6^1 \cdot 2^2$ for $24$—without executing a single division.

### 3. Structural Invariance Rather Than Mere Caching

Reducing stratum inheritance through `coFacteur` to a mere caching mechanism would mistake an execution-level benefit for its theoretical foundation. A cache arbitrarily stores expensive outputs to avoid recomputation; by contrast, reusing pre-built strata from `this.table[coFacteur]` is legitimized by a **structural invariant** of $\mathcal{S}_\mu$ and the well-founded order of construction. Rather than an opportunistic programming trick added after the fact, this reuse directly reflects the principle that an integer's multiplicative anatomy faithfully inherits the stratified exponents of its preceding co-factors.

### 4. Anchoring on $R^k$, Root Confrontation, and Coherent Block Emergence

By extracting the common minimal exponent across active roots at each pass (`depuisExposants`), the model anchors the principal block $R^k$ and contrasts the roots of $n$ against those of the surplus $s$. This process cleanly extracts structurally meaningful composite blocks—such as $10^5 = 100\,000$ when roots $2$ and $5$ share a minimal exponent—instead of flattening the number into an unstructured sequence of prime factors. While the resulting runtime behavior may appear "intelligent" in how it identifies coherent blocks and avoids redundant arithmetic, this emergence is not accidental: it is the direct consequence of the formal representation chosen for $\mathcal{S}_\mu$.

***********************************************

## Discussion (Version française)

### 1. Le nombre comme donnée structurée et la dualité de composition par blocs

Dans l'arithmétique computationnelle classique, l'entier naturel est traité comme une grandeur scalaire opaque : sa structure multiplicative demeure implicite et doit être reconstituée à la demande par des divisions euclidiennes successives. Le modèle $\mathcal{S}_\mu$ renverse cette perspective en érigeant le nombre en **donnée structurée** (`NombreSmu`). Plutôt que d'aplatir un entier en une simple liste de facteurs premiers, $\mathcal{S}_\mu$ regroupe les racines premières partageant un même exposant au sein de **strates** ordonnées (`Strate`). Cette organisation permet aux entiers — ainsi qu'aux rationnels qui en dérivent (`FractionSmu`) — de conserver leur anatomie interne tout au long des transformations arithmétiques.

Cette représentation met en lumière une symétrie fondamentale entre l'**anatomie interne** d'un entier et sa **genèse additive** :

* **Sur le plan structurel (ancrage sur $R^k$ et récurrence sur le surplus $s$) :** Tout entier composé se décompose en ancrant son bloc de tête $R^k$ — rassemblant les racines d'exposant maximal $k$ — sur un **surplus** $s$ constitué des strates d'exposants strictement inférieurs. La condition $s \lt n$ fonde une récurrence bien fondée sur la hiérarchie des strates : l'analyse d'un nombre s'appuie toujours sur un sous-bloc $s$ déjà stabilisé.
* **Sur le plan génératif (greffe sur le co-facteur) :** Symétriquement, lors de la construction du réseau, un entier composé n'est pas factorisé par fragmentation descendante, mais assemblé en greffant un premier créateur sur un bloc **co-facteur** déjà résolu en amont.

Dans les deux dimensions, $\mathcal{S}_\mu$ opère par composition de blocs déjà stabilisés plutôt que par décomposition destructive.

---

### 2. Complétude informationnelle du réseau additif équipé du co-facteur

La matérialisation du modèle s'inscrit dans un **horizon de référence borné** $[1, N_{\max}]$. Sur cet intervalle, le moteur génératif repose exclusivement sur la relation binaire `MultiplesStricts(n, p)`, déployée par projection purement additive : chaque nombre premier $p$ engendre ses multiples stricts par incréments successifs ($n \leftarrow n + p$ à partir de $p + p$), sans qu'aucune multiplication ni division euclidienne n'intervienne dans la boucle générative. La primalité n'y est ni postulée a priori ni vérifiée par des tests de divisibilité : elle procède d'une **émergence négative**, un entier $p \ge 2$ étant identifié comme premier par le seul fait que son ensemble de liens entrants dans `MultiplesStricts` demeure vide lorsque le balayage additif l'atteint.

Un résultat central de cette architecture réside dans la **complétude informationnelle** du réseau additif dès lors qu'il est équipé du compteur de pas `coFacteur`. La projection additive seule suffirait à révéler la topologie des divisibilités premières, mais ne distinguerait pas à elle seule les multiplicités (par exemple entre $6$, $12$ et $18$, tous deux uniquement liés à $2$ et $3$ dans le graphe). En enregistrant simplement le rang du saut additif (`mult`) lors du premier contact, le `coFacteur` capture la **métrique interne** de la trajectoire générative :

* **Le réseau `MultiplesStricts(n, p)` porte la topologie :** il détermine l'émergence négative des nombres premiers et l'incidence des créateurs sur chaque composé.
* **Le `coFacteur` porte la profondeur multiplicative :** il conserve le lien direct vers le sous-bloc déjà cristallisé, permettant de retrouver toutes les puissances par simple héritage.

Ainsi, la structure arithmétique complète des entiers jusqu'à $N_{\max}$ n'est pas recalculée *par-dessus* le réseau à l'aide d'un algorithme externe : elle est **déjà intégralement encodée** dans la trajectoire même de sa construction additive. Au-delà de la borne $N_{\max}$, le référentiel bascule vers une résolution à la demande afin d'assurer la continuité des calculs hors horizon tout en préservant l'accès en temps constant $O(1)$ sur le domaine matérialisé.

---

### 3. Séparation architecturale et invariant inductif sur le co-facteur

Sur le plan logiciel (`ReseauSmuStoreImpl`, structurée selon les principes de séparation des rôles de Clprolf), un enjeu majeur consiste à exploiter cette complétude informationnelle tout en préservant la pureté conceptuelle du modèle théorique. Le réseau `MultiplesStricts(n, p)` ne conserve que la relation pure entre un multiple strict $n$ et chacun de ses créateurs premiers $p$, sans introduire d'entité hybride ni de boucle externe sur les puissances.

Pour cristalliser la table des nombres structurés sans recourir à la division, la construction s'appuie sur un échafaudage interne temporaire — écarté sitôt la table établie — qui verrouille, lors de la toute première atteinte d'un entier $n$ (`premierCreateur[n] == 0`), son plus petit premier créateur (`premierCreateur[n]`) et le co-facteur associé (`coFacteur[n]`). La décomposition en facteurs premiers $\mathcal{F}(n)$ obéit alors à un **invariant inductif** en trois clauses :

1. **Cas de base (émergence négative) :**

$$\text{reseau}[n] = \emptyset \implies \mathcal{F}(n) = \{n^1\}$$


2. **Pas inductif (greffe de la première racine sur le bloc co-facteur) :**

$$\mathcal{F}(n) = \{\text{premierCreateur}[n]^1\} \oplus \mathcal{F}(\text{coFacteur}[n])$$



où l'opérateur $\oplus$ incrémente de $+1$ l'exposant de `premierCreateur[n]` au sein du multi-ensemble déjà établi pour son co-facteur.
3. **Condition de bonne fondation :**

$$1 \lt \text{coFacteur}[n] \lt n$$



garantie automatiquement par $\text{premierCreateur}[n] \ge 2$.

Par récurrence ascendante de $2$ à $N_{\max}$, chaque entier hérite directement de la structure déjà cristallisée de son co-facteur, puis regroupe ses exposants en strates pour instancier `NombreSmu`. Le verrouillage dès le premier contact assure à la fois l'exhaustivité sur les puissances pures de nombres premiers et l'absence de recalcul sur les composés à facteurs multiples, confirmant qu'une arithmétique structurelle complète émerge de manière autonome d'un processus strictement additif.

---

## Discussion (English Version)

### 1. Numbers as Structured Data and Block-Composition Duality

In standard computational arithmetic, natural numbers are treated as opaque scalar magnitudes: their multiplicative anatomy remains implicit and must be reconstructed on demand via repeated Euclidean division. The $\mathcal{S}_\mu$ model inverts this paradigm by establishing the integer as a **structured data entity** (`NombreSmu`). Rather than flattening an integer into a raw list of prime factors, $\mathcal{S}_\mu$ groups prime roots sharing the same exponent into ordered **strata** (`Strate`). This organization enables integers—as well as the rational numbers built upon them (`FractionSmu`)—to preserve their internal structural anatomy across arithmetic operations.

This representation highlights a fundamental symmetry between the **internal anatomy** of an integer and its **additive genesis**:

* **Structural perspective (anchoring on $R^k$ and recurrence on the surplus $s$):** Every composite integer decomposes by anchoring its leading block $R^k$—gathering all prime roots of maximal exponent $k$—onto a **surplus** $s$ formed by the strata of strictly lower exponents. The inequality $s \lt n$ establishes a well-founded recurrence across the stratum hierarchy: analyzing a number always relies on an already-stabilized lower block $s$.
* **Generative perspective (grafting onto the co-factor):** Symmetrically, during network construction, a composite integer is not factored through top-down fragmentation, but assembled by grafting a prime creator onto an already-resolved **co-factor** block.

Across both dimensions, $\mathcal{S}_\mu$ operates by composing stabilized structural blocks rather than pulverizing numbers into independent trial divisions.

---

### 2. Informational Completeness of the Co-Factor-Equipped Additive Network

The operational realization of the model is anchored within a **bounded reference horizon** $[1, N_{\max}]$. Within this interval, the generative engine relies solely on the binary relation `MultiplesStricts(n, p)`, unfolded through strictly additive projection: each prime $p$ generates its strict multiples via successive additive steps ($n \leftarrow n + p$ starting from $p + p$), without invoking multiplication or Euclidean division in the generative pass. Primality is neither presupposed nor verified through divisibility tests; instead, it arises via **negative emergence**, where an integer $p \ge 2$ is recognized as prime purely because its set of incoming links in `MultiplesStricts` remains empty when the additive sweep reaches it.

A core theoretical takeaway of this architecture is the **informational completeness** of the additive network once equipped with the `coFacteur` step counter. Additive projection alone captures the topology of prime divisibility, yet cannot by itself distinguish exponent multiplicities (for instance, between $6$, $12$, and $18$, all linked exclusively to $2$ and $3$ in the graph). By simply recording the additive step count (`mult`) upon first generative contact, the `coFacteur` captures the **internal metric** of the generative trajectory:

* **The `MultiplesStricts(n, p)` network encodes the topology:** governing the negative emergence of primes and the incidence of prime creators on every composite.
* **The `coFacteur` encodes the multiplicative depth:** preserving a direct pointer to the already-crystallized sub-block so that all prime powers are recovered by direct inheritance.

Consequently, the complete arithmetic structure of integers up to $N_{\max}$ is not reconstructed *on top* of the network by an external factorization algorithm: it is **already natively encoded** within the very trajectory of its additive construction. Beyond the $N_{\max}$ boundary, the store seamlessly delegates to on-demand resolution, preserving computational continuity outside the horizon while maintaining $O(1)$ lookup across the materialized domain.

---

### 3. Architectural Separation and the Co-Factor Inductive Invariant

From a software engineering standpoint (`ReseauSmuStoreImpl`, structured according to Clprolf's separation-of-concerns discipline), a key challenge is harnessing this informational completeness while preserving the conceptual purity of the theoretical model. The `MultiplesStricts(n, p)` network stores strictly the pure generative relation between a strict multiple $n$ and each of its prime creators $p$, avoiding auxiliary hybrid entities or external power loops.

To crystallize the structured-number table without division, construction relies on a temporary internal scaffold—discarded once the table is populated—that locks onto an integer $n$'s smallest prime creator (`premierCreateur[n]`) and corresponding additive step count (`coFacteur[n]`) upon the very first contact (`premierCreateur[n] == 0`). The prime factorization multiset $\mathcal{F}(n)$ is governed by a three-clause **inductive invariant**:

1. **Base case (negative emergence):**

$$\text{reseau}[n] = \emptyset \implies \mathcal{F}(n) = \{n^1\}$$


2. **Inductive step (grafting the first root onto the co-factor block):**

$$\mathcal{F}(n) = \{\text{premierCreateur}[n]^1\} \oplus \mathcal{F}(\text{coFacteur}[n])$$



where $\oplus$ increments the exponent of `premierCreateur[n]` by $+1$ within the multiset already established for its co-factor.
3. **Well-foundedness condition:**

$$1 \lt \text{coFacteur}[n] \lt n$$



automatically guaranteed since $\text{premierCreateur}[n] \ge 2$.

Proceeding by bottom-up recurrence from $2$ to $N_{\max}$, each integer directly inherits the already-crystallized structure of its co-factor and groups equal exponents into strata to instantiate `NombreSmu`. Locking onto the very first generative contact ensures both completeness across pure prime powers and zero redundant computation on multi-root composites, confirming that a full structural arithmetic emerges autonomously from a strictly additive process.
