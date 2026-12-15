# BITWISE OPERATIONS IN JAVA — DSA TECHNIQUES

## 1. What is Bitwise?

Bitwise operations work directly on the binary representation (0s and 1s) of integers.

For example:

```java
int a = 5;
int b = 3;
```

Binary representation:

```text
5 = 0101
3 = 0011
```

Bitwise operators compare or manipulate individual bits.

Java provides six important bitwise operators:

| Operator | Name | Purpose |
|---|---|---|
| & | AND | Check common set bits |
| \| | OR | Set bits |
| ^ | XOR | Find differing bits / toggle |
| ~ | NOT | Invert all bits |
| << | Left Shift | Shift bits left |
| >> | Signed Right Shift | Shift bits right |
| >>> | Unsigned Right Shift | Shift right with zero filling |

---

## 2. AND Operator (&)

### Concept

AND returns 1 only when BOTH bits are 1.

| A | B | A & B |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 0 |
| 1 | 0 | 0 |
| 1 | 1 | 1 |

Example:

```java
int a = 5;
int b = 3;

System.out.println(a & b);
```

Binary calculation:

```text
  0101
& 0011
------
  0001

Output: 1
```

### WHEN TO USE AND?

**Technique 1: Check whether a number is even or odd**

```java
if ((n & 1) == 0) {
    System.out.println("Even");
} else {
    System.out.println("Odd");
}
```

Why?

The last binary bit determines parity.

- Even numbers end with 0.
- Odd numbers end with 1.

AND with 1 checks the last bit.

**Technique 2: Check whether the ith bit is SET**

```java
if ((n & (1 << i)) != 0) {
    System.out.println("Bit is SET");
} else {
    System.out.println("Bit is NOT SET");
}
```

Example:

```text
n = 10 = 1010
i = 1

1 << 1 = 0010

  1010
& 0010
------
  0010
```

The result is non-zero, so bit 1 is SET.

**Technique 3: Clear the rightmost SET bit**

```java
n = n & (n - 1);
```

Example:

```text
n     = 12 = 1100
n - 1 = 11 = 1011

  1100
& 1011
------
  1000
```

The rightmost 1 is removed.

Useful in:
- Counting set bits.
- Power of two problems.
- Bit manipulation problems.

**Technique 4: Check whether a number is a power of 2**

```java
if (n > 0 && (n & (n - 1)) == 0) {
    System.out.println("Power of 2");
}
```

Why?

A power of 2 has exactly one set bit.

Examples:

```text
1  = 0001
2  = 0010
4  = 0100
8  = 1000
16 = 10000
```

Subtracting 1 changes all bits after the only set bit.

Therefore, AND produces zero.

---

## 3. OR Operator (|)

### Concept

OR returns 1 if AT LEAST ONE bit is 1.

| A | B | A \| B |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 1 |

Example:

```java
int a = 5;
int b = 3;

System.out.println(a | b);
```

Binary calculation:

```text
  0101
| 0011
------
  0111

Output: 7
```

### WHEN TO USE OR?

**Technique 1: Set the ith bit**

```java
n = n | (1 << i);
```

Example:

```text
n = 8 = 1000
i = 1

1 << 1 = 0010

  1000
| 0010
------
  1010
```

Output: 10

Even if the bit is already 1, it remains 1.

**Technique 2: Create a bitmask**

```java
int mask = 0;

mask = mask | (1 << 1);
mask = mask | (1 << 3);
```

Now bits 1 and 3 are set.

Useful in:
- Subset representation.
- Tracking visited elements.
- Bitmask DP.
- Storing multiple boolean states in one integer.

---

## 4. XOR Operator (^)

### Concept

XOR returns 1 when the two bits are DIFFERENT.

| A | B | A ^ B |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 0 |

Example:

```java
int a = 5;
int b = 3;

System.out.println(a ^ b);
```

```text
  0101
^ 0011
------
  0110

Output: 6
```

### Important XOR Properties

```text
a ^ a = 0
a ^ 0 = a
a ^ b = b ^ a
(a ^ b) ^ c = a ^ (b ^ c)
```

XOR is especially important in DSA.

### WHEN TO USE XOR?

**Technique 1: Find the unique element**

Problem:

Every element appears twice except one. Find the unique element.

```java
public class UniqueElement {

    public static int findUnique(int[] arr) {

        int result = 0;

        for (int num : arr) {
            result = result ^ num;
        }

        return result;
    }

    public static void main(String[] args) {

        int[] arr = {2, 3, 5, 3, 2};

        System.out.println(findUnique(arr));
    }
}
```

