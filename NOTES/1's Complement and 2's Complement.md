# 1's Complement and 2's Complement – Java Bitwise Operations

## 1. 1's Complement

### What is 1's Complement?

1's complement means flipping every bit in a binary number.

- 0 becomes 1
- 1 becomes 0

In Java, we use the **Bitwise NOT operator (`~`)** to perform this operation.

### Example

Take the number 5.

```text
5 = 00000101
```

Apply 1's complement by flipping every bit:

```text
    00000101
    --------
    11111010
```

Therefore:

```text
~5 = 11111010
```

This is an 8-bit illustration. Java's `int` uses 32 bits.

### Java Program – 1's Complement

```java
public class OnesComplement {
    public static void main(String[] args) {
        int num = 5;

        int result = ~num;

        System.out.println("Original number: " + num);
        System.out.println("1's Complement: " + result);
    }
}
```

**Output:**

```text
Original number: 5
1's Complement: -6
```

### Why is the answer -6?

Java represents signed integers using 2's complement.

The relationship is:

```text
~n = -(n + 1)
```

Therefore:

```text
~5 = -(5 + 1)
   = -6
```

### More Examples

| Expression | Result |
|---|---:|
| `~5` | -6 |
| `~10` | -11 |
| `~0` | -1 |
| `~15` | -16 |
| `~-1` | 0 |

---

## 2. 2's Complement

### What is 2's Complement?

2's complement is obtained by:

1. Finding the 1's complement (flipping every bit).
2. Adding 1 to the result.

**Formula:**

```text
2's Complement = 1's Complement + 1
```

### Example – Find 2's Complement of 5

Take 5 in 8-bit binary:

```text
5 = 00000101
```

**Step 1: Find 1's complement**

Flip every bit:

```text
    00000101
    --------
    11111010
```

**Step 2: Add 1**

```text
    11111010
  + 00000001
    --------
    11111011
```

Final answer:

```text
2's Complement = 11111011
```

This represents -5 in 8-bit signed 2's complement representation.

### Java Program – 2's Complement

```java
public class TwosComplement {
    public static void main(String[] args) {
        int num = 5;

        int ones = ~num;
        int twos = ones + 1;

        System.out.println("Original number: " + num);
        System.out.println("1's Complement: " + ones);
        System.out.println("2's Complement: " + twos);
    }
}
```

**Output:**

```text
Original number: 5
1's Complement: -6
2's Complement: -5
```

### Why does Java give -5?

For the number 5:

```text
5  = 00000000 00000000 00000000 00000101
~5 = 11111111 11111111 11111111 11111010
```

Add 1:

```text
    11111111 11111111 11111111 11111010
  + 00000000 00000000 00000000 00000001
    -----------------------------------
    11111111 11111111 11111111 11111011
```

The resulting 32-bit pattern represents -5.

---

## 3. Why Do We Use 2's Complement?

Computers use 2's complement to represent negative integers.

For example, using 8 bits:

| Decimal | Binary |
|---:|---|
| 5 | `00000101` |
| -5 | `11111011` |
| 10 | `00001010` |
| -10 | `11110110` |

It allows computers to perform signed addition and subtraction using the same binary arithmetic hardware.

---

## 4. Difference Between 1's Complement and 2's Complement

| 1's Complement | 2's Complement |
|---|---|
| Flips every bit | Flips every bit and adds 1 |
| Uses NOT (`~`) in Java | Can calculate using `~num + 1` |
| For 5: `11111010` | For 5: `11111011` |
| Intermediate step | Represents -5 in 8-bit signed form |

---

## 5. Important Java Shortcuts

### Using Bitwise NOT

```java
int num = 5;
int result = ~num;
```

Output:

```text
-6
```

### Using 2's Complement Relationship

```java
int num = 5;
int result = ~num + 1;
```

Output:

```text
-5
```

### Using Unary Minus

```java
int num = 5;
int result = -num;
```

Output:

```text
-5
```

The unary minus operator directly produces the negative value. The bitwise expression demonstrates the relationship between 1's and 2's complement.

---

## 6. Important Points to Remember

1. `~` is the Bitwise NOT operator.
2. 1's complement flips all bits.
3. 2's complement is obtained by adding 1 to the 1's complement.
4. Java uses 32-bit `int` values.
5. Java represents signed integers using 2's complement.
6. `~num` is equivalent to `-(num + 1)` for Java `int`.
7. `~num + 1` is equivalent to `-num` for ordinary `int` values, including Java's defined integer overflow behavior.

---

## 7. Practice Questions

### Part A – 1's Complement

1. Find the 1's complement of `00001100`.
2. Find the 1's complement of `00000111`.
3. What is `~10` in Java?
4. What is `~20` in Java?
5. What is `~0` in Java?

### Part B – 2's Complement

1. Find the 2's complement of `00001100`.
2. Find the 2's complement of `00000111`.
3. Find the 2's complement of `00001010`.
4. What is `~10 + 1` in Java?
5. What is `~20 + 1` in Java?

---

## 8. Quick Revision

| Concept | Meaning |
|---|---|
| 1's Complement | Flip all bits |
| 2's Complement | Flip all bits and add 1 |
| Bitwise NOT | `~` |
| 1's Complement in Java | `~num` |
| 2's Complement relationship | `~num + 1` |
| Negative number representation | 2's complement |

**Remember:**

```text
1's Complement = Flip all bits

2's Complement = Flip all bits + 1

~num = -(num + 1)
```