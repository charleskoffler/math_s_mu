# The Formal System $\mathcal{S}_{\mu}$ of the Multiplicative Network: Defining Prime Numbers through Multiplicative Irreducibility

**Author:** Sabri KOFFLER / Independent Researcher

**Document Version:** v3.0

* **Primary Discipline:** Metamathematics

* **Secondary Discipline:** Logic in Computer Science

**Keywords:** Relational formal system, Stratified arithmetic, Exact division-free arithmetic, Declarative logic, Static typing, Abstract interpretation, Structural invariants, Morphological arithmetic, $\mathcal{S}_\mu$, Multiplicative irreducibility, Root decomposition, First-order logic, Skolem arithmetic

## Abstract

This paper introduces $\mathcal{S}_{\mu}$, a declarative formal system and canonical integer representation format designed within logic in computer science for exact arithmetic. Rather than treating multiplication as a procedural operation yielding an opaque scalar, $\mathcal{S}_{\mu}$ models it as a static primitive relation over the domain $\mathbb{N}_{\ge 2}$. Upon this relational foundation, strict multiples are inscribed directly through the generative relation $N = x \cdot y$ ($x, y \in \mathbb{N}_{\ge 2}$, where $x$ is a root and $y$ its co-factor), while prime numbers emerge negatively as irreducible sources admitting no multiplicative production within the domain. Dispensing with Euclidean division and destructive elimination, the binary predicate $\text{StrictMultiples}$ induces a total abstraction function $\text{Roots} : \mathbb{N}_{\ge 2} \to \mathcal{P}_{\text{finite}}(\mathbb{N}_{\ge 2})$ that maps each integer $N$ to a unique finite set signature $\text{Roots}(N) = \{d_1, \dots, d_n\}$—empty ($\emptyset$) if and only if $N$ is prime. By iteratively extracting maximal square-free references across composite surpluses down to a non-composite residue ($s = 1$ or $s$ prime), this signature extends to the **Multiplicative Stratification Theorem**, establishing a unique canonical representation for every integer $N \ge 2$ as nested strata $N = R_1^{k_1} \cdot R_2^{k_2} \cdots R_m^{k_m} \cdot s$ ($R_{i+1} \mid R_i$). This formalism provides a grammar of structural invariants directly applicable to declarative programming, static type systems, memory-compact integer representation, and the cognitive apprehension of numerical structure. These principles are realized in a Java/Clprolf reference software architecture (`SmuEngine`), which encodes canonical strata in memory to perform exact rational arithmetic—including set-based GCD/LCM and powers exceeding positional representation bounds—without Euclidean division or intermediate overflow.

---

## 1. Introduction and Ontological Delimitation

Since Euclid's *Elements*, number theory has traditionally qualified prime numbers by an intrinsic property linked to divisibility: an integer is prime if it admits no divisors other than $1$ and itself. Later, the advent of complex analysis (via the Riemann $\zeta$ function) and theoretical computer science steered research toward density prediction or the procedural optimization of temporal sieves.

Rather than viewing these as limitations, we propose a **complementary description** structured around two essential axes of arithmetic conceptualization:

* **The precedence of multiplication:** The Fundamental Theorem of Arithmetic states that every integer greater than $1$ decomposes uniquely into a product of prime factors. While mathematical tradition readily describes prime numbers as the "fundamental building blocks" generating integers, standard arithmetic establishes beforehand the **functions** of succession ($+1$) and multiplication ($\cdot$) over the domain $\mathbb{N}$. The system $\mathcal{S}_{\mu}$ explicitly takes this already-given multiplication as its foundation: a multiple being by definition a product resulting from multiplication, a prime number is simply defined therein as an integer that is not produced by multiplication over $\mathbb{N}_{\ge 2}$.

* **A structural, timeless, and division-free perspective:** While the qualification of primes is traditionally approached through algorithms unfolding over time (loops, instructions, filtering by division or elimination), a formal system benefits from freeing itself from time, division, and execution in order to lay out a static map of invariants.

The objective of the system $\mathcal{S}_{\mu}$ is to establish the relational grammar of the multiplicative network from the precedence of multiplication, by defining a prime number as an integer that is not a strict multiple, and by simultaneously deducing the exact multiplicative imprint of composite integers in the form of a well-defined finite function.

> The objective of $\mathcal{S}_\mu$ is not to challenge the validity of classical arithmetic definitions, with which it remains fully compatible in extension, but to offer a **complementary structural perspective**. Where the traditional approach favors quantitative decomposition, the present formalism seeks to associate each integer with a **unique and non-redundant multiplicative signature**: a pure set of generating roots ($\text{Roots}(N)$), each element $x$ of which remains inseparable from its **co-factor** $y \in \mathbb{N}_{\ge 2}$ in the generative relation $N = x \cdot y$, while isolating via the empty set ($\emptyset$) the prime integers that constitute the irreducible sources of the domain. Without claiming to supplant classical tools in their usual applications, this reorganization of primitives provides a more direct declarative framework whenever the goal is to identify, classify, or relate integers according to their generative structure rather than solely by their multiplicative decomposition.

## 2. Positioning and State of the Art

The system $\mathcal{S}_{\mu}$ lies at the intersection of mathematical logic, structural algebra, and foundational computer science, mobilizing logical formalization as a tool for modeling and extracting invariants rather than as a computational end. Its approach aligns with several established traditions while executing a precise shift in perspective:

* **Purely multiplicative arithmetic, Skolem arithmetic, and semigroup algebra:** In mathematical logic, the first-order study of natural numbers equipped solely with multiplication (without addition) dates back to Skolem arithmetic (1930), famous for its decidability via quantifier elimination. To achieve this decidability over $\mathbb{N}$ or $\mathbb{N}_{\ge 1}$ (where the identity element $1$ remains indispensable for defining prime numbers), Skolem decomposes each integer into an infinite vector of exponents $(e_1, e_2, e_3, \dots)$ in order to reduce multiplication to vector addition. Algebraically, $(\mathbb{N}_{\ge 2}, \cdot)$ also forms a free commutative semigroup whose irreducible elements are the prime numbers. Rather than breaking integers down into exponent vectors for automated theorem proving, or extracting *a posteriori* the prime support ($\text{supp}$) and the radical ($\text{rad}$) by division, $\mathcal{S}_{\mu}$ prioritizes **structural representation and abstraction**: by restricting the domain to $\mathbb{N}_{\ge 2}$ (excluding $0$ and $1$ as singular boundaries), it eliminates multiplicities at the first level to project each integer onto a flat, finite set signature $\text{Roots}(N) = \text{supp}(N) \setminus \{N\}$, isolates the quantitative excess in a global residue $r$, and unifies the set of irreducible sources within the empty class $\emptyset$.

* **Sieve algorithms and data representation:** In algorithmic number theory, classical generation and filtering methods—from the Sieve of Eratosthenes to its modern segmented or Atkin variants—adopt an imperative and sequential paradigm: they optimize computation time by destructively eliminating multiples during execution, erasing the trace of multiple factors of the same composite number. Conversely, $\mathcal{S}_{\mu}$ favors a declarative, timeless, and conservative representation: the predicate $\text{StrictMultiples}$ simultaneously records all direct generative arcs, while the notation $(\text{Roots}(N), \text{residue})$ replaces the opacity of positional base-$b$ encoding with a hybrid data structure that immediately exposes the multiplicative texture of the integer.

* **Declarative programming, static typing, and abstract interpretation:** In software engineering and formal verification, the proposed framework aligns directly with the principles of logic programming (such as Datalog) and abstract interpretation (Cousot & Cousot, 1977). Expressing the arithmetic network without division or the modulo operator makes it possible to envision constraint propagation resolution that is purely relational. Furthermore, the function $\text{Roots} : \mathbb{N}_{\ge 2} \to \mathcal{P}_{\text{finite}}(\mathbb{N}_{\ge 2})$ operates precisely as an abstraction function projecting concrete numerical values onto an abstract domain of finite invariants: over composite integers, concrete multiplication translates directly into the set union of signatures ($\text{Roots}(A \cdot B) = \text{Roots}(A) \cup \text{Roots}(B)$), offering a natural mechanism for statically verifiable multiplicative typing.

This positioning thus bridges the rigor of a relational characterization of prime numbers with the pragmatic needs of computer science: providing a declarative, division-free grammar capable of representing, classifying, and manipulating integers through their structural invariants.

## 3. Definition of the Formal System $\mathcal{S}_{\mu}$

The system operates over the domain of natural integers $\mathbb{N}_{\ge 2}$ and treats standard multiplication as a primitive relation already given over this domain. It relies on two fundamental predicates and a streamlined set of axioms, without resorting to the division symbol ($\div$), the modulo operator, an explicit order relation in the axioms, or a bootstrap axiom. The underlying domain nevertheless remains the ordered set of natural numbers, restricted here to the subset $\mathbb{N}_{\ge 2}$.

### Alphabet and Predicates

* $\text{IsPrime}(x)$: Unary predicate asserting that the integer $x$ is not a strict multiple (it is not produced by any multiplication $a \cdot b$ with $a, b \in \mathbb{N}_{\ge 2}$), while projecting its mark onto the set of its own strict multiples.

* $\text{StrictMultiples}(N, x)$: Binary predicate recording the direct structural relation between a composite integer $N$—produced by multiplication in the form $N = x \cdot y$ with $x, y \in \mathbb{N}_{\ge 2}$—and its **root** $x$, via its **co-factor** $y$. By construction of the system, $N$ is a strict multiple of $x$ and $x$ is necessarily prime.

### Axioms of Multiplicative Structure

The relational structure of the integer domain under multiplication is governed by the following static equivalence:

$$
\forall x \in \mathbb{N}_{\ge 2}, \quad \text{IsPrime}(x) \iff \forall y \in \mathbb{N}_{\ge 2}, \, \text{StrictMultiples}(x \cdot y, x)
$$

**Closure Axiom:**

$$
\forall N, x \in \mathbb{N}_{\ge 2}, \quad \text{StrictMultiples}(N, x) \implies \left(\text{IsPrime}(x) \land \exists y \in \mathbb{N}_{\ge 2}, \, N = x \cdot y\right)
$$

The multiplicative structure axiom does not describe a procedural generation over time: it establishes a **structural identity** over the completed network. Strict multiples are inscribed simultaneously into the network from the multiplication relation $N = x \cdot y$. The closure axiom restricts the domain of $\text{StrictMultiples}(N, x)$ solely to actual products $x \cdot y$, guaranteeing that the second argument $x$ is strictly prime and that there exists a **co-factor** $y \in \mathbb{N}_{\ge 2}$ realizing the product.

**Although the predicates** $\text{IsPrime}$ **and** $\text{StrictMultiples}$ **are defined jointly, the multiplicative graph contains no loops: for all** $x, y \in \mathbb{N}_{\geq 2}$**, we have** $x < x \cdot y$ *(a meta-theoretical remark, external to the language of the system, whose axioms use no order relation)*. Since the co-factor $y$ is always greater than or equal to $2$, the integer $x$ itself is never counted among its own multiples. This is precisely the meaning of the qualifier "strict."

