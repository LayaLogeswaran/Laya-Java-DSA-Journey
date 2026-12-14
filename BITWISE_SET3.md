# Bitwise DSA – Advanced Problems

## 1. Find the Unique Element Where All Other Elements Appear Thrice

### Problem
Given an integer array, every element appears exactly three times except one element, which appears only once. Find the unique element using bitwise operations.

**Example:**
```text
Input:  [2, 2, 3, 2]
Output: 3
```

### Concept: Bit Counting and Modulo

Every integer has a binary representation.

```text
2 = 010
3 = 011
```

For the array `[2, 2, 3, 2]`:

```text
2 = 010
2 = 010
3 = 011
2 = 010
```

Count the number of set bits (1s) at each position.

| Bit position | Number of 1s |
|---|---:|
| 0 | 1 |
| 1 | 4 |
| 2 | 0 |

Since repeated elements occur three times, their contribution to each bit position is a multiple of 3.

Take the count modulo 3:

```text
Bit 0: 1 % 3 = 1
Bit 1: 4 % 3 = 1
Bit 2: 0 % 3 = 0
```

The resulting binary number is:

```text
011 = 3
```

Therefore, the unique element is 3.

### Bitwise Operators Used

- `& 1` – Extracts the rightmost bit.
- `>>` – Right shifts the number.
- `% 3` – Removes contributions occurring three times.
- `|` – Sets the required bit in the result.
- `<<` – Creates a bit mask at a particular position.

### Java Code

```java
public class UniqueElement {

    public static int singleNumber(int[] nums) {

        int result = 0;

        for (int i = 0; i < 32; i++) {

            int count = 0;

            for (int num : nums) {
                count += (num >> i) & 1;
            }

            if (count % 3 != 0) {
                result |= (1 << i);
            }
        }

        return result;
    }

    public static void main(String[] args) {

        int[] nums = {2, 2, 3, 2};

        System.out.println(singleNumber(nums));
    }
}
```

### Code Explanation

**1. Iterate through all 32 bits**

```java
for (int i = 0; i < 32; i++)
```

Java integers contain 32 bits. We examine every bit position individually.

**2. Extract a particular bit**

```java
count += (num >> i) & 1;
```

- `num >> i` shifts the required bit to the rightmost position.
- `& 1` extracts that bit.
- Add the extracted bit to count.

**3. Check the remainder**

```java
if (count % 3 != 0)
```

If the count is not divisible by 3, the unique element must contribute a 1 at this position.

**4. Construct the answer**

```java
result |= (1 << i);
```

`1 << i` creates a number with only the ith bit set.

OR combines it with the existing result.

### Complexity Analysis

- Time Complexity: O(32 × n) = O(n)
- Space Complexity: O(1)

---

## 2. Find Maximum XOR of Two Numbers in an Array

### Problem

Given an integer array, find the maximum XOR value obtained by XORing any two elements.

**Example:**

```text
Input:  [3, 10, 5, 25, 2, 8]
Output: 28
```

Explanation:

```text
5  = 00101
25 = 11001

5 ^ 25 = 11100 = 28
```

### Concept: XOR and Greedy Approach

XOR (`^`) produces 1 when two bits are different and 0 when they are the same.

| A | B | A ^ B |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 0 |

Our objective is to obtain the largest possible XOR value.

A binary number with a 1 at a higher bit position has a greater value.

For example:

```text
10000 = 16
11000 = 24
11100 = 28
```

Therefore, we use a **Greedy + Bit Manipulation** approach.

### Approach

1. Start with `maxXor = 0`.
2. Start checking bits from position 30 down to 0.
3. Create a mask to extract prefixes from all numbers.
4. Try setting the current bit in the maximum XOR.
5. Check whether two prefixes can produce the proposed XOR.
6. If a valid pair exists, keep the bit. Otherwise, discard it.

### Understanding the Prefix Concept

A prefix represents the important higher-order bits of a number.

For example:

```text
Number = 25
Binary = 11001

Mask   = 11000

Prefix = 11000
```

The AND operator removes the bits that we are not currently considering.

### Java Code

```java
import java.util.HashSet;

public class MaximumXOR {

    public static int findMaximumXOR(int[] nums) {

        int maxXor = 0;
        int mask = 0;

        for (int i = 30; i >= 0; i--) {

            mask |= (1 << i);

            HashSet<Integer> set = new HashSet<>();

            for (int num : nums) {
                set.add(num & mask);
            }

            int candidate = maxXor | (1 << i);

            for (int prefix : set) {

                int required = candidate ^ prefix;

                if (set.contains(required)) {
                    maxXor = candidate;
                    break;
                }
            }
        }

        return maxXor;
    }

    public static void main(String[] args) {

        int[] nums = {3, 10, 5, 25, 2, 8};

        System.out.println(findMaximumXOR(nums));
    }
}
```

### Code Explanation

**1. Create the mask**

```java
mask |= (1 << i);
```

Gradually creates a mask from the most significant bit towards the least significant bit.

**2. Extract prefixes**

```java
set.add(num & mask);
```

Stores the masked prefix of each number in a HashSet.

A HashSet allows efficient searching for a required prefix.

**3. Try setting the current bit**

```java
int candidate = maxXor | (1 << i);
```

