# Bitwise DSA Problems – Java

## 1. Check if a Number Has Alternating Bits

### Problem
Check whether the binary representation of a given number contains alternating bits (0s and 1s). Every adjacent pair of bits must be different.

### Examples
- `5` → `101` → `true`
- `10` → `1010` → `true`
- `7` → `111` → `false`
- `11` → `1011` → `false`

### Approach: XOR + Right Shift

1. XOR the number with its right-shifted version.
2. If adjacent bits are different, the XOR result has 1s in those positions.
3. For an alternating number, that result consists of consecutive 1s.
4. A positive number made of consecutive 1s satisfies `x & (x + 1) == 0`.

### Java Code

```java
public class AlternatingBits {
    public static boolean hasAlternatingBits(int n) {
        if (n <= 0) {
            return false;
        }

        int x = n ^ (n >> 1);
        return (x & (x + 1)) == 0;
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(hasAlternatingBits(n));
    }
}
```

### Dry Run

Input: `n = 5`

```text
n       = 101
n >> 1  = 010
XOR     = 111
```

Now:

```text
x       = 0111
x + 1   = 1000
x & (x + 1) = 0000
```

Result: `true`.

### Complexity
- Time: `O(1)` for a fixed-width integer.
- Auxiliary space: `O(1)`.

---

## 2. Reverse Bits of a 32-bit Unsigned Integer

### Problem
Reverse all 32 bits of an integer. The bit at position 0 moves to position 31, bit 1 moves to position 30, and so on.

### Approach: Left Shift + Unsigned Right Shift + AND

Use two variables:
- `n`: the input bits.
- `result`: the reversed bits being built.

Repeat 32 times:
1. Extract the rightmost bit using `n & 1`.
2. Shift `result` left by one position.
3. Insert the extracted bit using OR.
4. Shift `n` right using `>>>` so zeros enter from the left.

### Java Code

```java
public class ReverseBits {
    public static int reverseBits(int n) {
        int result = 0;

        for (int i = 0; i < 32; i++) {
            int bit = n & 1;
            result = (result << 1) | bit;
            n = n >>> 1;
        }

        return result;
    }

    public static void main(String[] args) {
        int n = 43261596;
        int reversed = reverseBits(n);

        System.out.println(Integer.toUnsignedString(reversed));
    }
}
```

### Understanding the Operations

```java
int bit = n & 1;          // Extract the rightmost bit
result = result << 1;     // Make room for the next bit
result = result | bit;    // Insert the extracted bit
n = n >>> 1;              // Process the next bit
```

### Dry Run (4-bit illustration)

Input: `1101`

| Iteration | Extracted bit | Result |
|---|---:|---|
| 1 | 1 | 0001 |
| 2 | 0 | 0010 |
| 3 | 1 | 0101 |
| 4 | 1 | 1011 |

Reversed result: `1011`.

The actual Java method always processes all 32 bits.

### Complexity
- Time: `O(32) = O(1)`.
- Auxiliary space: `O(1)`.

**Note:** Java has no separate unsigned 32-bit primitive type. `int` stores the 32-bit pattern; use `Integer.toUnsignedString()` when you want to print its unsigned decimal interpretation.

---

## 3. Find Two Non-Repeating Elements in an Array

### Problem
Every element in an array appears exactly twice, except for two elements that appear once. Find those two unique elements.

### Example

```text
Input:  [2, 4, 7, 9, 2, 4]
Output: 7, 9
```

### XOR Properties

```text
a ^ a = 0
a ^ 0 = a
a ^ b = b ^ a
```

XORing a value with itself cancels it.

### Approach: XOR + Bit Masking

**Step 1: XOR all elements.**

Duplicate values cancel, leaving the XOR of the two unique values.

```java
int xor = 0;

for (int num : arr) {
    xor ^= num;
}
```

**Step 2: Isolate a bit where the two unique values differ.**

```java
int mask = xor & -xor;
```

This isolates the rightmost set bit of `xor`.

**Step 3: Split the array into two groups.**

- Group 1: `(num & mask) != 0`
- Group 2: `(num & mask) == 0`

The two unique values must fall into different groups because they differ at the selected bit.

**Step 4: XOR each group.**

Duplicates cancel within each group, leaving one unique value in each.

### Java Code

```java
public class TwoUniqueNumbers {
    public static void main(String[] args) {
        int[] arr = {2, 4, 7, 9, 2, 4};

        int xor = 0;

        for (int num : arr) {
            xor ^= num;
        }

        int mask = xor & -xor;

        int num1 = 0;
        int num2 = 0;

        for (int num : arr) {
            if ((num & mask) != 0) {
                num1 ^= num;
            } else {
                num2 ^= num;
            }
        }

        System.out.println(num1);
        System.out.println(num2);
    }
}
```

