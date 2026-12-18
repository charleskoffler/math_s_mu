
<!-- Math S_mu README v1.1 20261210 -->
# SmuEngine

**Exact, division-free rational arithmetic in Java powered by nested prime-root strata.**

`SmuEngine` is a Java arithmetic engine that manipulates large integers and exact fractions without ever using Euclidean division (`/` or `%`), evaluating huge intermediate products, or running multi-thousand-digit GCD algorithms.

Instead of storing numbers as positional base-2 digits like `BigInteger`, it represents integers by their **intrinsic multiplicative anatomy**—a canonical sequence of strictly nested, square-free bases ($R_1^{k_1} \cdot R_2^{k_2} \cdots R_m^{k_m}$ with $R_{i+1} \subset R_i$).

---

## Why SmuEngine?

- **Zero Euclidean division:** No `/` or `%` operators anywhere in the engine—even when building the number network, computing GCD/LCM, or simplifying fractions.
- **Immunity to intermediate overflow:** Multiplying integers merges root sets and sums exponents in $O(m)$, without evaluating intermediate scalar products.
- **Beyond `BigInteger` limits:** Java's `BigInteger` crashes past $2^{31} - 1$ bits (~646 million decimal digits). In `SmuEngine`, a number like $30^{1,000,000,000}$ (~1.48 billion digits, ~613 MB in raw bits) occupies **12 bytes** (`Stratum(30L, 1_000_000_000)`).
- **Hybrid rational addition & subtraction:** Extracts shared multiplicative cores structurally via stratified GCD/LCM so scalar arithmetic only touches small coprime residues.
- **White-box simplification (`traceMode`):** Watch fractions reduce step by step through orthogonal set intersections rather than opaque numerical divisions.

---

## How It Works (In 30 Seconds)

1. **Generative Network (`SmuNetworkStore`):** Precomputes elementary building blocks up to a chosen bound using pure multiplicative propagation (`n = r1 * c1`), indexing each composite by its first prime root $r_1$ and first co-factor $c_1$.
2. **Stratified Numbers (`SmuNumber`):** Groups prime roots sharing the same exponent into square-free strata (e.g., $90\,000 = 30^2 \cdot 10^2$). Memory depends on the number of *distinct exponents*, not the magnitude of the number.
3. **Morphological Operations (`SmuEngine`):**
   - `multiply`: Concatenates strata lists and re-nests them canonically.
   - `simplify` / `divide`: Intersects root sets (`retainAll`) between numerator and denominator strata and splits out common blocks (`splitStratum`) in a single pass.
   - `pow`: Scales stratum exponents in $O(m)$ time, completely independent of exponent size.
   - `gcd` / `lcm`: Computes greatest common divisor and least common multiple via slice-by-slice set intersection and union across strata in $O(m_A + m_B)$.
   - `add` / `subtract`: Aligns denominators via stratified `lcm`, factors out the shared numerator core $G = \gcd(\text{num}_1, \text{num}_2)$, evaluates only the coprime residues $u \pm v$ in 64-bit scalar arithmetic, and re-ingests the result via `SmuNetworkStore`.

---

## Quick Examples

### 1. Arithmetic Past the `BigInteger` Ceiling

Computing $\frac{30^{10^9}}{6^{10^9}} = 5^{10^9}$ involves two integers of ~1.48 billion digits each and a result of ~700 million digits—none of which can fit in a `BigInteger`:

```java
SmuNetworkStore store = new SmuNetworkStoreImpl(100);
SmuEngine engine = new SmuEngineImpl();
int oneBillion = 1_000_000_000;

// BigInteger throws ArithmeticException (exceeds 2^31 - 1 bit limit)
// BigInteger.valueOf(30).pow(oneBillion);

// Instant O(m) instantiation and exact reduction in SmuEngine
SmuNumber n30Pow = engine.pow(store.get(30), oneBillion);
SmuNumber n6Pow  = engine.pow(store.get(6), oneBillion);

SmuNumber product    = engine.multiply(n30Pow, n6Pow); // 30^1000000000 · 6^1000000000
SmuFraction quotient = engine.divide(n30Pow, n6Pow);   // 5^1000000000 (isInteger() == true)

```

### 2. Factorials & Combinatorics Without Interleaved Division

Because numerator and denominator never overflow in stratified form, binomial coefficients like $\binom{50}{25}$ can be assembled directly from `SmuNetworkStore` and cancelled in one pass:

```java
// Assemble 50! (~65 decimal digits) and 25! via stratified multiplication,
// then reduce 50! / (25! * 25!) via exact stratum cancellation -> 126_410_606_437_752

```

### 3. Hybrid Fraction Addition at Astronomical Scale

When adding or subtracting fractions sharing large multiplicative cores, the massive factor is extracted via stratified `gcd` and never expanded:

```text
(5 · 35^1_000_000_000) / 12  +  (7 · 35^1_000_000_000) / 18
  = 35^1_000_000_000 · ((3 · 5 + 2 · 7) / 6^2)
  = (35^1_000_000_000 · 29^1) / 6^2

```

Only the coprime scalar residues ($15 + 14 = 29$) cross into standard integer addition before being re-ingested from `SmuNetworkStore`.

### 4. White-Box Morphological Trace (`traceMode`)

Enabling `traceMode` prints each orthogonal split performed during fraction reduction:

```text
[S_mu Trace] Start : (30^2 · 10^2) / (6^2)
[S_mu Trace] Step 1 : 30^2 vs 6^2 | common=[2, 3] (k=2) -> residues num=[5^2], den=Ø
             State  : (5^2 · 10^2) / ()
[S_mu Trace] Canonical (1 split(s)) : (10^2 · 5^2) / 1

```

---

## Scope & Boundaries

`SmuEngine` is designed for **exact symbolic, combinatorial, and multiplicative rational computation**, not for replacing hardware ALUs on small integers or cryptographic prime generation. When an irreducible additive residue $u \pm v$ between coprime terms (such as $2^{10^9} + 3^{10^9}$) exceeds the precomputed `SmuNetworkStore` bound, the engine detects the boundary condition immediately and delegates cleanly to classical positional or symbolic fallbacks.

---

## Project Structure & Architecture

* **Language:** Java (64-bit `long` root identifiers)
* **Architecture:** Structured with **Clprolf** (*Clear PROgramming Language and Framework*), a lightweight architectural EDSL statically verified via ArchUnit while remaining 100% pure Java.
* **Tests:** Full JUnit 5 test suite (`SmuEngineImplTest`) covering canonical nesting, morphological simplification, stratified GCD/LCM, hybrid addition/subtraction, combinatorics, and `BigInteger`-overflow regimes.

---

## Theoretical Background

`SmuEngine` is the reference software implementation of the formal system $\mathcal{S}_\mu$, which defines prime numbers negatively through multiplicative irreducibility over $\mathbb{N}_{\ge 2}$ and models integers via canonical root strata:

* **Formal System Paper:** Sabri Koffler, *The Formal System $\mathcal{S}_\mu$ of the Multiplicative Network: Defining Prime Numbers through Multiplicative Irreducibility* (2026), Zenodo Preprint, [https://zenodo.org/records/25341172](https://zenodo.org/records/25341172).
* **Clprolf Architecture:** Sabri Koffler, *Axiomatic Formalization of an Object-Oriented Software Topology and Static Domain Verification: The Clprolf Model*, Zenodo Preprint, [https://doi.org/10.5281/zenodo.24652696](https://doi.org/10.5281/zenodo.24652696).