Output:

```text
5
```

Why?

```text
2 ^ 3 ^ 5 ^ 3 ^ 2

(2 ^ 2) ^ (3 ^ 3) ^ 5

0 ^ 0 ^ 5

5
```

All duplicate elements cancel each other.

Complexity:
- Time: O(n)
- Space: O(1)

**Technique 2: Find the missing number**

Problem:

An array contains numbers from 0 to n, with one number missing.

```java
public static int missingNumber(int[] arr) {

    int result = arr.length;

    for (int i = 0; i < arr.length; i++) {

        result = result ^ i;
        result = result ^ arr[i];
    }

    return result;
}
```

Why?

XOR all expected numbers and all array elements.

Duplicate numbers cancel each other, leaving the missing number.

Complexity:
- Time: O(n)
- Space: O(1)

**Technique 3: Find two unique elements**

Problem:

Every number appears twice except two numbers. Find those two unique numbers.

```java
public static void findTwoUnique(int[] arr) {

    int xor = 0;

    for (int num : arr) {
        xor ^= num;
    }

    int rightmostSetBit = xor & (-xor);

    int first = 0;
    int second = 0;

    for (int num : arr) {

        if ((num & rightmostSetBit) != 0) {
            first ^= num;
        } else {
            second ^= num;
        }
    }

    System.out.println(first);
    System.out.println(second);
}
```

Why?

1. XOR of the entire array leaves the XOR of the two unique numbers.
2. Find a bit where these two numbers differ.
3. Divide the array into two groups based on that bit.
4. XOR each group separately.

Complexity:
- Time: O(n)
- Space: O(1)

**Technique 4: Toggle the ith bit**

```java
n = n ^ (1 << i);
```

If the bit is 0, it becomes 1.

If the bit is 1, it becomes 0.

**Technique 5: Swap two numbers using XOR**

```java
a = a ^ b;
b = a ^ b;
a = a ^ b;
```

This swaps the values without a temporary variable.

Note: This is mainly a demonstration of XOR properties. In normal Java code, use a temporary variable because it is easier to read.

---

## 5. NOT Operator (~)

### Concept

NOT flips every bit.

```text
0 becomes 1
1 becomes 0
```

Example:

```java
int a = 5;

System.out.println(~a);
```

Output:

```text
-6
```

Why?

Java integers use 32-bit two's complement representation.

The identity is:

```text
~n = -(n + 1)
```

Therefore:

```text
~5 = -(5 + 1) = -6
```

### WHEN TO USE NOT?

**Technique 1: Find the complement**

```java
int result = ~n;
```

**Technique 2: Clear a specific bit**

```java
n = n & ~(1 << i);
```

Example:

```text
n = 10 = 1010
i = 1

1 << 1 = 0010
~0010  = ...1101

  1010
& ...1101
----------
  1000
```

Bit 1 is cleared.

Useful in:
- Bit manipulation.
- Clearing flags.
- Mask operations.

---

## 6. LEFT SHIFT (<<)

### Concept

Left shift moves bits towards the left.

```java
int result = n << i;
```

For example:

```java
int n = 5;

System.out.println(n << 1);
```

```text
5 = 0101

5 << 1 = 1010

Output: 10
```

For values where no overflow occurs:

```text
n << i = n * 2^i
```

### WHEN TO USE LEFT SHIFT?

**Technique 1: Generate powers of 2**

```java
int power = 1 << n;
```

Example:

```java
System.out.println(1 << 3);
```

Output:

```text
8
```

**Technique 2: Create a mask**

```java
int mask = 1 << i;
```

This creates a number with only the ith bit set.

Example:

```text
i = 3

1 << 3 = 1000
```

**Technique 3: Generate all subsets**

For an array of n elements, there are:

```text
2^n subsets
```

We can represent each subset using a bitmask.

```java
int n = 3;

for (int mask = 0; mask < (1 << n); mask++) {

    for (int i = 0; i < n; i++) {

        if ((mask & (1 << i)) != 0) {
            System.out.print(i + " ");
        }
    }

    System.out.println();
}
```

Useful in:
- Subset generation.
- Bitmask DP.
- Small constraint combinatorial problems.

---

## 7. RIGHT SHIFT (>>)

### Concept

Right shift moves bits towards the right while preserving the sign bit.

```java
int result = n >> i;
```

Example:

```java
int n = 16;

System.out.println(n >> 2);
```

```text
16 = 10000

16 >> 2 = 00100

Output: 4
```

For positive numbers, when no other complications apply:

```text
n >> i = n / 2^i
```

