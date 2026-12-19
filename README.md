# SmuEngine

**Exact, division-free rational arithmetic in Java powered by nested prime-root strata.**

`SmuEngine` is a Java arithmetic engine that manipulates large positive integers ($\mathbb{N}^*$) and exact positive rationals ($\mathbb{Q}_{>0}$) without using Euclidean division (`/` or `%`) in its core, evaluating huge intermediate products, or running multi-thousand-digit GCD algorithms.

Instead of storing numbers as positional base-2 digits like `BigInteger`, it represents integers by their **intrinsic multiplicative anatomy**—a canonical sequence of strictly nested, square-free bases ($R_1^{k_1} \cdot R_2^{k_2} \cdots R_m^{k_m}$ with $R_{i+1} \subset R_i$; $1$ is the empty list, and prime factors with exponent $1$ are encoded as unit strata $p^1$).

---

## Why SmuEngine?

- **Division-free core:** No `/` or `%` operators anywhere in the generative network, multiplication, `pow`, `gcd`/`lcm`, or fraction simplification.
- **Immunity to intermediate overflow:** Multiplying integers merges root sets and sums exponents without evaluating intermediate scalar products.
- **Beyond `BigInteger` limits:** Java's `BigInteger` fails past $2^{31} - 1$ bits (~646 million decimal digits). In `SmuEngine`, a number like $30^{1,000,000,000}$ (~1.48 billion digits, ~613 MB in raw bits) occupies **12 bytes** of data (`Stratum(30L, 1_000_000_000)`: one `long` and one `int`).
- **Hybrid rational addition & subtraction:** Extracts shared multiplicative cores structurally via stratified GCD/LCM so scalar arithmetic only touches small coprime residues.
- **Optional mixed-number layer (`SmuMixedEngine`):** Separates integer and proper fractional parts to keep residue growth contained during multiplication via distributivity.
- **White-box simplification (`traceMode`):** Inspect every orthogonal set intersection and stratum split step by step instead of opaque numerical divisions.

---

## How It Works (In 30 Seconds)

1. **Generative Network (`SmuNetworkStore`):** Precomputes elementary building blocks up to a configurable bound `max` via pure multiplicative propagation (`n = r1 * c1`), indexing each composite by its first prime root $r_1$ and first co-factor $c_1$ for $O(1)$ lookup.
2. **Stratified Numbers (`SmuNumber`):** Groups prime roots sharing the same exponent into square-free strata (e.g., $90\,000 = 30^2 \cdot 10^2$). Memory depends on the number of *distinct exponents*, not the magnitude of the number.
3. **Morphological Operations (`SmuEngine` & `SmuMixedEngine`):**

| Operation | Mechanism | Complexity / Scope |
| --- | --- | --- |
| `multiply` | Concatenates strata lists and re-nests them canonically | Magnitude-independent; zero intermediate overflow |
| `simplify` / `divide` | Intersects root sets (`retainAll`) and splits common blocks (`splitStratum`) | Single-pass block cancellation; no Euclidean division |
| `pow` | Scales stratum exponents linearly | $O(m)$, independent of exponent size |
| `gcd` / `lcm` | Slice-by-slice set intersection / union across strata | $O(m_A + m_B)$, independent of magnitude |
| `add` / `subtract` | Aligns via `lcm`, factors out $G = \gcd(\text{num}_1, \text{num}_2)$, evaluates $u \pm v$ in 64-bit `long` ($u > v$ for subtraction), and re-ingests the residue | $O(1)$ lookup while $\le \text{max}$; `decomposeOutOfNetwork` fallback up to `Long.MAX_VALUE` |
| `SmuMixedEngine.multiply` | Distributive expansion $(I_1+F_1)(I_2+F_2)$ keeping $I_1 I_2$ and $F_1 F_2$ purely multiplicative | Delays residue inflation; cross terms share `gcd` before splitting |

---

## Quick Examples

### 1. Arithmetic Past the `BigInteger` Ceiling

Computing $\frac{30^{10^9}}{6^{10^9}} = 5^{10^9}$ involves two integers of ~1.48 billion digits each and a result of ~700 million digits—none of which can fit in a `BigInteger`:

```java
SmuNetworkStore store = new SmuNetworkStoreImpl(100);
SmuEngine engine = new SmuEngineImpl(new SmuEngineWorkerImpl(store), false);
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

```text
50! (~65 decimal digits) / (25! · 25!)
  -> primes in (25, 50] coalesce into a single square-free base stratum R_1
  -> exact stratum cancellation yields 126_410_606_437_752
```

### 3. Hybrid Fraction Addition at Astronomical Scale

When adding or subtracting fractions sharing large multiplicative cores, the massive factor is extracted via stratified `gcd` and never expanded:

```text
(5 · 35^1_000_000_000) / 12  +  (7 · 35^1_000_000_000) / 18
  = 35^1_000_000_000 · ((3 · 5 + 2 · 7) / 6^2)
  = (35^1_000_000_000 · 29^1) / 6^2
