# Bitwise Operators – Set 1: Mental Models & Java DSA Solutions

> **Topic:** Bit Manipulation | **Language:** Java | **Focus:** Understanding the *Why* Behind Each Bitwise Trick

---

## Part 1: The Thought Process (Why Each Operator Exists)

When solving bit manipulation problems, stop looking at numbers as base-10 integers and start seeing them as rows of 32 independent light switches (`0` = OFF, `1` = ON). Every bitwise operator is a specific tool designed to inspect, force, flip, or erase individual switches without disturbing their neighbors.

| Operator | Mental Role | Core Identity Rule | When to Reach For It |
| :--- | :--- | :--- | :--- |
| **AND (`&`)** | **The Filter / Inspector** | `x & 1 = x` (keep)<br>`x & 0 = 0` (erase) | Checking if a bit is ON/OFF, or clearing specific bits to `0`. |
| **OR (`\|`)** | **The Activator / Setter** | `x \| 1 = 1` (force ON)<br>`x \| 0 = x` (keep) | Turning a specific bit ON regardless of its previous state. |
| **XOR (`^`)** | **The Toggle / Canceller** | `x ^ 1 = ~x` (flip)<br>`x ^ 0 = x` (keep)<br>`x ^ x = 0` (cancel) | Flipping bits, finding differences, or cancelling duplicate pairs. |
| **NOT (`~`)** | **The Inverter** | Flips every bit (`0 -> 1`, `1 -> 0`) | Creating a reverse mask (all `1`s except a single `0`) to clear a bit. |
| **Left Shift (`<<`)** | **The Spotlight Builder** | `1 << i` places a single `1` at index `i` | Building a bitmask that targets only the *i*-th bit position. |
| **`n & (n - 1)`** | **Rightmost-1 Eraser** | `n - 1` flips the lowest `1` to `0` and trailing `0`s to `1` | Checking powers of 2 or counting set bits in $O(k)$ jumps. |

### Why XOR Specifically for Toggling & Cancellation?
* **Why not `&` or `|` for toggling?** `&` can only force a bit down to `0`, and `|` can only force a bit up to `1`. Neither can reverse an unknown state.
* **Why XOR (`^`) works:** XOR acts as a conditional inverter. XORing with `0` leaves any bit untouched (`x ^ 0 = x`), while XORing with `1` flips it (`0 ^ 1 = 1` and `1 ^ 1 = 0`).
* **Self-Cancellation:** Because XOR is associative and commutative, applying the same value twice undoes itself (`a ^ b ^ b = a`), making it ideal for cancelling duplicate pairs and swapping values without extra memory.

---

## Part 2: 10 Java DSA Problems (Thought Process + Solution)