### WHEN TO USE RIGHT SHIFT?

**Technique 1: Extract a particular bit**

```java
int bit = (n >> i) & 1;
```

Example:

```java
int n = 10;
int i = 2;

System.out.println((n >> i) & 1);
```

Output:

```text
0
```

**Technique 2: Process bits one by one**

```java
while (n > 0) {

    int bit = n & 1;

    System.out.println(bit);

    n = n >> 1;
}
```

This extracts bits from right to left.

Note: This particular loop handles non-negative numbers.

---

## 8. UNSIGNED RIGHT SHIFT (>>>)

### Concept

Unlike >>, unsigned right shift fills the vacant leftmost positions with zeros.

```java
int result = n >>> i;
```

Difference:

| Operator | Behaviour |
|---|---|
| >> | Preserves sign bit |
| >>> | Fills with zero |

Example:

```java
int n = -8;

System.out.println(n >> 1);
System.out.println(n >>> 1);
```

The outputs are different because the unsigned shift fills the leftmost bit with zero.

Useful in:
- Low-level bit manipulation.
- Binary representation processing.
- Hashing and integer encoding.

---

## 9. IMPORTANT BITWISE TECHNIQUES CHEAT SHEET

| Problem requirement | Technique |
|---|---|
| Check even or odd | `n & 1` |
| Check ith bit | `n & (1 << i)` |
| Set ith bit | `n \| (1 << i)` |
| Clear ith bit | `n & ~(1 << i)` |
| Toggle ith bit | `n ^ (1 << i)` |
| Extract ith bit | `(n >> i) & 1` |
| Remove rightmost set bit | `n & (n - 1)` |
| Isolate rightmost set bit | `n & -n` |
| Check power of 2 | `n > 0 && (n & (n - 1)) == 0` |
| Generate power of 2 | `1 << i` |
| Multiply by 2^i | `n << i` |
| Divide by 2^i | `n >> i` (positive numbers) |
| Find unique element | XOR all elements |
| Find missing number | XOR expected and actual values |
| Find two unique elements | XOR + bit partitioning |
| Generate subsets | Bitmask + left shift |
| Count set bits | `Integer.bitCount(n)` |

---

## 10. IMPORTANT JAVA RULES

### Rule 1: Java int has 32 bits

```java
int n = 10;
```

An int occupies 32 bits.

A long occupies 64 bits.

### Rule 2: Use 1L for long operations

```java
long mask = 1L << i;
```

This is safer when working with bit positions in a long.

### Rule 3: Bit positions start from zero

```text
Binary:  1 0 1 0

Index:   3 2 1 0
```

The rightmost bit is index 0.

### Rule 4: Java shift distances

For int, only the lowest 5 bits of the shift distance are used.

For long, only the lowest 6 bits are used.

Therefore, avoid assuming that `1 << 32` creates a 32nd bit. Use appropriate long operations when needed.

### Rule 5: Watch out for negative numbers

Right shifts, complements and overflow can behave differently for negative integers.

Always consider the integer type and its range.

---

## 11. HOW TO IDENTIFY THE TECHNIQUE IN DSA PROBLEMS

| If the question says... | Think about... |
|---|---|
| Every element appears twice except one | XOR |
| Every element appears three times except one | Bit counting modulo 3 |
| Find missing number | XOR |
| Find two non-repeating elements | XOR + partitioning |
| Check if a number is a power of 2 | AND |
| Count the number of 1 bits | AND / `n & (n - 1)` |
| Check or modify a particular bit | Bitmask |
| Generate every possible subset | Left shift + AND |
| Maximum XOR of two numbers | Greedy bitwise prefix approach |
| Divide integers without arithmetic division | Bit shifts + subtraction |
| Find whether a number is odd or even | AND |

---

## 12. TIME COMPLEXITY

| Operation | Complexity |
|---|---|
| AND, OR, XOR, NOT | O(1) |
| Left/right shift | O(1) |
| Check a particular bit | O(1) |
| Set/clear/toggle a bit | O(1) |
| XOR entire array | O(n) |
| Count bits using `n & (n - 1)` | O(number of set bits) |
| Generate all subsets | O(2^n × n) |

---

## FINAL REMINDER

Don't memorise the code without understanding the binary behaviour.

The most important patterns to master first are:

1. AND for checking and clearing bits.
2. OR for setting bits.
3. XOR for cancelling duplicates and toggling bits.
4. NOT for complement and masks.
5. Shifts for extracting bits, creating masks and generating subsets.

Once these become familiar, advanced topics like Bitmask DP, Maximum XOR and Bitwise Trie become much easier.