> **Definition of the** $\text{Roots}$ **function and distinction from repeated factorization:** Whereas the classical notion of *multiple* designates an open and infinite relation (a prime such as $5$ generates an infinity of multiples $10, 15, 20, \dots$), the inverse projection establishes a well-defined **genuine mathematical function** returning a finite set:
>
> $$
> \text{Roots} : \mathbb{N}_{\ge 2} \longrightarrow \mathcal{P}_{\text{finite}}(\mathbb{N}_{\ge 2})
> $$
>
> $$
> \text{Roots}(N) = \{x \in \mathbb{N}_{\ge 2} \mid \text{StrictMultiples}(N, x)\} = \{d_1, d_2, \dots, d_n\}
> $$
>
> Unlike a mere descriptive relation or a multiplicative decomposition with exponents, $\text{Roots}$ possesses the characteristic properties of a total, well-defined set-theoretic mapping:
>
> * **Uniqueness and finiteness of the image:** To each given integer $N \in \mathbb{N}_{\ge 2}$, the function associates one and only one finite subset $\text{Roots}(N)$, each root $x \in \text{Roots}(N)$ being associated with its **co-factor** $y \in \mathbb{N}_{\ge 2}$ such that $N = x \cdot y$.
>
> * **Distinction between set-theoretic root and repeated prime factor:** Being a root of $N$ does not mean counting the multiplicity of factors in a product. For example, in classical arithmetic factorization $50 = 2 \cdot 5 \cdot 5$, the prime factor $5$ appears **twice**. In $\mathcal{S}_{\mu}$, being a root of $50$ simply means verifying the existence of a direct product $50 = x \cdot y$ with $x$ prime and a co-factor $y \ge 2$: since $50 = 2 \cdot 25$ (co-factor $25$) and $50 = 5 \cdot 10$ (co-factor $10$), the function returns the repetition-free set $\text{Roots}(50) = \{2, 5\}$ (similarly, for $12 = 2 \cdot 2 \cdot 3$, $\text{Roots}(12) = \{2, 3\}$).
>
> * **Complete partition of integers by cardinality:**
>
>   * **A prime number has the empty set as its image (**$n = 0$**):** An irreducible starting point in the network, it receives no incoming links ($\text{Roots}(p) = \emptyset$, for instance $\text{Roots}(7) = \emptyset$), yet it *is* a root of each of its strict multiples.
>
>   * **A composite integer has a non-empty finite set as its image (**$n \ge 1$**):** Thus, $\text{Roots}(6) = \{2, 3\}$ (two roots), $\text{Roots}(30) = \{2, 3, 5\}$ (three roots, so that $5$ is one of the roots of $30$), and a prime power such as $8$ or $9$ has a singleton as its image (respectively $\text{Roots}(8) = \{2\}$ and $\text{Roots}(9) = \{3\}$).
>
> *Note on the logical status of* $\text{Roots}$*:* In the strict first-order language of $\mathcal{S}_\mu$, the manipulated objects are solely integers connected by the binary predicate $\text{StrictMultiples}(N, x)$. The function $\text{Roots}(N)$ is merely a derived set-theoretic notation gathering into a single finite object all integers $x$ satisfying this relation for a given $N$, in order to facilitate its algebraic and computational use.
>
> **Fundamental nuance with the notion of prime divisor:** Although the notions of *root* and *prime divisor* appear similar on the surface, they differ profoundly in their logical status, their operational meaning, and their extension over $\mathbb{N}_{\ge 2}$:
>
> 1. **Formal asymmetry (**$\text{root} \implies \text{prime divisor}$**, but** $\text{prime divisor} \not\implies \text{root}$**):** Every root $x \in \text{Roots}(N)$ satisfies $N = x \cdot y$ with a co-factor $y \ge 2$ and $x$ prime, which implies in particular that $x$ is a prime divisor of $N$. Conversely, the reciprocal is false: in classical arithmetic, every prime number such as $7$ is a prime divisor of itself ($7 = 7 \cdot 1$), whereas in $\mathcal{S}_{\mu}$, $7$ **has no roots (**$\text{Roots}(7) = \emptyset$**)**, lacking a co-factor $y \in \mathbb{N}_{\ge 2}$ realizing $7 = x \cdot y$.
>
> 2. **The direct generative equation** $N = \text{root} \cdot \text{co-factor}$ **versus atomic splitting:** A *prime divisor* stems from an inverse operation of analysis or partitioning: one splits $N$ into atomic building blocks, as in $40 = 2 \cdot 2 \cdot 2 \cdot 5$ (three factors of $2$ and one factor of $5$, where neither appears as a direct binary link to $40$). Conversely, one speaks of a *root* only when there exists a **direct two-term generative link** $N = x \cdot y$ (with $x$ irreducible and its co-factor $y \in \mathbb{N}_{\ge 2}$): thus, $2$ is a root of $40$ via the direct production $40 = 2 \cdot 20$ (co-factor $20$), and $5$ is a root of $40$ via the direct production $40 = 5 \cdot 8$ (co-factor $8$), yielding $\text{Roots}(40) = \{2, 5\}$.
>
> 3. **Foundational precedence:** The notion of *prime divisor* presupposes already knowing what a prime number is and having division at one's disposal. Conversely, the relation $N = \text{root} \cdot \text{co-factor}$ relies solely on prior multiplication, and it is the absence of such an expression ($\text{Roots}(N) = \emptyset$) that *defines* what a prime number is.
>
> Membership in $\text{Roots}(N)$ thus reflects the explicit preservation of the direct multiplicative genesis of $N$ under two cumulative conditions:
>
> 1. **Direct connection with the global product (absence of composite intermediaries):** A composite integer receives no link from another composite integer, and a multi-term factored expression creates no intermediate link. Thus, in $20 = 5 \cdot 2 \cdot 2$, the network does not record an indirect link between $5$ and $10$ inside $20$: the relation $\text{StrictMultiples}(20, 5)$ directly links the root $5$ to the product $20$ (via the co-factor $4$ in $20 = 5 \cdot 4$), yielding $\text{Roots}(20) = \{2, 5\}$. Similarly, $5 \in \text{Roots}(30)$ originates from the direct product $30 = 5 \cdot 6$ (co-factor $6$), whereas the composite co-factor $6$ produces no link.
>
> 2. **Intrinsic irreducibility of the root:** Each element $d_i \in \text{Roots}(N)$ is itself produced by no other number under multiplication over $\mathbb{N}_{\ge 2}$ ($\text{IsPrime}(d_i)$).
>
> **Status of the co-factor** $y$ **("for all** $y \in \mathbb{N}_{\ge 2}$**"):** In the expression $N = x \cdot y$, the co-factor $y$ is not stored by this specific instance of the relation: it ranges indifferently over all integers $\ge 2$, whether they are **composite** (such as $y = 6$ in $30 = 5 \cdot 6$ or $y = 10$ in $50 = 5 \cdot 10$, where $y$ merely serves as an access co-factor from $5$ to $N$) or **prime** (such as $y = 2$ in $10 = 5 \cdot 2$, in which case $2$ in turn projects its own relation $\text{StrictMultiples}(10, 2)$ with the co-factor $5$, giving $\text{Roots}(10) = \{2, 5\}$).
> Whereas the raw result of a multiplication traditionally erases the operands that produced it—forcing recourse to division to recover its constituents—the set $\text{StrictMultiples}$ permanently retains the irreducible points of origin from which each integer $N$ is constructed.
>
> **Justification of the domain** $\mathbb{N}_{\ge 2}$ **and singularity of** $0$ **and** $1$**:**
> Restricting the domain of the mapping $\text{Roots}$ to $\mathbb{N}_{\ge 2}$ is not a technical limitation, but a structural condition necessary for the consistency of the system $\mathcal{S}_\mu$. Just as division by zero is undefined in classical arithmetic to preserve the consistency of operations, the images $\text{Roots}(0)$ and $\text{Roots}(1)$ are deliberately **undefined** due to the singular status of these two elements with respect to multiplication:
>
> * **The absorbing status of** $0$**:** Since $0 = p \cdot 0$ for every prime number $p$, extending the search for prime divisors to $0$ would assign to it the infinite set of all prime numbers ($\mathbb{P}$), which would immediately violate the finiteness axiom of root signatures and break the uniqueness of generative decomposition.
>
> * **The identity status of** $1$**:** As the multiplicative identity ($1 \cdot x = x$), $1$ precedes any multiplicative generation and results from no combination of factors in $\mathbb{N}_{\ge 2}$; associating a root signature with it would artificially conflate it with the empty class of prime numbers ($\emptyset$), even though it does not constitute a generating source of strict multiples.
>
> Thus, $0$ and $1$ form the singular boundaries (absorbing and neutral) that frame the structure without belonging to its active fabric: $\mathbb{N}_{\ge 2}$ constitutes the unique domain over which the notion of a finite generative signature is intrinsically well-defined.
>
> **Positioning relative to the classical prime support (**$\text{supp}$**)**
>
> It is also appropriate to formally distinguish the $\text{Roots}$ function from the algebraic notion of the *prime support* of an integer, classically denoted $\text{supp}(N) = \{p \in \mathbb{P} \mid p \mid N\}$. Although both objects coincide in extension over composite integers, they differ profoundly in their logical construction, their behavior on prime numbers, and the relational structure they encode:
>
> 1. **Inversion of logical priority:** The prime support $\text{supp}(N)$ presupposes prior access to the divisibility relation ($p \mid N$) and the already constituted set $\mathbb{P}$ of prime numbers; it is merely a descriptive subset extracted *a posteriori* from an integer's decomposition. Conversely, $\text{Roots}(N)$ emerges directly from the sole relation of strict multiplication ($N = x \cdot y$), with no recourse to division, and constitutes precisely the operator that allows prime numbers to be defined and isolated.
>
> 2. **Breaking reflexivity and partitioning integers (**$\text{Roots}(N) = \text{supp}(N) \setminus \{N\}$**):** Because divisibility is reflexive ($p \mid p$), classical support associates every prime number $p$ with the singleton $\text{supp}(p) = \{p\}$, making it impossible to distinguish by cardinality alone between a prime number and a prime power (for example $\text{supp}(7) = \text{supp}(49) = \{7\}$). In $\mathcal{S}_{\mu}$, requiring a co-factor $y \in \mathbb{N}_{\ge 2}$ eliminates this reflexivity: across the entire domain $\mathbb{N}_{\ge 2}$, we have exactly $\text{Roots}(N) = \text{supp}(N) \setminus \{N\}$. This set-theoretic subtraction transforms the object into an absolute discriminating criterion: the image is empty ($\emptyset$) if and only if $N$ is prime, and non-empty as soon as $N$ is composite.
>
> 3. **Preservation of the direct generative link (the co-factor):** Finally, $\text{supp}(N)$ is an isolated set that merely lists the prime factors of a number while erasing the multiplicative path that produces it. In contrast, each element $x \in \text{Roots}(N)$ remains inseparable from the direct binary equation $N = x \cdot y$: it designates not a mere atomic ingredient, but the origin of a direct generative arc connecting the root $x$ to the product $N$ via its co-factor $y$.

