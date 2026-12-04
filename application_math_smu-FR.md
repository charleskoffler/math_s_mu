
> **De la factorisation atomique à la stratification canonique du surplus.** Si l'écriture fondamentale $N = s \cdot R_1^{k_1}$ isole immédiatement le socle sans facteur carré $R_1$ et son exposant commun maximal $k_1$, le surplus résiduel $s$, dès lors qu'il excède $1$, demeure un entier scalaire opaque, impropre à une manipulation structurelle directe. Afin de lever cette opacité sans recourir à la division euclidienne, le modèle $\mathcal{S}_\mu$ applique itérativement le même opérateur de condensation à chaque surplus engendré ($s_1 = s_2 \cdot R_2^{k_2}$, et ainsi de suite), jusqu'à épuisement complet sur l'élément neutre $1$. Cette canonisation substitue à la décomposition arithmétique classique « à plat » en facteurs premiers isolés une écriture stratifiée unique, $N = \prod_{i=1}^{m} R_i^{k_i}$, ordonnée selon une chaîne stricte de divisibilité entre repères ($R_m \mid \dots \mid R_2 \mid R_1$). L'entier dispose ainsi d'une anatomie intégralement déployée en paliers homogènes, rendant chaque strate immédiatement confrontable et scindable lors des calculs rationnels.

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