### Dry Run

Input:

```text
[2, 4, 7, 9, 2, 4]
```

First XOR:

```text
2 ^ 4 ^ 7 ^ 9 ^ 2 ^ 4
= 7 ^ 9
= 14
```

Binary representation:

```text
7  = 0111
9  = 1001
14 = 1110
```

Find the rightmost set bit:

```text
mask = 14 & -14
     = 0010   (shown using 4-bit illustration)
```

Group 1 (selected bit is set):

```text
2, 7, 2
2 ^ 7 ^ 2 = 7
```

Group 2 (selected bit is not set):

```text
4, 9, 4
4 ^ 9 ^ 4 = 9
```

Answer: `7` and `9`.

### Complexity
- Time: `O(n)` — two passes through the array.
- Auxiliary space: `O(1)` — only a fixed number of variables; no extra array or HashMap.

**Assumption:** Every other value appears exactly twice, and exactly two values appear once.

---

## 4. Generate All Subsets (Power Set) Using Bitmasking

### Problem
Generate every possible subset of an array, including the empty subset and the complete array.

The collection of all subsets is called the **power set**.

### Example

```text
Input: [1, 2, 3]
```

Output (order may vary):

```text
[]
[1]
[2]
[1, 2]
[3]
[1, 3]
[2, 3]
[1, 2, 3]
```

For an array of `n` elements, the number of subsets is `2^n`.

### Approach: Bitmasking

Each element has two choices:
- `0` → Do not include the element.
- `1` → Include the element.

For three elements, there are three bits and `2^3 = 8` masks.

| Bitmask | Selected elements | Subset |
|---|---|---|
| `000` | None | `[]` |
| `001` | 1 | `[1]` |
| `010` | 2 | `[2]` |
| `011` | 1, 2 | `[1, 2]` |
| `100` | 3 | `[3]` |
| `101` | 1, 3 | `[1, 3]` |
| `110` | 2, 3 | `[2, 3]` |
| `111` | 1, 2, 3 | `[1, 2, 3]` |

### Java Code

```java
import java.util.*;

public class PowerSet {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        int n = arr.length;

        int total = 1 << n;

        for (int mask = 0; mask < total; mask++) {
            ArrayList<Integer> subset = new ArrayList<>();

            for (int j = 0; j < n; j++) {
                if ((mask & (1 << j)) != 0) {
                    subset.add(arr[j]);
                }
            }

            System.out.println(subset);
        }
    }
}
```

### Understanding the Formulas

```java
int total = 1 << n;
```

Shifting `1` left by `n` positions gives `2^n`. This is the number of possible masks for `n` elements.

```java
(mask & (1 << j)) != 0
```

- `1 << j` creates a mask with only bit `j` set.
- AND checks whether bit `j` is set in the current subset mask.
- If the result is non-zero, include `arr[j]`.

### Complexity
- Time: `O(n * 2^n)` — there are `2^n` masks, and each checks up to `n` elements.
- Auxiliary space: `O(n)` for the temporary subset.
- Output space: `O(n * 2^n)` if all subsets are stored. If printed immediately, the algorithm does not retain the complete output.

**Note:** `1 << n` is suitable only while the number of subsets fits in a positive Java `int` and the shift count is appropriate. For larger `n`, use a wider representation or another approach.

---

## 5. Sum of Two Integers Without Using `+` or `-`

### Problem
Calculate the sum of two integers without using the addition (`+`) or subtraction (`-`) operators.

### Example

```text
Input:  a = 5, b = 3
Output: 8
```

### Approach: XOR + AND + Left Shift

We use two operations:

**1. XOR (`^`) — addition without carry**

XOR gives the sum bit when no carry is involved.

| A | B | XOR |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 0 |

**2. AND (`&`) — identify carry**

A carry occurs when both bits are 1.

```text
1 & 1 = 1
```

Shift the carry left by one position because it belongs to the next bit.

### Formula

```java
sum = a ^ b;
carry = (a & b) << 1;
```

Repeat until the carry becomes zero.

### Java Code

```java
public class SumWithoutPlus {
    public static int getSum(int a, int b) {
        while (b != 0) {
            int sum = a ^ b;
            int carry = (a & b) << 1;

            a = sum;
            b = carry;
        }

        return a;
    }

    public static void main(String[] args) {
        int a = 5;
        int b = 3;

        System.out.println(getSum(a, b));
    }
}
```

### Dry Run

Input:

```text
a = 5 = 0101
b = 3 = 0011
```

**Iteration 1**