```

Only the coprime scalar residues ($15 + 14 = 29$) cross into standard 64-bit integer addition before being re-ingested from `SmuNetworkStore`.

### 4. Mixed Numbers & Distributive Multiplication (`SmuMixedEngine`)

On $(1\,000\,000 + \frac{1}{3})(1\,000\,000 + \frac{2}{3})$ with a table bounded at `1_500_000`, converting to improper fractions produces residues `3_000_001` and `1_500_001` (both past `max`). Multiplying distributively keeps all lookups inside the precomputed network (querying only `3` and `1_000_001`), with the final carry into the integer part bounded to `0` or `1`:

```java
SmuNetworkStore store = new SmuNetworkStoreImpl(1_500_000);
SmuEngine engine = new SmuEngineImpl(new SmuEngineWorkerImpl(store), false);
SmuMixedEngine mixedEngine = new SmuMixedEngineImpl(engine, store);

SmuMixedNumber x = new SmuMixedNumber(store.get(1_000_000), store.fraction(1, 3));
SmuMixedNumber y = new SmuMixedNumber(store.get(1_000_000), store.fraction(2, 3));

SmuMixedNumber result = mixedEngine.multiply(x, y); // 1_000_001_000_000 + 2/9
```

### 5. White-Box Morphological Trace (`traceMode`)

Enabling `traceMode` prints each orthogonal split performed during fraction reduction:

```text
[S_mu Trace] Start : (30^2 · 10^2) / (6^2)
[S_mu Trace] Step 1 : 30^2 vs 6^2 | common=[2, 3] (k=2) -> residues num=[5^2], den=Ø
             State  : (5^2 · 10^2) / ()
[S_mu Trace] Canonical (1 split(s)) : (10^2 · 5^2) / 1
```

---

## Scope & Boundaries

`SmuEngine` is designed for **exact symbolic, combinatorial, and multiplicative rational computation** over strictly positive numbers ($\mathbb{N}^* / \mathbb{Q}_{>0}$, excluding `0` and negatives), not for replacing hardware ALUs on small integers or cryptographic prime generation.

- **Additive bridge & out-of-network fallback:** In `add` and `subtract`, residues $u \pm v \le \text{max}$ are fetched in $O(1)$ via `store.get(...)`. Beyond `max` yet still within signed 64-bit range (`long`), the engine falls back to `decomposeOutOfNetwork`, factoring only that residue via trial division and rebuilding its canonical form (`SmuNumber.fromPrimeFactorization`)—note that trial division becomes expensive for very large primes near `Long.MAX_VALUE`.
- **Hard 64-bit boundary:** As soon as the reduced coprime residues $u$, $v$, or their sum/difference exceed `Long.MAX_VALUE` (as in $2^{10^9} + 3^{10^9}$, where $G = 1$), the scalar bridge fails cleanly with an `ArithmeticException` before any massive computation occurs, marking the handoff point to classical positional or symbolic representations.
- **Mixed-number conversions:** `SmuMixedNumber` keeps integer and proper fractional parts separate (either may be `null`, never both, preserving the exclusion of `0`). Converting an arbitrary improper fraction reintroduces Euclidean division within the same 64-bit scalar bridge.

---

## Project Structure & Architecture

- **Language:** Java (64-bit `long` root identifiers)
- **Architecture:** Structured with **Clprolf** (*Clear PROgramming Language and Framework*), a lightweight architectural EDSL statically verified via ArchUnit while remaining 100% pure Java.
- **Tests:** JUnit 5 test suites (`SmuEngineImplTest` and `SmuMixedEngineTest`) covering canonical nesting, morphological simplification, stratified GCD/LCM, hybrid addition/subtraction, combinatorics, distributive mixed-number multiplication, and `BigInteger`-overflow regimes.

---

## Theoretical Background

`SmuEngine` is the reference software implementation of the formal system $\mathcal{S}_\mu$, which defines prime numbers negatively through multiplicative irreducibility over $\mathbb{N}_{\ge 2}$ and models integers via canonical root strata:

- **Formal System Paper:** Sabri Koffler, *The Formal System $\mathcal{S}_\mu$ of the Multiplicative Network: Defining Prime Numbers through Multiplicative Irreducibility* (v3.0, 2026), Zenodo Preprint, [https://doi.org/10.5281/zenodo.25428347](https://doi.org/10.5281/zenodo.25428347).
- **Clprolf Architecture:** Sabri Koffler, *Axiomatic Formalization of an Object-Oriented Software Topology and Static Domain Verification: The Clprolf Model*, Zenodo Preprint, [https://doi.org/10.5281/zenodo.24652696](https://doi.org/10.5281/zenodo.24652696).