### Question 1: Check Whether a Number is Odd or Even
* **Problem:** Determine if an integer `n` is odd or even using bitwise operators.
* **Thought Process:** In binary, every position except the rightmost one represents a power of 2 ($2, 4, 8, 16\dots$), which are all even. Therefore, whether `n` is odd or even depends *solely* on the Least Significant Bit ($2^0 = 1$). We need a filter that erases all upper bits and isolates the rightmost bit. Since `x & 0 = 0` and `x & 1 = x`, masking with `1` (`0001`) extracts the LSB directly.
* **Dry Run (`n = 5`):** `5` is `0101`. Performing `0101 & 0001` yields `0001` (`1`), confirming it is Odd.

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if ((n & 1) == 1) {
            System.out.println("Odd");
        } else {
            System.out.println("Even");
        }
    }
}
```
* **Output (Input: `5`):** `Odd` | **Complexity:** Time $O(1)$, Space $O(1)$

---

### Question 2: Swap Two Numbers Without Temporary Variable
* **Problem:** Exchange the values of two integers `a` and `b` without allocating a third variable.
* **Thought Process:** To swap without extra memory, we need a reversible combination of `a` and `b` where applying one original value unlocks the other. Addition (`a + b`) risks integer overflow, whereas XOR combines bits safely without carry. By storing `a ^ b` inside `a`, XORing with `b` cancels `b` (`a ^ b ^ b = a`), recovering original `a`. A final XOR cancels original `a`, leaving original `b`.
* **Dry Run (`a = 5, b = 10`):**
  1. `a = 5 ^ 10`
  2. `b = (5 ^ 10) ^ 10 = 5`
  3. `a = (5 ^ 10) ^ 5 = 10`

```java
class Main {
    public static void main(String[] args) {
        int a = 5;
        int b = 10;

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
```
* **Output:** `a = 10`, `b = 5` | **Complexity:** Time $O(1)$, Space $O(1)$

---

### Question 3: Get and Toggle the i-th Bit
* **Problem:** Inspect whether the *i*-th bit (0-indexed from right) is ON or OFF, and flip its state.
* **Thought Process:** First, build a spotlight mask `1 << i` that puts a single `1` at index `i` and `0`s everywhere else.
  * **To Get:** Use `&` as a filter. All other positions become `0`; index `i` survives only if it was `1`, producing a non-zero result.
  * **To Toggle:** Use `^` as a selective flipper. Where the mask has `0`, bits stay unchanged (`x ^ 0 = x`); where the mask has `1` at index `i`, the bit reverses (`x ^ 1 = ~x`).
* **Dry Run (`n = 13 = 1101, i = 2`):** Mask `1 << 2 = 0100`.
  * Get: `1101 & 0100 = 0100` (non-zero $\rightarrow$ ON).
  * Toggle: `1101 ^ 0100 = 1001` (`9`).

```java
class Main {
    public static void main(String[] args) {
        int n = 13;
        int i = 2;

        // Part A: Get the i-th bit
        int result = n & (1 << i);
        if (result != 0) {
            System.out.println("Bit is ON");
        } else {
            System.out.println("Bit is OFF");
        }

        // Part B: Toggle the i-th bit
        n = n ^ (1 << i);
        System.out.println(n);
    }
}
```
* **Output:** `Bit is ON`, then `9` | **Complexity:** Time $O(1)$, Space $O(1)$

---

### Question 4: Set and Clear the i-th Bit
* **Problem:** Force the *i*-th bit ON (`1`) or force it OFF (`0`) regardless of its current value.
* **Thought Process:**
  * **To Set (Force `1`):** We need an operator that turns `0 -> 1` while keeping `1 -> 1`, leaving other bits alone. **OR (`|`)** with mask `1 << i` achieves this because `x | 1 = 1` and `x | 0 = x`.
  * **To Clear (Force `0`):** Only **AND (`&`)** with `0` can force a bit to `0`, while `& 1` preserves other bits. Thus, we invert our spotlight mask using `~(1 << i)` so every position is `1` except index `i`, which is `0`.
* **Dry Run:**
  * Set (`n = 9 = 1001, i = 2`): `1001 | 0100 = 1101` (`13`).
  * Clear (`n = 13 = 1101, i = 2`): Mask `~0100 = 1011`; `1101 & 1011 = 1001` (`9`).

```java
class Main {
    public static void main(String[] args) {
        // Part A: Set the i-th bit
        int nSet = 9;
        int i = 2;
        nSet = nSet | (1 << i);
        System.out.println(nSet);

        // Part B: Clear the i-th bit
        int nClear = 13;
        nClear = nClear & ~(1 << i);
        System.out.println(nClear);
    }
}
```
* **Output:** `13`, then `9` | **Complexity:** Time $O(1)$, Space $O(1)$

---

### Question 5: Check Whether a Number is a Power of 2
* **Problem:** Determine if a given integer `n` is an exact power of 2 (`1, 2, 4, 8, 16...`).
* **Thought Process:** In binary, every positive power of 2 has *exact one* set bit (e.g., `8 = 1000`). When we subtract `1` from `n`, binary borrowing flips that single `1` to `0` and turns all trailing `0`s into `1`s (`7 = 0111`). Because `n` and `n - 1` share zero overlapping `1`s, `n & (n - 1)` must equal `0`. We also guard with `n > 0` because `0` and negative numbers are not powers of 2.
* **Dry Run (`n = 8`):** `8 = 1000`, `7 = 0111`. `1000 & 0111 = 0000` (`0`) and `8 > 0` $\rightarrow$ Power of 2.

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        if (n > 0 && (n & (n - 1)) == 0) {
            System.out.println("Power of 2");
        } else {
            System.out.println("Not a power of 2");
        }
    }
}
```
* **Output (Input: `8`):** `Power of 2` | **Complexity:** Time $O(1)$, Space $O(1)$

---

### Question 6: Convert Uppercase and Lowercase Using ASCII
* **Problem:** Toggle an English alphabet character between uppercase and lowercase using bitwise logic.
* **Thought Process:** Look at ASCII values in binary: `'A' = 65 (01000001)` and `'a' = 97 (01100001)`. Uppercase and lowercase letters are identical in every bit except the 5th bit (value `32 = 00100000`), which is `0` for uppercase and `1` for lowercase. Since toggling case simply means flipping that 5th bit, **XOR with 32** (`ch ^ 32`) converts either case into the other in one instruction.
* **Dry Run (`ch = 'A'`):** `65 ^ 32 = 01000001 ^ 00100000 = 01100001` (`97 = 'a'`).

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char ch = sc.next().charAt(0);

        if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
            ch = (char)(ch ^ 32);
        }