### Axiom of Negative Emergence and Absence of Circularity

The primality of any integer $N \ge 2$ reduces to the fact of not being a strict multiple, that is, having the empty set as its image under the $\text{Roots}$ function:

$$
\forall N \in \mathbb{N}_{\ge 2}, \quad \text{IsPrime}(N) \iff \neg \exists x \in \mathbb{N}_{\ge 2}, \, \text{StrictMultiples}(N, x) \iff \text{Roots}(N) = \emptyset
$$

This formulation rests upon a strict logical hierarchy that rules out any circularity:

1. **Multiplication precedes the system:** The operation $\cdot$ and the set of all products $x \cdot y$ over $\mathbb{N}_{\ge 2}$ constitute a prior foundation independent of the predicates of $\mathcal{S}_{\mu}$.

2. **A strict multiple is a product of multiplication:** By the closure axiom, belonging to the first argument of $\text{StrictMultiples}$ requires being the result of a product $x \cdot y$ ($x, y \in \mathbb{N}_{\ge 2}$).

3. **A prime is not a strict multiple:** Saying that $N$ is prime amounts directly to saying that it is not produced by any multiplication over $\mathbb{N}_{\ge 2}$, whence $\text{Roots}(N) = \emptyset$.

Coupled with the precedence of multiplication, this axiom automatically locks in membership in the predicate $\text{IsPrime}$ without any arbitrary choice or bootstrap axiom:

* On the one hand, no composite integer can be imposed as prime: whenever $N = x \cdot y$ with $x$ prime and a co-factor $y \ge 2$, the structure axiom enforces $\text{StrictMultiples}(N, x)$ (hence $x \in \text{Roots}(N)$ and $\text{Roots}(N) \neq \emptyset$), which immediately rules out $\text{IsPrime}(N)$.

* On the other hand, since the integer $2$ cannot be produced by any multiplication $x \cdot y$ with $x, y \in \mathbb{N}_{\ge 2}$, it satisfies $\text{Roots}(2) = \emptyset$, which directly entails $\text{IsPrime}(2)$.

> **Semantic status and characterization over the structure** $(\mathbb{N}_{\ge 2}, \cdot)$**:**
> On a purely syntactic level, the coupling between $\text{IsPrime}$ and $\text{StrictMultiples}$ operates as a mutual declarative specification. However, $\mathcal{S}_\mu$ does not operate in a syntactic vacuum: it is directly interpreted over the standard arithmetic structure of the multiplicative semigroup $(\mathbb{N}_{\ge 2}, \cdot)$, where multiplication is already given as a completed semantic foundation. Within this interpreted structure, the strict growth of products ($x < x \cdot y$ for all $x, y \in \mathbb{N}_{\ge 2}$) is an intrinsic property of the multiplication relation itself. It establishes the well-foundedness of the network without needing to introduce an order symbol into the formal language, guaranteeing the uniqueness of the extension of the predicates $\text{IsPrime}$ and $\text{StrictMultiples}$.

## 4. Structural Consequences: Root Decomposition and Condensed Notation

For every composite integer $N$, the finite set $\text{Roots}(N) = \{d_1, d_2, \dots, d_n\}$ ($n \ge 1$) returned by the $\text{Roots}$ function constitutes in itself its canonical, local, and flat single-level root decomposition, deduced solely from multiplication without ever resorting to division or leaving the domain $\mathbb{N}_{\ge 2}$.

### Theorem (Root closure and finiteness)

Let $N$ be a composite integer. The image $\text{Roots}(N)$ is a non-empty finite set that coincides exactly with the set of distinct prime divisors of $N$. In other words, every prime number dividing $N$ belongs as a unique element to $\text{Roots}(N)$, and there are no others.

*Proof:*

* Let $p$ be a prime number dividing $N$. We write $N = p \cdot y$.

* $y \neq 1$, because $N$ is composite (thus $N \neq p$). Moreover, $y \neq 0$. Consequently, the co-factor satisfies $y \ge 2$.

* By the structure axiom, $\text{IsPrime}(p)$ yields $\text{StrictMultiples}(p \cdot y, p)$, that is, $\text{StrictMultiples}(N, p)$. Thus $p \in \text{Roots}(N)$.

* Conversely, by the closure axiom, every element $x \in \text{Roots}(N)$ is necessarily prime and divides $N$ (which also guarantees the finiteness of $\text{Roots}(N)$ for any given $N$). $\blacksquare$

### Root Decomposition and Condensed Notation

For every composite integer $N \in \mathbb{N}_{\ge 2}$, denoting $\text{Roots}(N) = \{d_1, d_2, \dots, d_n\}$ ($n \ge 1$) the non-empty finite set returned by the $\text{Roots}$ function:

* either $N$ coincides directly with the product of the elements of $\text{Roots}(N)$:

$$
N = d_1 \cdot d_2 \cdot \dots \cdot d_n
$$

* or there exists a unique integer $r \in \mathbb{N}_{\ge 2}$, called the **residue**, such that:

$$
N = d_1 \cdot d_2 \cdot \dots \cdot d_n \cdot r
$$

Distinct from the individual **co-factors** $y_i$ specific to each binary link $N = d_i \cdot y_i$, the global residue $r$ measures the quantitative excess separating the pure product of distinct roots from the integer $N$ itself. This residue $r$ introduces no new exogenous prime divisor: $N$ strictly has **only** the elements of $\text{Roots}(N)$ as prime divisors. Indeed, since $\text{Roots}(N)$ is by definition the exhaustive set of all roots of $N$:

> 1. If $r$ is itself prime, since the product of roots $d_1 \cdot \dots \cdot d_n \ge 2$ (as $n \ge 1$), the equality $N = (d_1 \cdot \dots \cdot d_n) \cdot r$ guarantees that $N$ is a strict multiple of $r$ ($\text{StrictMultiples}(N, r)$). By definition of the set $\text{Roots}(N)$, $r$ **therefore already belongs to** $\text{Roots}(N)$ (this occurs when a root appears squared in $N$, such as $r = 5 \in \{2, 5\}$ for $N = 50$, or $r = 2 \in \{2, 3\}$ for $N = 12$). It can under no circumstances be a prime external to $\text{Roots}(N)$.
>
> 2. If $r$ is composite, by associativity of multiplication, every root $q \in \text{Roots}(r)$ also satisfies $\text{StrictMultiples}(N, q)$ and therefore already belongs to $\text{Roots}(N)$ by virtue of the root closure theorem.

The network thus exhausts the entirety of the prime families constituting $N$ within the finite set $\text{Roots}(N)$, with the residue composed exclusively of the same prime divisors in the form of quantitative excess.

### Structural Examples:

* For $N = 7$ (prime), $\text{Roots}(7) = \emptyset$ (whereas $7$ is a prime divisor of itself in classical arithmetic).

* For $N = 40$, $\text{Roots}(40) = \{2, 5\}$ (arising from the direct links $40 = 2 \cdot 20$ with co-factor $20$ and $40 = 5 \cdot 8$ with co-factor $8$, in contrast to the atomic split $40 = 2 \cdot 2 \cdot 2 \cdot 5$), with global residue $r = 4$ ($40 = 2 \cdot 5 \cdot 4$).

* For $N = 50$, although the repeated factorization is written $50 = 2 \cdot 5 \cdot 5$ (where $5$ appears twice), the $\text{Roots}$ function returns the set $\text{Roots}(50) = \{2, 5\}$ (arising from the direct productions $50 = 2 \cdot 25$ and $50 = 5 \cdot 10$), accompanied by the residue $r = 5$ ($50 = 2 \cdot 5 \cdot 5$).

* For $N = 80$, $\text{Roots}(80) = \{2, 5\}$ (respective co-factors $40$ and $16$), with residue $r = 8$ ($80 = 2 \cdot 5 \cdot 8$). According to the closure theorem, if a prime number divided the residue $8$, it would divide $80$ and already belong to $\text{Roots}(80)$. Since $8$ contains only $2$'s, it introduces no new prime divisor.

* For $N = 12$, $\text{Roots}(12) = \{2, 3\}$ ($12 = 2 \cdot 3 \cdot 2$).

* For $N = 30$, $\text{Roots}(30) = \{2, 3, 5\}$, fixing the pure root notation $30 = 2 \cdot 3 \cdot 5$ (no residue).

### Partition into Root Equivalence Classes and Internal Traversal via the Residue

As a well-defined mapping from $\mathbb{N}_{\ge 2}$ to $\mathcal{P}_{\text{finite}}(\mathbb{N}_{\ge 2})$, the $\text{Roots}$ function naturally induces an equivalence relation $\sim$ on the domain connecting integers that share the exact same irreducible signature:

$$
\forall A, B \in \mathbb{N}_{\ge 2}, \quad A \sim B \iff \text{Roots}(A) = \text{Roots}(B)
$$

This relation establishes a complete and canonical partition of $\mathbb{N}_{\ge 2}$ into homogeneous multiplicative families, exhibiting three remarkable structural properties:

* **Unification of prime numbers in the empty class:** While the partitioning of integers according to their distinct prime factors is known in classical arithmetic (via equality of prime supports or radicals), the relation induced by $\text{Roots}$ differs on a fundamental point. By eliminating reflexivity on prime numbers ($\text{Roots}(p) = \emptyset$), it gathers the entirety of prime numbers into a **single equivalence class** (the class of the empty set $\{2, 3, 5, 7, 11, \dots\}$), thereby isolating the irreducible sources of the network from the various families of composite multiples they generate (such as the class $\{2\} = \{4, 8, 16, \dots\}$ or the class $\{2, 5\} = \{10, 20, 40, 50, 80, \dots\}$).

* **Internal multiplicative stability:** Each equivalence class of composites is closed under multiplication: if $A \sim B$, then $\text{Roots}(A \cdot B) = \text{Roots}(A)$, so the product $A \cdot B$ remains within the same equivalence class without ever introducing an extraneous root.

* **Internal generation of a class by varying the residue:** The condensed notation $N = (d_1 \cdot d_2 \cdot \dots \cdot d_n) \cdot r$ directly illuminates the internal organization of each class of composites. The pure product of roots $R = d_1 \cdot d_2 \cdot \dots \cdot d_n$ constitutes the **minimal representative** of the class (without residue), while the residue $r$ acts as the traversal variable within that same class: since $r$ is constrained to consist solely of elements from $\text{Roots}(N)$, multiplying $r$ by any root $d_i$ generates a new element of the same equivalence class (for example, starting from the minimal representative $10 = 2 \cdot 5$ of the class $\{2, 5\}$, one traverses the class via $(2 \cdot 5) \cdot 2 = 20$, $(2 \cdot 5) \cdot 4 = 40$, $(2 \cdot 5) \cdot 5 = 50$, etc.).