We optimistically assume that the current bit can be 1.

**4. Find the required prefix**

```java
int required = candidate ^ prefix;
```

Important XOR property:

```text
A ^ B = C

Therefore:

A ^ C = B
```

We want:

```text
prefix ^ required = candidate
```

So:

```java
required = candidate ^ prefix;
```

**5. Verify the candidate**

```java
if (set.contains(required))
```

If the required prefix exists, another number can be paired with the current prefix to produce the candidate XOR.

Therefore, we accept the current bit:

```java
maxXor = candidate;
```

### Complexity Analysis

- Time Complexity: O(31 × n) = O(n)
- Space Complexity: O(n)

**Note:** This implementation assumes non-negative integer inputs, as in the standard Maximum XOR problem.

---

## 3. Divide Two Integers Without Using *, /, %

### Problem

Given two integers, divide one integer by another without using multiplication, division, or modulo operators.

Return the integer quotient, truncating towards zero.

**Example 1:**

```text
Input:
Dividend = 10
Divisor = 3

Output: 3
```

**Example 2:**

```text
Input:
Dividend = 43
Divisor = 5

Output: 8
```

### Concept: Bit Shifting

The main concept is that left shifting a positive integer by one position doubles its value.

```text
5 << 1 = 10
5 << 2 = 20
5 << 3 = 40
```

Similarly, right shifting moves bits towards the right.

```text
20 >> 1 = 10
20 >> 2 = 5
```

We use left shifting to find the largest multiple of the divisor that fits inside the dividend.

### Approach: Repeated Subtraction Using Bit Shifting

Consider:

```text
Dividend = 43
Divisor = 5
```

Instead of subtracting 5 repeatedly, find the largest shifted divisor that does not exceed 43.

```text
5 << 3 = 40
```

Since 40 is less than 43:

```text
43 - 40 = 3
```

We add the corresponding quotient contribution:

```text
1 << 3 = 8
```

Therefore:

```text
Quotient = 8
Remainder = 3
```

### Java Code

```java
public class DivideIntegers {

    public static int divide(int dividend, int divisor) {

        if (divisor == 0) {
            throw new ArithmeticException("Division by zero");
        }

        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        boolean negative = (dividend < 0) ^ (divisor < 0);

        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);

        long quotient = 0;

        for (int i = 31; i >= 0; i--) {

            if ((b << i) <= a) {

                a -= (b << i);

                quotient |= (1L << i);
            }
        }

        if (negative) {
            quotient = -quotient;
        }

        return (int) quotient;
    }

    public static void main(String[] args) {

        int dividend = 43;
        int divisor = 5;

        System.out.println(divide(dividend, divisor));
    }
}
```

### Code Explanation

**1. Handle division by zero**

```java
if (divisor == 0) {
    throw new ArithmeticException("Division by zero");
}
```

Division by zero is undefined, so we handle it separately.

**2. Handle integer overflow**

```java
if (dividend == Integer.MIN_VALUE && divisor == -1) {
    return Integer.MAX_VALUE;
}
```

Java integer range:

```text
Minimum = -2^31
Maximum =  2^31 - 1
```

Dividing the minimum integer by -1 produces a value outside the integer range.

Therefore, we return `Integer.MAX_VALUE`, as required by the standard integer-division problem.

**3. Determine the result sign**

```java
boolean negative = (dividend < 0) ^ (divisor < 0);
```

XOR determines whether exactly one operand is negative.

| Dividend | Divisor | Result |
|---|---|---|
| Positive | Positive | Positive |
| Positive | Negative | Negative |
| Negative | Positive | Negative |
| Negative | Negative | Positive |

**4. Convert both numbers to positive long values**

```java
long a = Math.abs((long) dividend);
long b = Math.abs((long) divisor);
```

We use `long` because the absolute value of Integer.MIN_VALUE cannot fit inside an int.

**5. Find the largest shifted divisor**

```java
if ((b << i) <= a)
```

Checks whether the shifted divisor can fit inside the remaining dividend.

**6. Subtract the shifted divisor**

```java
a -= (b << i);
```

Removes the largest possible multiple from the remaining dividend.

**7. Construct the quotient**

```java
quotient |= (1L << i);
```

Sets the corresponding bit in the quotient.

**8. Apply the sign**

```java
if (negative) {
    quotient = -quotient;
}
```

Converts the result into the correct positive or negative value.

### Complexity Analysis

- Time Complexity: O(32) = O(1)
- Space Complexity: O(1)

---

## Quick Revision Table

| Problem | Main Concept | Important Operators |
|---|---|---|
| Unique element appearing once | Bit counting and modulo | `&`, `>>`, `%`, `|`, `<<` |
| Maximum XOR | Greedy + Prefix | `^`, `&`, `|`, `<<` |
| Divide two integers | Repeated subtraction + shifting | `<<`, `^`, `-`, `|` |

## Important Takeaways

1. **Bit Counting:** When repeated elements appear three times, their bit contributions disappear after taking modulo 3.
2. **Maximum XOR:** Build the answer greedily from the most significant bit to the least significant bit.
3. **Division:** Left shifting helps find large multiples of the divisor without using multiplication.

These three problems are useful for understanding how bitwise operations can replace conventional arithmetic and help solve problems efficiently.
