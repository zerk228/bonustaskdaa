# Rabin–Karp String Matching Algorithm

## 1. Overview
The Rabin–Karp algorithm solves the substring search problem by comparing **hash values** instead of full strings.  
A rolling hash is used to update the hash of each text window in **O(1)** time.

Goal: efficiently find all occurrences of a pattern inside a large text (documents, logs, DNA sequences).

---

## 2. Algorithm Idea
Given:
- `text` of length `n`
- `pattern` of length `m`

Steps:
1. Compute the hash of the pattern.
2. Compute the hash of the first window `text[0..m-1]`.
3. Slide the window across the text:
    - update the hash in O(1);
    - if hash matches → verify characters to avoid collisions.

---

## 3. Rolling Hash (Polynomial Hash)

For a string `S[0..m-1]`: H = (S[0] * p^(m-1) + S[1] * p^(m-2) + ... + S[m-1]) mod M

When the window moves: H_new = ((H_old - S[i] * p^(m-1)) * p + S[i+m]) mod M

Where:
- `p` = base (common values: 31 or 53)
- `M` = large prime (e.g., 1 000 000 009)

---

## 4. Time Complexity

| Case           | Complexity   |
|----------------|--------------|
| Average case   | **O(n + m)** |
| Worst case     | **O(n * m)** |
| Space usage    | O(1) extra   |

Worst-case happens only if many collisions occur (rare with good parameters).

---

## 5. Example

**Text:** `"abracadabra"`  
**Pattern:** `"abra"`

| Window | Hash Match | Result |
|--------|------------|--------|
| abra   | yes        | match  |
| brac   | no         | –      |
| raca   | no         | –      |
| acad   | no         | –      |
| cada   | no         | –      |
| adab   | no         | –      |
| dabr   | no         | –      |
| abra   | yes        | match  |

**Output:**  Matches at indices: 0, 7

---

## 6. Strengths
- Fast for large texts.
- Rolling hash enables O(1) window shift.
- Can search for **multiple patterns** at once.
- Works well in streaming data.

## 7. Weaknesses
- Possible hash collisions → extra verification.
- Sensitive to bad choice of `p` and `M`.
- Not optimal for very short strings.

---

## 8. Summary
Rabin–Karp is a hashing-based pattern matching algorithm with nearly linear performance.  
It is especially effective in large texts, log scanning, and multi-pattern search scenarios.

