# BITWISE OPERATORS – JAVA NOTES

## 1. Introduction to Binary

Computers represent numbers using binary digits (bits).

Binary uses only:
- 0 = OFF
- 1 = ON

### Decimal to Binary

| Decimal | Binary |
|---|---|
| 1 | 0001 |
| 2 | 0010 |
| 3 | 0011 |
| 4 | 0100 |
| 5 | 0101 |
| 6 | 0110 |
| 7 | 0111 |
| 8 | 1000 |
| 9 | 1001 |
| 10 | 1010 |
| 13 | 1101 |

## 2. Bit Positions

Bit positions are counted from RIGHT TO LEFT, starting at 0.

Example:

Number = 13

Binary = 1101

| Binary | 1 | 1 | 0 | 1 |
|---|---|---|---|---|
| Position | 3 | 2 | 1 | 0 |

- 0th bit = 1
- 1st bit = 0
- 2nd bit = 1
- 3rd bit = 1

### Important Terms

**Bit:** A binary digit (0 or 1).

**Set Bit:** A bit whose value is 1.

**Unset Bit:** A bit whose value is 0.

**LSB (Least Significant Bit):** The rightmost bit.

**MSB (Most Significant Bit):** The leftmost bit in the chosen representation.

## 3. Bitwise Operators

Bitwise operators perform operations directly on binary representations.

| Operator | Name | Purpose |
|---|---|---|
| & | AND | Checks bits |
| \| | OR | Turns bits ON |
| ^ | XOR | Toggles bits |
| ~ | NOT | Reverses bits |
| << | Left Shift | Shifts bits left |
| >> | Right Shift | Shifts bits right |
| >>> | Unsigned Right Shift | Shifts right with zero filling |

### 3.1 AND (&)

AND produces 1 only when BOTH bits are 1.

| A | B | A & B |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 0 |
| 1 | 0 | 0 |
| 1 | 1 | 1 |

Example:

    0101
  & 0011
  ------
    0001

### 3.2 OR (|)

OR produces 1 if AT LEAST ONE bit is 1.

| A | B | A \| B |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 1 |

Example:

    0101
  | 0011
  ------
    0111

### 3.3 XOR (^)

XOR produces 1 when the bits are DIFFERENT.

| A | B | A ^ B |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 1 |
| 1 | 0 | 1 |
| 1 | 1 | 0 |

Important XOR properties:

    a ^ a = 0
    a ^ 0 = a
    a ^ b = b ^ a
    (a ^ b) ^ c = a ^ (b ^ c)

XOR is useful for swapping numbers, finding unique elements and identifying different bits.

### 3.4 NOT (~)

NOT reverses every bit.

- 0 becomes 1.
- 1 becomes 0.

Java int uses 32-bit signed two's complement representation.

Important identity:

    ~n = -(n + 1)

Example:

    ~5 = -6

### 3.5 Left Shift (<<)

Left shift moves bits towards the left.

Example:

    0001 << 2 = 0100

For non-overflowing positive int values:

    n << i = n * 2^i

### 3.6 Right Shift (>>)

Right shift moves bits towards the right and preserves the sign bit.

For positive numbers:

    1000 >> 1 = 0100

Right shift by one is equivalent to integer division by 2 for positive integers.

### 3.7 Unsigned Right Shift (>>>)

Unsigned right shift moves bits right and fills the leftmost positions with zeros.

Unlike >>, it does not preserve the sign bit.

## 4. Bit Masking

A bit mask is a binary number used to target a particular bit.

We create a mask using:

    1 << i

Example:

    1 << 2 = 0100

Here, 0100 is the mask for position 2.

### Four Important Bit Manipulation Operations

| Operation | Formula | Purpose |
|---|---|---|
| Get | n & (1 << i) | Check a bit |
| Set | n \| (1 << i) | Turn bit ON |
| Clear | n & ~(1 << i) | Turn bit OFF |
| Toggle | n ^ (1 << i) | Reverse bit |

### GET

Checks whether a particular bit is ON or OFF.

    n & (1 << i)

### SET

Turns a particular bit ON.

    n = n | (1 << i)

### CLEAR

Turns a particular bit OFF.

    n = n & ~(1 << i)

### TOGGLE

Reverses a particular bit.

    n = n ^ (1 << i)

## 5. Two's Complement

Java int uses 32-bit signed two's complement representation.

To calculate the negative representation of a positive number:

1. Write its binary representation.
2. Invert all bits (one's complement).
3. Add 1 to get two's complement.

Example using 8 bits for understanding:

    +5 = 00000101

One's complement:

         11111010

Two's complement:

         11111011

This represents -5 in 8-bit signed two's complement.

Important identities:

    ~n = -(n + 1)
    -n = ~n + 1

## 6. Hamming Weight

Hamming Weight is the total number of set bits (1s) in a binary number.

Example:

    13 = 1101

There are three set bits.

Hamming Weight = 3.

### Brian Kernighan's Algorithm

This algorithm removes the rightmost set bit.

    n = n & (n - 1)

Repeat until n becomes zero.

Each iteration removes one set bit.

## 7. Hamming Distance

Hamming Distance is the number of positions at which two binary numbers have different bits.

Example:

    A = 10 = 1010
    B = 12 = 1100

    A ^ B = 0110

There are two set bits.

Hamming Distance = 2.

Formula:

    Count set bits in (a ^ b)

## 8. Important XOR Applications

### Finding a Unique Number

When every element appears twice except one:

    result = 0

    for each element:
        result = result ^ element

Repeated numbers cancel, leaving the unique number.

### Finding a Missing Number

When an array contains distinct numbers from 0 to n with one missing:

XOR all numbers from 0 to n and all array elements.

Repeated numbers cancel, leaving the missing number.

## 9. Important Formula Revision

| Operation | Formula |
|---|---|
| Check Odd/Even | n & 1 |
| Swap using XOR | Three XOR operations |
| Get i-th Bit | n & (1 << i) |
| Set i-th Bit | n \| (1 << i) |
| Clear i-th Bit | n & ~(1 << i) |
| Toggle i-th Bit | n ^ (1 << i) |
| Power of 2 | (n & (n - 1)) == 0, with n > 0 |
| Toggle ASCII case | ch ^ 32 |
| Count Set Bits | n & (n - 1), repeatedly |
| Unique Element | XOR all elements |
| Hamming Distance | Count set bits in a ^ b |
| Missing Number | XOR range and array |

## 10. Important Complexity Concepts

| Operation | Time Complexity | Space Complexity |
|---|---|---|
| Basic bitwise operation | O(1) | O(1) |
| Bit manipulation at a position | O(1) | O(1) |
| Count set bits using Brian Kernighan | O(k) | O(1) |
| XOR unique element | O(n) | O(1) |
| Hamming Distance | O(k) | O(1) |
| Missing number using XOR | O(n) | O(1) |

Where:
- n = number of array elements.
- k = number of set bits or differing bits.

---

END OF BITWISE OPERATORS NOTES

Language: Java
Topic: DSA – Bit Manipulation