        System.out.println(ch);
    }
}
```
* **Output:** Input `A` $\rightarrow$ `a`, Input `b` $\rightarrow$ `B` | **Complexity:** Time $O(1)$, Space $O(1)$

---

### Question 7: Count Total Set Bits (Hamming Weight)
* **Problem:** Count the total number of `1`s in the binary representation of an integer `n`.
* **Thought Process:** Checking all 32 bits one by one wastes iterations on `0`s. Instead, recall from Question 5 that `n & (n - 1)` clears the *rightmost set bit* of `n` while leaving higher set bits intact. By repeatedly applying `n = n & (n - 1)` until `n` reaches `0`, the loop executes only as many times as there are `1`s (**Brian Kernighan's Algorithm**).
* **Dry Run (`n = 13 = 1101`):**
  * Iter 1: `1101 & 1100 = 1100` (`count = 1`)
  * Iter 2: `1100 & 1011 = 1000` (`count = 2`)
  * Iter 3: `1000 & 0111 = 0000` (`count = 3`)

```java
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;

        while (n != 0) {
            n = n & (n - 1);
            count++;
        }

        System.out.println(count);
    }
}
```
* **Output (Input: `13`):** `3` | **Complexity:** Time $O(k)$ where $k$ = set bits (max 32), Space $O(1)$

---

### Question 8: Find the Single Unique Element in an Array
* **Problem:** Given an array where every element appears twice except one, find that single unique number.
* **Thought Process:** Using a `HashMap` requires $O(n)$ extra space. Instead, we exploit XOR's self-cancellation property (`x ^ x = 0`) and identity property (`x ^ 0 = x`). Because XOR order does not matter, XORing every element in the array pairs up all duplicates to annihilate into `0`, leaving `0 ^ unique = unique`.
* **Dry Run (`arr = [2, 3, 5, 3, 2]`):** `(2 ^ 2) ^ (3 ^ 3) ^ 5 = 0 ^ 0 ^ 5 = 5`.

```java
class Main {
    public static void main(String[] args) {
        int[] arr = {2, 3, 5, 3, 2};
        int result = 0;

        for (int i = 0; i < arr.length; i++) {
            result = result ^ arr[i];
        }

        System.out.println(result);
    }
}
```
* **Output:** `5` | **Complexity:** Time $O(n)$, Space $O(1)$

---

### Question 9: Bit Flip to Convert A into B (Hamming Distance)
* **Problem:** Find the minimum number of bit flips needed to transform integer `A` into integer `B`.
* **Thought Process:** This decomposes into two sub-problems we already solved:
  1. **Find where `A` and `B` differ:** XOR outputs `1` only when two input bits differ (`1 ^ 0 = 1`, `0 ^ 1 = 1`) and `0` when they match. So `xor = a ^ b` creates a map of every position requiring a flip.
  2. **Count those differing positions:** Use Brian Kernighan's Algorithm (`xor & (xor - 1)`) from Question 7 to count the `1`s.
* **Dry Run (`A = 10 = 1010, B = 12 = 1100`):** `1010 ^ 1100 = 0110`. Number of `1`s in `0110` is `2`.

```java
class Main {
    public static void main(String[] args) {
        int a = 10;
        int b = 12;

        int xor = a ^ b;
        int count = 0;

        while (xor != 0) {
            xor = xor & (xor - 1);
            count++;
        }

        System.out.println(count);
    }
}
```
* **Output:** `2` | **Complexity:** Time $O(k)$ where $k$ = differing bits, Space $O(1)$

---

### Question 10: Find the Missing Number from 0 to N
* **Problem:** An array of length `n` holds distinct numbers from `0` to `n` with one missing. Find the missing number.
* **Thought Process:** Imagine placing the complete expected range `[0, 1, ..., n]` alongside the given array. Every present number appears twice across the two sets, while the missing number appears only once. Just like Question 8, XORing all indices `0..n` together with all array elements cancels every present number to `0`, isolating the missing number without risking arithmetic sum overflow.
* **Dry Run (`arr = [0, 1, 3, 4], n = 4`):** `(0 ^ 1 ^ 2 ^ 3 ^ 4) ^ (0 ^ 1 ^ 3 ^ 4) = 2`.

```java
class Main {
    public static void main(String[] args) {
        int[] arr = {0, 1, 3, 4};
        int n = arr.length;
        int result = 0;

        for (int i = 0; i <= n; i++) {
            result = result ^ i;
        }

        for (int i = 0; i < n; i++) {
            result = result ^ arr[i];
        }

        System.out.println(result);
    }
}
```
* **Output:** `2` | **Complexity:** Time $O(n)$, Space $O(1)$

---

## Part 3: Final Revision Summary Table

| No. | Problem | Operators / Pattern | Key Mental Trigger ("Why This Works") |
| :-: | :--- | :--- | :--- |
| 1 | Odd or Even | `n & 1` | Masking with `1` isolates the LSB (the only odd bit). |
| 2 | Swap Numbers | `a ^= b; b ^= a; a ^= b;` | XOR is self-reversing (`a ^ b ^ b = a`) with zero overflow. |
| 3 | Get & Toggle *i*-th Bit | `& (1 << i)` and `^ (1 << i)` | `&` filters target bit; `^ 1` flips target bit without touching others. |
| 4 | Set & Clear *i*-th Bit | `\| (1 << i)` and `& ~(1 << i)` | `\| 1` forces bit ON; `& 0` (via inverted mask) forces bit OFF. |
| 5 | Power of 2 | `n > 0 && (n & (n - 1)) == 0` | Powers of 2 have one `1`; subtracting 1 flips it and all trailing `0`s. |
| 6 | ASCII Case Toggle | `ch ^ 32` | Upper and lower ASCII codes differ only at bit 5 (value 32). |
| 7 | Hamming Weight | `n = n & (n - 1)` | Erases the lowest set bit per step in $O(\text{set bits})$ time. |
| 8 | Single Unique Element | `res ^= arr[i]` | Duplicate pairs cancel to `0` (`x ^ x = 0`), leaving unique value. |
| 9 | Hamming Distance | `a ^ b` + count set bits | `a ^ b` marks differing positions as `1`; count them via Kernighan's. |
| 10 | Missing Number (`0..n`) | XOR `0..n` with `arr` | Combines full range and array so every present number cancels out. |