> **Set-theoretic root signature versus scalar contraction (the classical radical):**
> In number theory, the product $R = d_1 \cdot d_2 \cdot \dots \cdot d_n$ of the distinct prime factors of a composite integer is classically referred to as the *radical* ($\text{rad}(N)$). Although $R$ coincides numerically with the minimal representative of a composite equivalence class in $\mathcal{S}_\mu$, the root approach differs in two essential respects:
>
> 1. **Preservation of link individuality:** The radical merges factors through multiplication into a single scalar (e.g., $\text{rad}(12) = 6$), erasing the plurality of direct generative arcs. Conversely, the signature $\text{Roots}(12) = \{2, 3\}$ preserves the distinct identity of each root and its own binary link with $12$.
>
> 2. **Separation of prime sources:** Since the radical is defined across all of $\mathbb{N}_{\ge 1}$ by $\text{rad}(p) = p$, it keeps each prime number in its own singleton class, whereas $\text{Roots}(p) = \emptyset$ groups all irreducible sources into a single foundational class.

> **Contrast with classical modular equivalence:** In number theory, modular congruence ($A \equiv B \pmod m$) constitutes the archetype of partitioning integers into equivalence classes. However, modular equivalence relies on an **external, parametric, and hybrid** grid: it depends on the arbitrary choice of a modulus $m$ (corresponding to the last digit in base $m$) and blends multiplication with additive shift via Euclidean division ($A = q \cdot m + r$). Conversely, the relation $A \sim B$ induced by $\text{Roots}$ defines an **intrinsic, unique, and purely multiplicative** partition: independent of any external modulus or numeral base, it groups integers solely according to their generative constitution within the multiplicative network.

> **Remark — Decomposition of the residue and connection with classical roots:**
> In our system $\mathcal{S}_\mu$, the product of roots $R = \prod_{p \in \text{Roots}(n)} p$ constitutes the unique primitive reference frame of the equivalence class of $n$, and every integer $n \ge 2$ is written without loss as:
>
> $$
> n = \text{residue} \times R
> $$
>
> We call the **tier degree**, denoted $k$, the number of consecutive times $n$ can be divided by $R$ yielding an integer quotient (that is, the number of complete extractions of the primitive reference frame $R$ possible before the quotient is no longer divisible by $R$, for lack of all necessary roots to form an additional tier).
> This initial residue then systematically decomposes (for all $k \ge 1$, with $R^0 = 1$) into two components:
>
> $$
> \text{residue} = s \cdot R^{k-1}
> $$
>
> * **the tier share** $R^{k-1}$, which gathers the $k-1$ remaining successive extractions of the reference frame needed to reach the tier $R^k$;
>
> * **the surplus** $s$, which is the final quotient not divisible by $R$, allowing the number to be read as $s$ "bundles" of the tier $R^k$ ($n = s \cdot R^k$).
>
> When this surplus is neutral ($s = 1$), the residue reduces exactly to $R^{k-1}$, and the foundational formula $n = \text{residue} \times R$ directly becomes:
>
> $$
> n = R^{k-1} \times R = R^k
> $$
>
> **The reference frame** $R$ **is then directly the classical** $k$**-th root of** $n$ ($\sqrt[k]{n} = R$, as for $25 = 5^2 \to 5$ or $900 = 30^2 \to 30$).
>
> This separation makes it possible both to recover exact classical roots at the points $R^k$ and to maintain an ordered reading of all other members of an equivalence class (for example, for $200$ with reference frame $R = 10$, two successive divisions by $10$ give $200 \div 10 = 20$ and then $20 \div 10 = 2$, a quotient no longer divisible by $10$, hence $k = 2$ and $s = 2$: $200$ reads as two bundles of the tier $10^2$ with square root $10$).
>
> **In summary**, for every integer $n \ge 2$ with primitive reference frame $R = \prod_{p \in \text{Roots}(n)} p$, the decomposition $\text{residue} = s \cdot R^{k-1}$ establishes the general equivalence:
>
> $$
> n = s \cdot R^k \iff R = \sqrt[k]{\frac{n}{s}}
> $$
>
> In other words, **the product** $R$ **of the roots of** $n$ **always constitutes a canonical integer** $k$**-th root of** $n$**, up to the exact surplus** $s$ (and a strict classical $k$-th root whenever $s = 1$).

### Connection to Prime Factorization: Role of the Reference, Uniform Extraction, and Conversion

The Fundamental Theorem of Arithmetic forms the cornerstone of integer study: by decomposing every integer greater than $1$ into a unique product of prime powers ($n = \prod p_i^{a_i}$), it provides the finest possible atomic representation. The expression $n = s \cdot R^k$ arising from the $\mathcal{S}_\mu$ system makes no claim to compete with this foundational decomposition, with which it remains fully compatible; it simply offers a **complementary reading grid**, situated at a higher level of grouping, to facilitate structural interpretation and everyday use.

#### From Numerical Radical to Structural Reference: The Division of Roles

In classical number theory, the product of the distinct prime factors of an integer is known as the *radical*, yet it is almost exclusively treated as a mere numerical function used to bound quantities in analytic proofs. By elevating it to the rank of **primitive reference ($R$)**, the $\mathcal{S}_\mu$ system grants it a genuinely structural role within the anatomy of a number:

* **A lossless condensation of the root signature:** Because $R$ is by construction a pure product of distinct prime factors (guaranteed to be square-free), it condenses the set $\text{Roots}(n)$ into a single integer **with no loss of information**. Thus, an exact two-way correspondence holds: the set of roots determines $R$, and simply reading $R$ immediately and unambiguously recovers the original prime roots (or the single prime root $R = p$ when the number is a pure prime power). Conversely, a classical expression such as $144 = 12^2$ relies on a composite base ($12 = 2^2 \cdot 3$) that mixes repeated and single factors, whereas the form $144 = 4 \cdot 6^2$ isolates the pure reference $R = 6 = 2 \cdot 3$.
* **An always-composite uniform foundation $R^k$:** For any composite integer $n$, the foundation $R^k$ is never prime. Whenever $n$ has at least two distinct roots ($m \ge 2$), the reference $R$ is itself already composite from the very first tier ($k \ge 1$); and when $n$ admits only a single prime root ($n = p^a$ with $a \ge 2$), its composite nature forces a tier $k = a \ge 2$, placing $R^k = p^k$ firmly in the composite domain. Every composite integer thus rests on a foundation that is itself already structured.
* **A clear separation between qualitative identity and quantitative measure:** The expression $n = s \cdot R^k$ cleanly distributes roles across its three components. The **reference $R$** alone carries the entire **qualitative identity** of the number (which prime building blocks it is made of) and fixes its equivalence family. The **tier $k$** and the **unique surplus $s$**, meanwhile, measure only the **quantitative level** reached by this foundation and the **asymmetry** of the exponents relative to a perfect power $R^k$.

#### Connection to the $k$-th Root: The Greatest Uniform Extraction of Roots

Writing a composite integer in the form $n = R^k \cdot s$ directly exhibits its connection to the $k$-th root:

$$\sqrt[k]{n} = \sqrt[k]{R^k \cdot s} = R\sqrt[k]{s} \qquad \text{and conversely} \qquad R = \sqrt[k]{\frac{n}{s}}$$

This operation extends a familiar practice from elementary arithmetic—reducing a radical to its simplest form, such as $\sqrt{20} = 2\sqrt{5}$—while following a structural logic distinct from standard simplifications:

* **Classical simplifications arbitrarily lock the degree of the root** (most often the square, $k = 2$) and seek to extract the largest possible factor in front of the radical, even at the cost of breaking the square-free purity of the base or leaving a prime root trapped under the radical. Thus, for $288 = 6^2 \cdot 8$, schoolbook reduction absorbs the square $2^2$ contained in the surplus $s = 8$ to write $\sqrt{288} = 12\sqrt{2}$ (using a composite base $12 = 2^2 \cdot 3$), while for $72 = 2 \cdot 6^2$, stepping up to the cube root ($\sqrt[3]{72} = 2\sqrt[3]{9}$) extracts the factor $2$ but leaves the factor $3$ trapped under the radical.
* **Conversely, the expression $\sqrt[k]{n} = R\sqrt[k]{s}$ locks the complete base of roots ($R$)** and lets the degree $k$ adjust to the anatomy of the number itself. For $288 = 6^2 \cdot 8$, it yields $\sqrt{288} = 6\sqrt{8}$, keeping the square-free reference $R = 6$ intact; for $72 = 2 \cdot 6^2$, it yields $\sqrt{72} = 6\sqrt{2}$, extracting both roots $\{2, 3\}$ simultaneously at the maximum shared tier $k = 2$.

Formally, $\sqrt[k]{n} = R\sqrt[k]{s}$ thus expresses **the greatest uniform extraction of the complete set of roots of $n$**: $k$ is the maximum degree at which the primitive reference $R$ emerges as a single block without leaving behind any of the number's prime building blocks, and $R$ coincides directly with the exact $k$-th root of the number whenever its surplus is neutral ($s = 1$).

#### Conversion Rule from Prime Factorization to the $s \cdot R^k$ Form

For any composite integer $n \ge 4$, converting from its canonical prime factorization to its condensed form in $\mathcal{S}_\mu$ proceeds mechanically in four steps. Given the atomic expression:

$$n = p_1^{a_1} \cdot p_2^{a_2} \cdots p_m^{a_m}$$

where $p_1, p_2, \dots, p_m$ denote distinct prime numbers and $a_i \ge 1$ their respective exponents (with $m \ge 2$, or $a_1 \ge 2$ if $m = 1$):

1. **Extracting the root signature:** Retain only the set of prime bases while setting aside their exponents, namely $\text{Roots}(n) = \{p_1, p_2, \dots, p_m\}$.
2. **Computing the primitive reference ($R$):** Take the simple product of the elements in this signature (reducing each exponent to $1$), namely $R = \prod_{i=1}^m p_i = p_1 \cdot p_2 \cdots p_m$.
3. **Determining the tier degree ($k$):** Identify the smallest exponent in the decomposition, which sets the maximum number of complete extractions of the reference $R$:

$$k = \min(a_1, a_2, \dots, a_m)$$


4. **Isolating the unique surplus ($s$):** Subtract this tier $k$ from each initial exponent and recombine the remaining factors:

$$s = \prod_{i=1}^m p_i^{a_i - k}$$



*(The global residue in the form $n = \text{residue} \times R$ follows immediately as $\text{residue} = s \cdot R^{k-1} = \prod_{i=1}^m p_i^{a_i - 1}$.)*

This construction inherently guarantees the uniqueness and structural property of the surplus $s$: since $k$ is the minimum of the exponents, at least one of the differences $a_i - k$ equals zero, eliminating the corresponding prime factor and ensuring that $s$ is never divisible by $R$. When all exponents $a_i$ are equal, all differences $a_i - k$ vanish: the surplus becomes neutral ($s = 1$) and the integer coincides with a pure power of the reference ($n = R^k$).

Conversely, returning to the prime factorization is equally direct: one simply expands $R$ and $s$ into prime factors and adds their exponents ($a_i = k + b_i$, where $b_i$ is the exponent of $p_i$ in $s$).

#### Step-by-Step Application to $N = 90,000$ and Two-Scale Reading

Applying this bridge to the integer $90,000$ illustrates how horizontal grouping reveals an architecture that column-wise notation tends to obscure:

* **Atomic starting point:** $90,000 = 2^4 \cdot 3^2 \cdot 5^4$. In this form, the factors are separated by independent bases and the global factor $100$ ($2^2 \cdot 5^2$) remains visually dissolved.
* **Step 1 (Signature):** Identify the distinct bases: $\text{Roots}(90,000) = \{2, 3, 5\}$.
* **Step 2 (Primitive reference):** Form their pure product: $R = 2 \cdot 3 \cdot 5 = 30$.
* **Step 3 (Tier degree):** Since the exponents are $(4, 2, 4)$, their minimum is $k = \min(4, 2, 4) = 2$, isolating the uniform foundation $30^2 = 2^2 \cdot 3^2 \cdot 5^2$.
* **Step 4 (Unique surplus):** Subtracting $k = 2$ from each exponent leaves $(4-2, \, 2-2, \, 4-2) = (2, 0, 2)$, yielding:

$$s = 2^2 \cdot 3^0 \cdot 5^2 = 2^2 \cdot 5^2 = 100$$


* **Final condensed form:** $90,000 = 100 \cdot 30^2$ (with a global residue of $100 \cdot 30^1 = 3,000$).

In this form, $100$ becomes directly legible again as a single whole object: $90,000$ immediately appears as **$100$ "groups" of the $30^2$ tier ($900$)**. Its kinship with $900$ ($1 \cdot 30^2$) and $30$ ($1 \cdot 30^1$) within the same $\{2, 3, 5\}$ family leaps off the page, and extracting its square root mentally becomes effortless: since the tier is $k = 2$ and the surplus $100$ equals $10^2$, one immediately reads $\sqrt{90,000} = 30\sqrt{100} = 30 \cdot 10 = 300$.

The two representations thus fit together as two complementary reading scales for the same integer: a **macroscopic level ($s \cdot R^k$)**, which allows one to grasp at a glance the qualitative backbone of a number, assign it to its equivalence family, or simplify ratios without manipulating individual exponents, and a **microscopic level ($\prod p_i^{a_i}$)**, to which one descends whenever it is necessary to dissect the internal structure of the surplus $s$ or combine integers belonging to different primitive references.

Beyond mere notational convenience, this two-scale reading sheds concrete light on the direct link between an integer's multiplicative composition and the general notion of a root. Traditional instruction typically anchors intuition about powers and roots in geometry—the side of a square for $k = 2$, the edge of a cube for $k = 3$—a visual aid that breaks down as soon as the degree exceeds three, relegating the general $k$-th root to purely formal rules.

By replacing that geometric image with an internal reading of a number's architecture, the expression $n = s \cdot R^k$ transposes the very principle of Euclidean division into the multiplicative realm of powers: just as division with remainder separates what divides evenly (the quotient) from what resists division (the remainder), the form $\sqrt[k]{n} = R\sqrt[k]{s}$ assigns to every composite integer a "root quotient" ($R$)—the qualitative base extracted cleanly at the uniform tier $k$—and an irreducible remainder ($s$) left under the radical. Without ever leaving exact arithmetic—as the fundamental identity $n = s \cdot R^k$ remains wholly within $\mathbb{N}$, while the block $\sqrt[k]{s}$ stays frozen as an irreducible symbolic remainder—extracting the $k$-th root thus becomes immediately intelligible for any degree $k \ge 2$, giving every number a readable form directly governed by its internal construction, rather than confining it to a binary choice between a perfect power and an opaque radical.

### Generalization by Descent on the Surplus: The Multiplicative Stratification Theorem

In the decomposition $n = s \cdot R^k$ established above for any composite integer $n$, the primitive reference $R = \prod_{p \in \text{Roots}(n)} p$ captures in a single block the totality of the active roots of $n$, while the surplus $s$ gathers the quantitative excess remaining beyond the uniform tier $k$. Whenever $s > 1$, the roots composing $s$ necessarily belong to $\text{Roots}(n)$: because multiplication introduces no extraneous roots and the maximality of $k$ ensures that $R$ does not divide $s$, the surplus $s$ is strictly smaller than $n$ ($1 \le s < n$) and draws solely upon a strict subset of the roots of $R$.

A classical representation that isolates each prime power $p_i^{a_i}$ splits an integer into independent columns ordered by prime magnitude: the exponents $a_i$ remain decoupled, so that the horizontal levels of an integer can only be reconstructed *a posteriori* by externally sorting exponents and computing successive differences. Conversely, in $\mathcal{S}_\mu$, taking the **complete reference** of the roots of a composite integer as the primary object immediately couples all of its generators: one simply repeats the extraction of the maximal reference from each successive surplus **as long as that surplus remains composite**, and naturally stops the descent as soon as the surplus reaches $1$ or a prime number $p$ (which has no reference since $\text{Roots}(p) = \emptyset$).

#### Multiplicative Stratification Theorem

Every integer $N \in \mathbb{N}_{\ge 2}$ admits a **unique** representation of the form:

$$N = R_1^{k_1} \cdot R_2^{k_2} \cdots R_m^{k_m} \cdot s$$

where:

* $m \ge 0$ (with $m = 0$ and the empty product equal to $1$ if and only if $N$ is prime);
* for each $i \in \{1, \dots, m\}$, $k_i \ge 1$ and $R_i > 1$ is a square-free product of one or more distinct roots forming a composite stratum ($R_i^{k_i} \ge 4$), such that whenever $m \ge 2$, each subsequent reference $R_{i+1}$ is a strict divisor of $R_i$ ($1 < R_{i+1} < R_i$ and $R_{i+1} \mid R_i$);
* the **final surplus** $s$ is not composite—that is, either $s = 1$ or $s = p$ is a prime number ($\text{Roots}(p) = \emptyset$)—and whenever $m \ge 1$ and $s = p$ is prime, $p$ is a strict divisor of the last reference $R_m$ ($p \mid R_m$ and $p < R_m$).

*Proof:*

**1. Existence and termination at a non-composite surplus ($s = 1$ or $s$ prime):**

* *Case where $N = p$ is prime:* We have $\text{Roots}(p) = \emptyset$: the integer $p$ possesses no reference and is not decomposed. The representation is written directly with $m = 0$ composite strata and final surplus $s = p$, namely $N = p$.
* *Case where $N$ is composite:* The set $\text{Roots}(N)$ is finite and non-empty. Setting the leading reference $R_1 = \prod_{p \in \text{Roots}(N)} p$ and extracting the maximal tier $k_1 \ge 1$ such that $R_1^{k_1}$ divides $N$ gives $N = R_1^{k_1} \cdot s_1$ with $1 \le s_1 < N$ (since $R_1^{k_1} \ge 4$, $N$ being composite). Because every prime divisor of $s_1$ divides $N$, $s_1$ involves no root outside $\text{Roots}(N)$; moreover, by the maximality of $k_1$, $R_1$ does not divide $s_1$, ensuring that at least one root of $R_1$ is absent from $s_1$.

As long as the current surplus $s_i$ is **composite** ($\text{Roots}(s_i) \neq \emptyset$), we apply the exact same principle: we form its complete reference $R_{i+1} = \prod_{p \in \text{Roots}(s_i)} p$ and extract the maximal tier $k_{i+1} \ge 1$ such that $s_i = R_{i+1}^{k_{i+1}} \cdot s_{i+1}$. At each step:

* the number of distinct roots in the surplus strictly decreases ($\vert{}\text{Roots}(s_{i+1})\vert{} < \vert{}\text{Roots}(s_i)\vert{}$);
* the numerical value of the surplus strictly decreases in $\mathbb{N}_{\ge 1}$ ($N > s_1 > s_2 > \dots \ge 1$).

Because the initial set $\text{Roots}(N)$ is finite, this descent necessarily stops in a finite number $m \ge 1$ of steps as soon as the surplus $s = s_m$ ceases to be composite, that is, either when $s = 1$ or when $s = p$ is a prime number ($\text{Roots}(p) = \emptyset$). In the latter case, $p$ divides $s_{m-1} = R_m^{k_m} \cdot p$, so $p \in \text{Roots}(s_{m-1})$ and $p \mid R_m$; furthermore, $p < R_m$ strictly, otherwise $s_{m-1} = R_m^{k_m + 1}$ would contradict the maximality of $k_m$. We thus obtain:

$$N = R_1^{k_1} \cdot R_2^{k_2} \cdots R_m^{k_m} \cdot s$$

**2. Uniqueness:**

* *Case where $N = p$ is prime:* Since every stratum $R_i^{k_i}$ in a valid representation satisfies $R_i^{k_i} \ge 4$ (composite), no stratum can divide the prime $p$. Hence $m = 0$ and $s = p$ necessarily.
* *Case where $N$ is composite:* Suppose $N$ admits two valid stratified representations:

$$N = R_1^{k_1} \cdot R_2^{k_2} \cdots R_m^{k_m} \cdot s = Q_1^{l_1} \cdot Q_2^{l_2} \cdots Q_r^{l_r} \cdot s'$$

Since $N$ is composite whereas $s$ and $s'$ are non-composite ($1$ or prime), we necessarily have $m \ge 1$ and $r \ge 1$.

* *Uniqueness of the leading reference ($R_1 = Q_1$):* By strict nested divisibility ($R_{i+1} \mid R_i$) and the condition $s \mid R_m$ when $s$ is prime, neither subsequent strata nor the final surplus $s$ introduce any new root: the distinct prime factors of $N$ are precisely those composing $R_1$, and likewise those composing $Q_1$. Since both references are square-free products of the exact same distinct roots in $\text{Roots}(N)$, we get $R_1 = Q_1 = \prod_{p \in \text{Roots}(N)} p$.
* *Uniqueness of the leading height ($k_1 = l_1$):* If $k_1 < l_1$, canceling $R_1^{k_1} = Q_1^{k_1}$ leaves:

$$R_2^{k_2} \cdots R_m^{k_m} \cdot s = R_1^{l_1 - k_1} \cdot Q_2^{l_2} \cdots Q_r^{l_r} \cdot s'$$



Since $l_1 - k_1 \ge 1$, $R_1$ would divide the left-hand surplus $s_1 = R_2^{k_2} \cdots R_m^{k_m} \cdot s$. Yet:
* if $m = 1$, then $s_1 = s$ is either $1$ (not divisible by $R_1 > 1$) or a prime $p < R_1$ (which $R_1$ cannot divide either);
* if $m \ge 2$, every prime factor of $s_1$ divides $R_2$, and since $R_1$ is square-free and $R_2$ is a strict divisor of $R_1$, at least one root of $R_1$ does not divide $R_2$ and hence does not divide $s_1$.
In either case, $R_1$ cannot divide $s_1$. By symmetry, $k_1 > l_1$ is excluded; hence $k_1 = l_1$.


