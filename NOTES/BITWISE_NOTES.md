# Java Notes – Bitwise Shift Operators

## 1. Introduction

Bitwise operators perform operations directly on the binary representation of integers (0s and 1s).

Java provides two important shift operators:

- Left Shift (`<<`)
- Signed Right Shift (`>>`)

## 2. Understanding 16-bit Binary Representation

A bit is a single binary digit (0 or 1).

- 8 bits = 1 byte
- 16 bits = 2 bytes
- 1 short in Java = 16 bits
- 1 int in Java = 32 bits

Example:

Decimal number: 7

16-bit binary representation:

0000 0000 0000 0111

Note: We use 16-bit representations for learning. Java int operations actually use 32 bits.

## 3. Left Shift Operator (<<)

The left shift operator moves all bits towards the left by the specified number of positions.

- Zeros are added on the right.
- Bits shifted beyond the available width are discarded.

Formula for positive integers when no significant bits are lost:

Left Shift = Number × 2^n

Here, n represents the number of positions shifted.

Example:

7 << 3

Original:
0000 0000 0000 0111

After shifting left by 3:
0000 0000 0011 1000

Result = 56

Calculation:
7 × 2³ = 7 × 8 = 56

## 4. Right Shift Operator (>>)

The signed right shift operator moves bits towards the right.

- For positive numbers, zeros enter from the left.
- For negative numbers, the sign bit is preserved.

Formula for positive integers:

Right Shift = Number / 2^n

The result uses integer division.

Example:

25 >> 3

Original:
0000 0000 0001 1001

After shifting right by 3:
0000 0000 0000 0011

Result = 3

Calculation:
25 / 2³ = 25 / 8 = 3

## 5. Five Important Examples

| Expression | Operation | Result |
|---|---|---:|
| 7 << 3 | Left shift | 56 |
| 12 << 2 | Left shift | 48 |
| 25 >> 3 | Right shift | 3 |
| 45 >> 2 | Right shift | 11 |
| 100 << 3 | Left shift | 800 |

## 6. Java Program

```java
public class BitwiseOperators {
    public static void main(String[] args) {

        int num = 7;

        System.out.println("Original number: " + num);
        System.out.println("Left shift by 3: " + (num << 3));
        System.out.println("Right shift by 3: " + (num >> 3));

    }
}
```

Output:

Original number: 7
Left shift by 3: 56
Right shift by 3: 0

## 7. Difference Between Left Shift and Right Shift

| Left Shift (<<) | Right Shift (>>) |
|---|---|
| Moves bits left | Moves bits right |
| Zeros enter from right | Sign bit is extended from left |
| Usually increases positive values | Usually decreases positive values |
| Multiplies by powers of 2 when no bits are lost | Divides by powers of 2 using integer division |

## 8. Important Points to Remember

1. Binary numbers contain only 0 and 1.
2. Left shift by 1 generally doubles a positive integer.
3. Right shift by 1 divides a positive integer by 2.
4. Right shift removes fractional results because Java uses integer division.
5. Java int uses 32 bits, while short uses 16 bits.
6. Java also supports unsigned right shift (`>>>`), which fills vacant left positions with zeros.

## 9. Practice Questions

1. Find 15 << 2.
2. Find 32 >> 3.
3. Find 10 << 1.
4. Find 64 >> 2.
5. Find 7 << 4.

## 10. Summary

- `<<` = Left Shift
- `>>` = Signed Right Shift
- `>>>` = Unsigned Right Shift
- Left shift generally multiplies positive numbers by powers of 2.
- Right shift divides positive numbers by powers of 2.

Topic completed: Java Bitwise Shift Operators.