```text
XOR:
0101
0011
----
0110

Carry:
0101
0011
----
0001

0001 << 1 = 0010
```

Now `a = 0110`, `b = 0010`.

**Iteration 2**

```text
XOR:
0110
0010
----
0100

Carry:
0110
0010
----
0010

0010 << 1 = 0100
```

Now `a = 0100`, `b = 0100`.

**Iteration 3**

```text
XOR:
0100 ^ 0100 = 0000

Carry:
(0100 & 0100) << 1
= 0100 << 1
= 1000
```

Now `a = 0000`, `b = 1000`.

**Iteration 4**

```text
XOR:
0000 ^ 1000 = 1000

Carry:
(0000 & 1000) << 1 = 0000
```

Carry is zero, so stop.

```text
1000 = 8
```

Answer: `8`.

### Complexity
- Time: `O(32) = O(1)` for Java `int` values; at most a fixed number of bit positions are processed.
- Auxiliary space: `O(1)`.

**Note:** Java `int` uses 32-bit two's complement arithmetic. Overflow follows Java's integer arithmetic rules.

---

## 6. Check if a Number Is a Power of 4

### Problem
Check whether a given positive integer is a power of 4.

### Examples

```text
1  = 4^0 = true
4  = 4^1 = true
16 = 4^2 = true
64 = 4^3 = true

8  = false
12 = false
32 = false
```

### Approach: Power of 2 + Bitmasking

Every power of 4 is also a power of 2, but every power of 2 is not a power of 4.

A power of 4 has:
1. Exactly one set bit.
2. That set bit at an even-numbered position, counting from position 0 on the right.

### Step 1: Check whether it is a power of 2

A positive power of 2 has exactly one set bit.

```java
(n & (n - 1)) == 0
```

Example:

```text
n     = 8  = 1000
n - 1 = 7  = 0111

1000 & 0111 = 0000
```

### Step 2: Check whether the set bit is at an even position

Use this mask:

```text
01010101010101010101010101010101
```

In Java:

```java
0x55555555
```

It has 1s at bit positions `0, 2, 4, 6, ... 30`.

AND with this mask checks whether the number's set bit is in one of those positions.

### Java Code

```java
public class PowerOfFour {
    public static boolean isPowerOfFour(int n) {
        return n > 0 &&
               (n & (n - 1)) == 0 &&
               (n & 0x55555555) != 0;
    }

    public static void main(String[] args) {
        int n = 16;
        System.out.println(isPowerOfFour(n));
    }
}
```

### Dry Run

Input: `n = 16`

```text
16 = 00000000000000000000000000010000
```

**Check 1: Positive number**

```text
16 > 0 → true
```

**Check 2: Power of 2**

```text
16     = 10000
16 - 1 = 01111

10000 & 01111 = 00000
```

Result: `true`.

**Check 3: Even-position mask**

```text
n              = 00010000
0x55555555     = 01010101 (simplified illustration)
AND            = 00010000
```

The result is non-zero, so the set bit is at an even position.

Answer: `true`.

### Complexity
- Time: `O(1)`.
- Auxiliary space: `O(1)`.

---

# Quick Revision – All 6 Problems

| Problem | Main formula / concept |
|---|---|
| Alternating Bits | `x = n ^ (n >> 1)`; `(x & (x + 1)) == 0` |
| Reverse Bits | `result = (result << 1) \| (n & 1)` |
| Two Unique Elements | `mask = xor & -xor` |
| Power Set | `1 << n`; `mask & (1 << j)` |
| Sum Without `+` or `-` | `a ^ b`; `(a & b) << 1` |
| Power of 4 | `n & (n - 1)` and `0x55555555` |

# Important Bitwise Properties

## XOR Properties

```text
a ^ a = 0
a ^ 0 = a
a ^ b = b ^ a
a ^ b ^ a = b
```

## AND Properties

```text
a & 0 = 0
a & 1 = a's last bit (when applied to the whole integer)
a & a = a
```

## Useful Formulas

```java
// Check odd or even
n & 1

// Multiply by 2 (subject to overflow)
n << 1

// Signed divide by 2, rounding toward negative infinity
n >> 1

// Unsigned right shift
n >>> 1

// Isolate rightmost set bit
n & -n

// Remove rightmost set bit
n & (n - 1)

// Check power of 2
n > 0 && (n & (n - 1)) == 0

// Check ith bit (for bit positions 0 through 31)
(n & (1 << i)) != 0

// Set ith bit
n | (1 << i)

// Clear ith bit
n & ~(1 << i)

// Toggle ith bit
n ^ (1 << i)
```

**Remember:** Bitwise operations are useful for efficient calculations, constant auxiliary space, and direct manipulation of binary representations.