* *Uniqueness of subsequent strata and of the final surplus ($s = s'$):* Canceling $R_1^{k_1} = Q_1^{l_1}$ leaves the equality of the two surpluses $s_1 = s'_1$. If $s_1$ is non-composite ($s_1 = 1$ or $s_1$ prime), then $m = 1$ and $r = 1$ (since $m \ge 2$ would make $s_1$ a multiple of the composite stratum $R_2^{k_2} \ge 4$), yielding $s = s_1 = s'_1 = s'$. If $s_1$ is composite, iterating the exact same reasoning step by step until terminating at the non-composite surplus yields $m = r$, $R_i = Q_i$ and $k_i = l_i$ for all $i \in \{1, \dots, m\}$, together with $s = s'$. $\blacksquare$

> **Remark — From pure theory to software implementation:**
> On a purely theoretical level, the descent thus stops as soon as the surplus $s$ is prime (or equal to $1$), strictly honoring the fact that a prime number possesses neither roots ($\text{Roots}(p) = \emptyset$) nor a reference. By contrast, to handle all integers under a uniform data structure in the software implementation (`SmuEngine`, Section 6), one simply adopts a representation convention writing an eventual prime final surplus $s = p$ as a unit-exponent stratum $p^1$ ($R_{m+1} = p$, $k_{m+1} = 1$), uniformly reducing the terminal residue to $1$.

---

## 5. Applications: Mental Arithmetic and Declarative Computer Science

Beyond its foundational interest, the formalization of $\mathcal{S}_{\mu}$ provides concrete levers both for the cognitive apprehension of numbers and for software system design.

### Cognitive application: mental arithmetic and structural apprehension of integers

On a cognitive and pedagogical level, $\mathcal{S}_{\mu}$ decouples the **quantitative magnitude** of an integer—often intimidating in its base-$10$ positional representation, which conceals internal organization behind a string of digits—from its **multiplicative complexity**, directly measured by the finite signature $\text{Roots}(N)$. This reading generalizes the elementary intuition of **parity** across the entire network: distinguishing an *even* number from an *odd* number already amounts to testing the presence or absence of the root $2$ in $\text{Roots}(N)$, enabling one to instantaneously anticipate divisibility by $2$ or the stability of a product without performing a full calculation. By extending this reflex to all irreducible sources, the decomposition via primitive reference frame $R = \prod_{p \in \text{Roots}(n)} p$ and residue ($n = s \cdot R^k$) provides immediate cognitive anchors for mental arithmetic: recognizing that a large number like $1024$ belongs to the singleton class $\{2\}$, or that $72$ ($2 \cdot 6^2$) and $108$ ($3 \cdot 6^2$) share the same reference frame $R = 6$ within the class $\{2, 3\}$, renders their ratios, simplifications, and common multiples directly legible without resorting to sequential divisions.

### Computational scope: static typing, declarative programming, and structural memory

In theoretical computer science and software engineering, transitioning from procedural arithmetic to the relational grammar of $\mathcal{S}_{\mu}$ opens three complementary avenues of application:

* **Declarative programming and constraint solving:** Unlike imperative algorithms that step through integers over time and destroy intermediate information (such as the Sieve of Eratosthenes), the binary predicate $\text{StrictMultiples}(N, x)$ defines a static relational database founded solely on multiplication, without division or the modulo operator. In a logic inference engine (such as Datalog or Prolog) or a constraint solver, rule propagation over this bipartite graph allows pruning the search space and verifying arithmetic properties—such as primality via the absence of incoming arcs ($\text{Roots}(N) = \emptyset$)—through simple relational pattern matching.

* **Static type systems and compile-time verification:** The mapping $\text{Roots} : \mathbb{N}_{\ge 2} \to \mathcal{P}_{\text{finite}}(\mathbb{N}_{\ge 2})$ acts as an abstraction functor associating each integer with a finitely representable **multiplicative type**. Since each equivalence class ($A \sim B \iff \text{Roots}(A) = \text{Roots}(B)$) constitutes an invariant closed under multiplication ($\text{Roots}(A \cdot B) = \text{Roots}(A)$ for composites in the same class), a static analyzer can infer and guarantee multiplicative stability properties at the type level, without evaluating or factoring numerical values at runtime.

* **Data structures and generative memory in symbolic computation:** Where binary or decimal encoding compresses a product into an opaque scalar—forcing one to pay the algorithmic cost of factorization to recover its constituents—representing an integer by the pair $(\text{Roots}(N), \text{residue})$ preserves its **structural memory**. In a symbolic or incremental computation engine, this structure facilitates direct algebraic operations (family invariance tests, extraction of the reference frame $R$, detection of common factors between composites via finite set intersection) without falling back on costly arbitrary-precision arithmetic.

## 6. From $\mathcal{S}_\mu$ Theory to Software Architecture: Morphological Arithmetic Without Euclidean Division

### 1. Functional Scope: What the Application Does

The application presented in this paper is an **exact rational arithmetic engine** grounded in $\mathcal{S}_\mu$ theory and implemented in Java using the **Clprolf** architecture. It manipulates strictly positive integers ($\mathbb{N}^*$) and reduced fractions starting from raw integer inputs, without ever invoking Euclidean division operators (`/` and `%`) or evaluating large intermediate products.

Specifically, the system provides four core capabilities:

1. **Generative Anchoring of Raw Integers (`SmuNetworkStore`):** Starting from plain integers (`long`), the network identifies through multiplicative propagation each number's first generative root $r_1$ and first co-factor $c_1$, crystallizing its decomposition into **nested canonical strata** (`SmuNumber`).
2. **Morphological Fraction Simplification (`simplify`):** Whether supplied with two raw integers or an already structured fraction (`SmuFraction`), the application reduces the fraction to lowest terms by intersecting the root sets of its strata and performing orthogonal splits—cancelling entire multi-factor blocks in a single step.
3. **Overflow-Free Rational Composition (`multiply`):** Multiplication is carried out purely by juxtaposing and re-nesting strata lists, without computing intermediate numerical products for numerators or denominators. 
4. **Step-by-Step Structural Tracing (`traceMode`):** The application can emit a trace of every internal transformation (strata splits, cancelled common roots, residual exponents, and re-canonicalization), making the morphological mechanics visible in place of traditional arithmetic evaluation.

The goal of this implementation is not to compete on raw clock speed with hardware-wired processor arithmetic, but to demonstrate how the **intrinsic structural typing** of numbers in $\mathcal{S}_\mu$ maps directly onto a statically typed language to yield an exact, expressive, division-free arithmetic.

### 2. Architectural Structuring with Clprolf

The Java implementation relies on **Clprolf** (*Clear PROgramming Language and Framework*), a lightweight architectural Embedded DSL (EDSL) acting as a middle layer between standard Object-Oriented Programming and macro-architectures. Clprolf extends the host language with declarative annotations statically checked via ArchUnit while keeping the resulting codebase 100% pure Java.

---

### 3. Software Architecture and Structural Translation of the $\mathcal{S}_\mu$ Model

The reference implementation of the $\mathcal{S}_\mu$ engine is not an optimization of classical arithmetic, but a direct translation of the theory's structural invariants into data structures and combinatorial operations. By replacing the manipulation of opaque numerical magnitudes with a mechanics of generative forms, the architecture completely eliminates Euclidean division operators (`/` and `%`) as well as intermediate product evaluations.

#### 1. Recursive Genesis via First Root and First Co-Factor

Theoretically, every composite integer $n \in \mathbb{N}^*$ emerges through multiplicative propagation from its first generative root $r_1$—proven identical to its smallest prime divisor—and its first co-factor $c_1$ (strictly less than $n$), already reached earlier in the generative process.

Within the storage component (`SmuNetworkStore`), this theorem yields a dual memory and computational advantage:

- **Minimal indexing via the pair $(r_1, c_1)$:** The network does not store explicit factor arrays for each integer. Every composite node is fully determined by referencing its first root $r_1$ and its immediate co-factor $c_1$.
- **$O(1)$ structural inheritance:** Because the canonical form of $c_1$ is already crystallized in the network, the decomposition of $n$ is obtained instantaneously by inheriting the structure of $c_1$ and inserting one occurrence of $r_1$, without trial division or factorization loops.

#### 2. Nested Canonical Strata as an In-Memory Representation

$\mathcal{S}_\mu$ theory characterizes every integer by a unique sequence of square-free references $R_1, R_2, \dots, R_m$ strictly nested ($R_{i+1} \subset R_i$), each paired with an exponent level $k_i$, followed by a non-composite final surplus $s$ ($1$ or prime). To handle all integers (including prime numbers and the multiplicative identity $1$) under a uniform data structure, the implementation adopts the representation convention noted in Section 4: an eventual prime final surplus $s = p$ is encoded as a unit-exponent stratum $p^1$ ($R_{m+1} = p$, $k_{m+1} = 1$), while the identity $1$ corresponds to an empty list of strata.


Unlike classical prime factorization, which atomizes an integer into independent `(prime, exponent)` pairs, the `SmuNumber` entity models each stratum as a **two-dimensional geometric block** (width: the root set $R_i$; height: the exponent $k_i$):
* **Compression by structural richness:** The memory footprint of an integer depends solely on the number of *distinct exponents* rather than the total count of prime factors. A product such as $(2 \cdot 3 \cdot 5)^{10}$ occupies a single stratum ($30^{10}$).
* **Canonical invariant enforced by construction:** Strict nesting is maintained internally upon every assembly (`canonicalize`), preventing degenerate or fragmented representations from ever entering the engine.

#### 3. Multiplication by Juxtaposition and Simplification by Orthogonal Splitting

Once integers enter the network as canonical strata, rational operations in `SmuEngineImpl` become purely morphological:

| $\mathcal{S}_\mu$ Theoretical Result | Software Translation | Algorithmic Gain |
| --- | --- | --- |
| **Generative propagation** ($n = r_1 \cdot c_1$) | $(r_1, c_1)$ chaining in `SmuNetworkStore` | Complete elimination of `/` and `%` operators; minimal memory footprint |
| **Canonical nesting** ($R_{i+1} \subset R_i$) | `Stratum` object binding roots of equal multiplicity | Complexity bounded by stratum count rather than prime factor count |
| **Associativity of strata** | Multiplication via list concatenation and re-condensation | Zero intermediate product evaluation; immunity to integer overflow |
| **Orthogonality of bases** | Simplification via set intersection (`retainAll`) and splitting (`splitStratum`) | Single-pass cancellation of multi-factor blocks $(r_a \cdots r_b)^k$ |

When multiplying two fractions, the engine merely juxtaposes the strata lists of their numerators and denominators before re-nesting them. During simplification, intersecting root sets (`commonRoots`) and computing the shared height $k_{\text{cancelled}} = \min(e_{\text{num}}, e_{\text{den}})$ removes an entire multi-factor block in a single step, leaving only orthogonal residuals (spared roots and excess exponents).

### 4. Algorithmic Illustration: Morphological Reduction in `SmuEngineImpl`

The excerpt below illustrates the direct Java translation of orthogonal strata splitting. No numerical magnitude is ever evaluated: the engine solely intersects the root sets of numerator and denominator strata until no common factor remains, then restores canonical nesting via `canonicalize`.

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

### 5. Network Bound and Generative Magnitude: Handling Very Large Integers

In practical applications of exact computation—such as symbolic algebra, combinatorics, or probability—very large integers rarely arise in raw form, but are instead built through products, powers, or factorials of small elementary factors. Consequently, the network's upper bound (`max`) restricts only the size of these basic building blocks rather than the scale of the numbers manipulated by the engine. Like any numeral system, $\mathcal{S}_\mu$ provides full access to numerical magnitude, but replaces the *additive generation* of positional representations with *multiplicative generation*. Whereas a classical binary encoding (such as `BigInteger`) generates a number as a sum of powers of an external base—requiring every rank to be materialized in memory ($\log_2 N$)—an `SmuNumber` generates that exact same magnitude as a product of its own intrinsic square-free bases ($R_j^{k_j}$), with a memory footprint depending solely on the number of *distinct exponents*.

Even prior to any rational operation, the **direct multiplication of two `SmuNumber` instances** illustrates this scaling advantage:

* **Freedom from scalar overflow:** Two integers drawn from the network can be multiplied in chains far beyond `Long.MAX_VALUE` without ever overflowing, as long as `value()` is not invoked.
* **Complexity independent of numerical magnitude:** Multiplying two integers reduces to merging their root sets and summing their exponents, without ever performing bit-by-bit multiplication across thousands of digits. An astronomical quantity such as $(2 \cdot 3 \cdot 5)^{10\,000}$ thus collapses into a single stratum of a few dozen bytes.
* **Immediate preservation of structure:** Unlike a positional product that erases all trace of its divisors, the product of two `SmuNumber` instances immediately yields an integer already organized into nested canonical strata—making its square-free base, surplus, and exact $k$-th roots readable at once, before chaining any subsequent fraction simplifications without allocating intermediate buffers.

---

### 6. Division as the Dual of Simplification

Within this architecture, division requires no dedicated algorithm: it is identical to fraction simplification. Dividing two integers $A$ and $B$ amounts to forming the ratio $A / B$ and applying the `simplify` operator via orthogonal stratum splitting. Whenever $B$ divides $A$ evenly, all strata in the denominator are absorbed—leaving an empty denominator equal to the multiplicative identity $1$—and the numerator immediately yields the structured integer quotient without Euclidean division. In the general case, the exact same mechanism produces the irreducible fraction without computing a GCD, while dividing two rationals reduces to multiplying the dividend by the inverted divisor fraction. Multiplication and division thus form two strictly symmetric operations: the former merges strata through exponent addition, whereas the latter splits them through exponent subtraction.

---

### 7. Beyond Positional Representation Ceilings: Exact Arithmetic Past the `BigInteger` Limit

In Java, the `BigInteger` class enforces a hard ceiling defined by its internal specification (`MAX_MAG_LENGTH`): it cannot represent any integer requiring more than $2^{31} - 1$ bits (roughly **646 million decimal digits**). Beyond this threshold, the JVM immediately throws an `ArithmeticException: BigInteger would overflow supported range`.

A number as simple as **$30^{1,000,000,000}$** (i.e., $(2 \cdot 3 \cdot 5)^{10^9}$) easily breaks past this barrier:

* **Actual magnitude:** $\log_2(30) \times 10^9 \approx 4.91 \times 10^9\text{ bits}$, or nearly **1.48 billion decimal digits** (more than twice the maximum capacity of `BigInteger`, and roughly 613 MB of raw memory just to store its bits).
* **Representation in $\mathcal{S}_\mu$:** A single stratum `Stratum(30L, 1_000_000_000)`, occupying **12 bytes** in memory (one `long` and one `int`) while remaining instantaneously manipulable by the engine.

### Unit Test Demonstration (`SmuEngineImplTest`)

This test demonstrates both `BigInteger`'s rejection and `SmuEngine`'s ability to multiply and simplify these extraordinary magnitudes with complete exactness:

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

This example clearly illustrates the shift in scale: the quotient $\frac{30^{10^9}}{6^{10^9}} = 5^{10^9}$ operates on two integers of over a billion digits each to yield a result of nearly 700 million digits in a matter of nanoseconds—even though none of the three terms can fit inside a `BigInteger`.

### 8. Canonical Invariance under Exponentiation

Let $N \ge 2$ be an integer expressed in its canonical $\mathcal{S}_\mu$-representation $N = \prod_{i=1}^{m} R_i^{k_i}$, where each base $R_i > 1$ is square-free, the prime supports satisfy strict nesting $R_{i+1} \subset R_i$, and $k_i \ge 1$ for all $i \in \{1, \dots, m\}$. For any integer exponent $e \ge 1$, the canonical $\mathcal{S}_\mu$-representation of $N^e$ is given directly by:


$$N^e = \prod_{i=1}^{m} R_i^{e \cdot k_i}$$


without requiring intermediate prime-exponent transit or re-stratification.

**Proof.**

1. *Algebraic equality:* By commutativity and associativity of multiplication in $\mathbb{N}^*$, $\left(\prod_{i=1}^{m} R_i^{k_i}\right)^e = \prod_{i=1}^{m} \left(R_i^{k_i}\right)^e = \prod_{i=1}^{m} R_i^{e \cdot k_i}$.
2. *Structural base invariance:* Since the sequence of bases $(R_1, \dots, R_m)$ remains unchanged, every $R_i$ stays square-free and the strict nesting chain $R_{i+1} \subset R_i$ is preserved identically.
3. *Exponent positivity:* Because $k_i \ge 1$ and $e \ge 1$, every scaled exponent satisfies $e \cdot k_i \ge 1$.

By uniqueness of the stratified decomposition in $\mathcal{S}_\mu$, $\prod_{i=1}^{m} R_i^{e \cdot k_i}$ is the unique canonical representation of $N^e$. $\blacksquare$

**Computational Corollary (Decoupling Magnitude from Complexity).**
Unlike general multiplication—which merges distinct prime supports and requires re-stratification—exponentiation acts as a vertical homothety on strata in $\mathcal{O}(m)$ time, strictly independent of the magnitude of $e$ and the bit-length of $N^e$. Combined with an $\mathcal{O}(1)$ precomputed base store (`SmuNetworkStore`), this property allows astronomical exponential terms to be instantiated directly and subsequently reduced via exact stratum cancellation (`divide`).

> **Direct Instantiation of Astronomical Magnitudes via `pow()`.**
> From a software engineering standpoint, canonical invariance under exponentiation provides a direct ingestion mechanism for massive integers, bypassing positional materialization and on-the-fly factorization. By coupling the precomputed `SmuNetworkStore` table ($\mathcal{O}(1)$ lookup of the strata of a base $b$) with `SmuEngine.pow(store.get(b), e)` (linear scaling of stratum exponents in $\mathcal{O}(m)$), any magnitude of the form $b^e$ is instantiated directly in canonical form in near-constant time regardless of the size of $e$, and becomes immediately available for exact multiplicative and divisive reduction (`multiply`, `divide`).

---

### 9. Application to Factorials and Combinatorial Ratios

Beyond isolated powers, the $\mathcal{S}_\mu$ representation naturally extends to the exact evaluation of factorials and combinatorial coefficients. A factorial $n! = \prod_{i=2}^{n} i$ is assembled through successive stratified multiplications from the $\mathcal{O}(1)$ precomputed entries of `SmuNetworkStore`, without ever materializing its positional digits. This construction yields immediate structural compression: all prime factors in $(\lfloor n/2 \rfloor, n]$ share an exponent of $1$ and coalesce into a single square-free base stratum $R_1$. Computationally, evaluating a binomial coefficient $\binom{n}{k} = \frac{n!}{k!(n-k)!}$ no longer requires interleaving multiplications and divisions to prevent intermediate overflow: numerator and denominator are instantiated independently in canonical form and reduced in a single pass via exact stratum cancellation (`divide`). Within the reference implementation using signed 64-bit (`long`) base identifiers, this mechanism directly handles magnitudes such as $50!$ (65 decimal digits, far exceeding primitive integer bounds) and resolves $\binom{50}{25} = 126\,410\,606\,437\,752$ exactly.

### 10. Set-Theoretic Duality: GCD and LCM via Strata

In $\mathcal{S}_\mu$, every positive integer is represented as a nested sequence of square-free prime-root sets $S_1 \supseteq S_2 \supseteq \dots \supseteq S_k$, each paired with a multiplicity exponent. This representation turns GCD and LCM into two strictly symmetric, level-by-level set operations:

* **GCD as Set Intersection:** At each stratum slice, the engine retains only prime roots present in both operands ($S_{A, i} \cap S_{B, i}$), isolating their shared multiplicative core.
* **LCM as Set Union (Composition):** At each stratum slice, the engine takes the union of prime roots present in either operand ($S_{A, i} \cup S_{B, i}$). Disjoint roots naturally compose into a single composite stratum, and any adjacent strata sharing identical root sets immediately coalesce by summing their exponents.

**Worked Example on $12$ and $18$:**
* Canonical forms: $12 = (2 \cdot 3)^1 \cdot 2^1$ and $18 = (2 \cdot 3)^1 \cdot 3^1$.
* **$\gcd(12, 18)$:** Level 1 intersection $\{2, 3\} \cap \{2, 3\} = \{2, 3\}$; level 2 intersection $\{2\} \cap \{3\} = \emptyset$. Result: $6^1 = 6$.
* **$\operatorname{lcm}(12, 18)$:** Level 1 union $\{2, 3\} \cup \{2, 3\} = \{2, 3\}$; level 2 union $\{2\} \cup \{3\} = \{2, 3\}$. Both consecutive identical strata merge into $(2 \cdot 3)^2 = 6^2 = 36$, avoiding any intermediate expansion such as $12 \times 18 = 216$.

Algorithmically, both operations run in a single synchronized two-pointer pass over the stratum lists in $O(m_A + m_B)$ time, completely independent of the operands' numerical magnitude (e.g., $\operatorname{lcm}(30^{10^9}, 6^{10^9}) = 30^{10^9}$ in $O(1)$ stratum steps).

### 11. Hybrid Addition and Subtraction via Network Re-Ingestion

A purely multiplicative representation cannot directly evaluate an irreducible sum of two large coprime integers (such as $2^{10^9} + 3^{10^9}$), because addition breaks factor structure and introduces new prime factors absent from both operands and their product. In practical rational arithmetic, however, terms almost always share substantial multiplicative cores.

Rather than abandoning stratified representation whenever addition or subtraction occurs, `SmuEngine` executes a **three-stage hybrid pipeline** that isolates the additive step on the smallest possible coprime residue:

1. **Structural Alignment and Factor Extraction in $\mathcal{S}_\mu$:** To compute $\frac{A}{B} \pm \frac{C}{D}$, the engine finds the common denominator $L = \operatorname{lcm}(B, D)$ via stratum union, aligns the numerators without expanding exponents, and factors out their shared core $G = \gcd(\text{num}_1, \text{num}_2)$ in $O(m)$ time.
2. **Scalar Bridge on Coprime Residues:** Only the reduced, coprime quotients $u = \text{num}_1 / G$ and $v = \text{num}_2 / G$ cross into standard 64-bit scalar arithmetic to compute $u + v$ (or $u - v$, enforcing $u > v$ to stay within $\mathbb{Q}_{>0}$).
3. **Network Re-Ingestion via `SmuNetworkStore`:** As long as the scalar residue $u \pm v$ lies within the precomputed graph boundary (e.g., $\le 1\,500\,000$), `store.get(u ± v)` maps it back into canonical strata in $O(1)$ lookup time; beyond `max` yet still within signed 64-bit range (`long`), it falls back to `decomposeOutOfNetwork`, which factors that residue alone via trial division and rebuilds its canonical form (`SmuNumber.fromPrimeFactorization`). The engine then re-multiplies this stratum block by $G$ and reduces the resulting fraction against $L$.

**Astronomical-Scale Example:**
$$\frac{5 \cdot 35^{10^9}}{12} + \frac{7 \cdot 35^{10^9}}{18} = 35^{10^9} \cdot \left(\frac{3 \cdot 5 + 2 \cdot 7}{6^2}\right) = \frac{35^{10^9} \cdot 29^1}{6^2}$$
The astronomical core $35^{10^9}$ (over one billion decimal digits) is never expanded; scalar addition operates solely on $15 + 14 = 29$, which is immediately re-ingested from the network store.

**Graceful Boundary Degradation:** In the reference implementation, crossing the precomputed table bound `max` is first absorbed by `decomposeOutOfNetwork` for any residue fitting within 64 bits (though trial division becomes expensive for very large primes near `Long.MAX_VALUE`). However, as soon as the reduced residues $u$, $v$, or their sum/difference exceed signed 64-bit capacity (`Long.MAX_VALUE`, as in $2^{10^9} + 3^{10^9}$, where $G = 1$ leaves both powers unreduced), the scalar bridge fails cleanly with an `ArithmeticException` before any massive computation occurs, marking the boundary where execution can hand off to classical positional or symbolic representations.

### 12. Mixed Numbers and Distributive Multiplication (`SmuMixedEngine`)

Outside the division-free core, the reference software provides an optional convenience layer (`SmuMixedNumber` / `SmuMixedEngine`) that separates a strictly positive rational number into an integer part (`SmuNumber`) and a reduced proper fractional part (`SmuFraction` $< 1$), either of which may be absent (`null`), though never both, preserving the exclusion of $0$ from `SmuNumber`. While *converting* an arbitrary improper fraction reintroduces Euclidean division within the 64-bit scalar bridge (and therefore shares the boundary of the previous section's additive bridge), keeping both parts distinct **delays residue inflation** during multiplication via distributivity:

$$(I_1 + F_1)(I_2 + F_2) = \underbrace{I_1 \cdot I_2}_{\text{100\% }\mathcal{S}_\mu} + \underbrace{(I_1 \cdot F_2 + I_2 \cdot F_1)}_{\text{cross terms}} + \underbrace{F_1 \cdot F_2}_{\text{100\% }\mathcal{S}_\mu,\; <\,1}$$

The blocks $I_1 \cdot I_2$ and $F_1 \cdot F_2$ remain purely multiplicative (with $F_1 \cdot F_2 < 1$ guaranteed proper), the cross terms are summed via `SmuEngine.add` *before* splitting so their shared GCD is preserved, and the final carry into the integer part is strictly bounded to $0$ or $1$.

#### Unit Test Demonstration (`SmuMixedEngineTest`)

On $(1\,000\,000 + \frac{1}{3})(1\,000\,000 + \frac{2}{3})$ with a precomputed table bounded at `1_500_000`, converting back to improper fractions via `toFraction` triggers two additions whose irreducible residues—`3_000_001` (from $3\,000\,000 + 1$) and `1_500_001` (after factoring out $2$ from $3\,000\,000 + 2$)—exceed the table boundary. Distributivity stays entirely within the precomputed network, querying only residues `3` (the cross-term sum, which cancels cleanly to $10^6$) and `1_000_001` (the final recomposition $10^6 \cdot (10^6 + 1)$):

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

### 13. Theoretical Positioning: Between Positional Numeration and Computer Algebra Systems

Theoretically, the $\mathcal{S}_\mu$ model occupies a distinct position at the intersection of two traditionally separate paradigms: positional numeral systems and Computer Algebra Systems (CAS). On the one hand, classical positional notations guarantee **canonical uniqueness** for every integer, yet rely on *additive* generation from an external radix that obscures multiplicative structure and requires explicit digit materialization. On the other hand, computer algebra systems preserve **multiplicative legibility** by manipulating unevaluated symbolic expressions, but sacrifice canonicity: a single integer admits infinitely many distinct syntax trees (such as $18$, $2 \cdot 9$, or $2 \cdot 3^2$), whose equivalence depends on heuristic rewriting rules operating atop an underlying binary storage. The $\mathcal{S}_\mu$ framework bridges both paradigms by establishing a **canonical numeral representation system with multiplicative generation**: every integer $N \ge 2$ possesses a unique stratified representation $\prod_{i=1}^{m} R_i^{k_i}$ ($R_{i+1} \subset R_i$), enabling deterministic, exact multiplicative arithmetic directly on the number's intrinsic anatomy without symbolic heuristics or memory blowup.

### 14. Synthesis of the Software Contribution

By replacing reflexive divisibility with a relational grammar grounded in strict root extraction, the $\mathcal{S}_\mu$ model shifts the perspective on natural numbers: prime factorization no longer serves as the ultimate canonical form, but rather as a transient state toward a stratified anatomy ($n = s \cdot R^k$) organized into strictly nested square-free bases ($R_{i+1} \subset R_i$).

This architecture yields a genuine numerical representation format that illuminates the fundamental complementarity between two modes of magnitude generation. Classical positional systems generate numbers *additively* from an external base: they make irreducible addition and direct order-of-magnitude comparison immediate, at the cost of complete opacity regarding divisors and a memory footprint proportional to digit count. Conversely, the stratified format of $\mathcal{S}_\mu$ generates magnitude *multiplicatively* from the number's intrinsic landmarks: while it delegates the addition of coprime residues to a network-bounded scalar bridge, it excels wherever multiplicative structure dominates, enabling overflow-free integer multiplication while immediately preserving stratified anatomy, exact $k$-th roots, and the compactness of high powers.

The reference implementation `SmuEngine` demonstrates that these principles translate directly into operational software mechanics, capable of assembling large integer products (`SmuNumber`), extracting their GCD and LCM via straightforward set intersection or union across strata, and operating on rationals in a white-box manner—including pre-factored additions and subtractions—without resorting to Euclidean division. Without claiming to replace positional arithmetic in everyday tasks, this representation provides a tangible computational advantage whenever large multiplicative structures are manipulated—such as in combinatorics, exact computer algebra, or chains of probabilistic ratios—by avoiding both the materialization of giant intermediate integers and costly multi-thousand-digit GCD computations.

---

## 7. Timelessness, Structural Memory, and Conclusion

### Static declarative approach versus sequential constructions

Peano arithmetic relies on a purely **functional** and generative approach: the successor function $S(n) = n + 1$ (just like addition and multiplication defined recursively as functions) generates the sequence of integers without retaining any memory of their multiplicative composition. Likewise, the Sieve of Eratosthenes operates via memoryless sequential elimination: as soon as a composite number like $6$ is crossed out by $2$, it is discarded and ignored during the pass of $3$, erasing the trace of its other factors. It is precisely because composites are discarded during sifting that a second process—prime factorization via successive divisions—subsequently becomes necessary to recover their factors *a posteriori*.

Conversely, $\mathcal{S}_{\mu}$ views the multiplicative network in its completed and timeless state, without sequential execution or division. Each root projects the entirety of its strict multiples by conservative accumulation into the set $\text{StrictMultiples}$, without erasing existing markings: the number $6$ simultaneously retains both of its roots in the finite image $\text{Roots}(6) = \{2, 3\}$. Both properties thus emerge from a single relational framework: the **gaps** ($\text{Roots}(N) = \emptyset$, integers produced by no multiplication) characterize prime numbers, while **non-empty finite images** ($\text{Roots}(N) = \{d_1, \dots, d_n\}$) directly fix the canonical root decomposition of each composite integer.

### Conclusion

In $\mathcal{S}_{\mu}$, the multiplicative network is strictly flat: each root $x$ directly projects the infinite set of its multiples $x \cdot y$ (via its co-factors $y \in \mathbb{N}_{\ge 2}$) onto the additive fabric, while the dual function $\text{Roots}$ associates in return each given integer $N$ with a unique finite set of roots. What makes the distribution of prime numbers appear irregular is not a stacking of layers, but simply the superposition of these regular multiplicative markings onto the additive progression ($+1$).

By detaching multiplication from its purely computational scope to bring out its relational architecture over $\mathbb{N}_{\ge 2}$, $\mathcal{S}_{\mu}$ directly formalizes the grammar of the multiplicative network. The function $\text{Roots} : \mathbb{N}_{\ge 2} \to \mathcal{P}_{\text{finite}}(\mathbb{N}_{\ge 2})$ associates every integer with a finite and exact object: the empty set when $N$ is prime (being produced by no multiplication in $\mathbb{N}_{\ge 2}$), and the complete set of its distinct roots when $N$ is composite. Repeatedly extracting the complete reference of these roots across successive composite surpluses leads to the **Multiplicative Stratification Theorem**, endowing every integer with a unique canonical representation in nested strata $N = R_1^{k_1} \cdots R_m^{k_m} \cdot s$ (naturally terminating at a surplus $s$ equal to $1$ or prime).

This mathematical and logical foundation thus finds its natural fulfillment in logic in computer science and arithmetic data representation: by embodying these invariants as canonical in-memory strata (`SmuEngine`), $\mathcal{S}_{\mu}$ replaces the opacity of positional encodings with a multiplicatively generated canonical number format, supporting exact, division-free rational arithmetic beyond the representational ceilings of fixed-radix integers.

---

## Code Availability

The complete Java source code and JUnit 5 test suite of **SmuEngine** are publicly available on GitHub:  
[charleskoffler/math_s_mu — SmuEngine](https://github.com/charleskoffler/math_s_mu/tree/main/sources/java/SmuEngine)

## Bibliographical References

* **Cousot, P., & Cousot, R. (1977).** Abstract interpretation: a unified lattice model for static analysis of programs by construction or approximation of fixpoints. *Proceedings of the 4th ACM SIGACT-SIGPLAN Symposium on Principles of Programming Languages (POPL)*, 238–252.
* **Euclid (~300 BCE).** *Elements*, Books VII–IX (Arithmetic and theory of prime numbers).
* **Hardy, G. H., & Wright, E. M. (2008).** *An Introduction to the Theory of Numbers* (6th ed.). Oxford University Press.
* **Skolem, T. (1930).** Über einige Satzfunktionen in der Arithmetik. *Skrifter utgitt av Det Norske Videnskaps-Akademi i Oslo, I. Matematisk-Naturvidenskapelig Klasse*, 7, 1–28.
* **Koffler, S.** *Axiomatic Formalization of an Object-Oriented Software Topology and Static Domain Verification: The Clprolf Model*. Zenodo Preprint, [https://doi.org/10.5281/zenodo.24652696](https://doi.org/10.5281/zenodo.24652696).
* **Koffler, S. (2026).** *SmuEngine: Java Reference Implementation of the $S_\mu$ Stratified Arithmetic Model* [Computer software]. GitHub. <https://github.com/charleskoffler/math_s_mu/tree/main/sources/java/SmuEngine>