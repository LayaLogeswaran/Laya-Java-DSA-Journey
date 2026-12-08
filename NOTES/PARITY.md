# JAVA DSA NOTES – BITWISE AND (&) AND PARITY CHECKING

## 1. What is Bitwise AND (&)?

Bitwise AND is an operator that compares two binary numbers bit by bit.

The result is 1 only when BOTH bits are 1.

### AND Truth Table

| A | B | A & B |
|---|---|---|
| 0 | 0 | 0 |
| 0 | 1 | 0 |
| 1 | 0 | 0 |
| 1 | 1 | 1 |

### Example

```text
  1010
& 1100
------
  1000
```

Only the positions where both bits are 1 produce 1.

---

## 2. What is Parity?

Parity refers to whether a number is EVEN or ODD.

- Even number: Divisible by 2.
- Odd number: Not divisible by 2.

In binary representation:

- Even numbers always end with 0.
- Odd numbers always end with 1.

| Decimal | Binary | Parity |
|---|---|---|
| 2 | 0010 | Even |
| 5 | 0101 | Odd |
| 8 | 1000 | Even |
| 7 | 0111 | Odd |

---

## 3. Checking Even or Odd Using AND (&)

We can check whether a number is even or odd using:

```java
num & 1
```

Why do we use 1?

The binary representation of 1 is:

```text
0000 0000 0000 0001
```

When we perform AND with 1, all bits except the last bit become 0.

Therefore:

- Result = 0 → EVEN
- Result = 1 → ODD

### Example 1: Check whether 7 is even or odd

Given:

```text
num = 7
```

Binary representation:

```text
7 = 0000 0000 0000 0111
1 = 0000 0000 0000 0001
```

Perform AND:

```text
    0000 0000 0000 0111
AND 0000 0000 0000 0001
    -------------------
    0000 0000 0000 0001
```

Result = 1

Therefore, 7 is ODD.

### Example 2: Check whether 12 is even or odd

Given:

```text
num = 12
```

Binary representation:

```text
12 = 0000 0000 0000 1100
 1 = 0000 0000 0000 0001
```

Perform AND:

```text
    0000 0000 0000 1100
AND 0000 0000 0000 0001
    -------------------
    0000 0000 0000 0000
```

Result = 0

Therefore, 12 is EVEN.

### Java Program – Even or Odd

```java
public class ParityCheck {
    public static void main(String[] args) {

        int num = 7;

        if ((num & 1) == 0) {
            System.out.println("Even Number");
        } else {
            System.out.println("Odd Number");
        }
    }
}
```

Output:

```text
Odd Number
```

---

## 4. Checking Whether a Particular Bit is ON or OFF

We can use Bitwise AND (&) to check whether a particular bit is ON (1) or OFF (0).

- ON bit = 1
- OFF bit = 0
- AND result is non-zero → Bit is ON.
- AND result is zero → Bit is OFF.

### Important: Bit Positions

Bit positions start from 0, counting from the RIGHT.

```text
Binary:    1  1  0  1
Position:  3  2  1  0
```

### Example: Check the 3rd bit of 13

Given:

```text
num = 13

Binary = 0000 0000 0000 1101
```

We want to check the 3rd bit from the right.

Step 1: Create a mask.

```java
1 << 2
```

We use 2 because bit positions start from 0.

```text
1       = 0000 0000 0000 0001

1 << 2  = 0000 0000 0000 0100
```

Step 2: Perform AND.

```text
    0000 0000 0000 1101
AND 0000 0000 0000 0100
    -------------------
    0000 0000 0000 0100
```

Result = 4.

Since the result is non-zero, the bit is ON.

### Java Program – Check Bit ON/OFF

```java
public class BitCheck {
    public static void main(String[] args) {

        int num = 13;
        int position = 2;

        if ((num & (1 << position)) != 0) {
            System.out.println("Bit is ON");
        } else {
            System.out.println("Bit is OFF");
        }
    }
}
```

Output:

```text
Bit is ON
```

---

## 5. Turning ON a Particular Bit

We use Bitwise OR (|) to turn ON a particular bit.

Formula:

```java
num = num | (1 << position);
```

### Example: Turn ON the 2nd bit of 8

Given:

```text
num = 8

Binary = 0000 0000 0000 1000
```

Step 1: Create the mask.

```text
1 << 1 = 0000 0000 0000 0010
```

Step 2: Perform OR.

```text
    0000 0000 0000 1000
OR  0000 0000 0000 0010
    -------------------
    0000 0000 0000 1010
```

Result = 10.

The 2nd bit is now ON.

---

## 6. Turning OFF a Particular Bit

We use AND (&) with NOT (~) to turn OFF a particular bit.

Formula:

```java
num = num & ~(1 << position);
```

### Example: Turn OFF the 3rd bit of 13

Given:

```text
num = 13

Binary = 0000 0000 0000 1101
```

Step 1: Create the mask.

```text
1 << 2 = 0000 0000 0000 0100
```

Step 2: Apply NOT (~).

```text
~(1 << 2) = 1111 1111 1111 1011
```

Step 3: Perform AND.

```text
    0000 0000 0000 1101
AND 1111 1111 1111 1011
    -------------------
    0000 0000 0000 1001
```

Result = 9.

The 3rd bit is now OFF.

Note: Java int uses 32 bits. The example displays only the lower 16 bits for learning.

---

## 7. Extracting Specific Bits

AND can isolate selected bits using a mask.

### Example

```text
  110101
& 000111
--------
  000101
```

Result = 5.

Here, we extracted the last three bits.

---

## 8. Binary Parity – Even Parity and Odd Parity

Binary parity is different from checking whether an integer is even or odd.

It checks the TOTAL NUMBER OF 1s in a binary sequence.

### A. Even Parity

The total number of 1s must be EVEN.

Example:

```text
Binary = 1011
```

Number of 1s = 3.

Since 3 is odd, we add a parity bit of 1.

```text
10111
```

Total number of 1s = 4.

Now the sequence has even parity.

### B. Odd Parity

The total number of 1s must be ODD.

Example:

```text
Binary = 1011
```

Number of 1s = 3.

Since 3 is already odd, we add a parity bit of 0.

```text
10110
```

Total number of 1s = 3.

Now the sequence has odd parity.

### Applications

Parity bits are used in data transmission and storage to detect certain errors.

---

## 9. Difference Between Integer Parity and Binary Parity

| Integer Parity | Binary Parity |
|---|---|
| Checks whether a number is even or odd | Counts the number of 1s |
| Uses num & 1 | Counts 1s in a binary sequence |
| Used in DSA problems | Used in error detection |
| Example: 7 is odd | Example: 1011 has 3 ones |

---

## 10. Summary of Bitwise Operations

| Operation | Expression | Purpose |
|---|---|---|
| Check even/odd | num & 1 | Check integer parity |
| Check a bit | num & (1 << position) | Check ON/OFF |
| Turn ON a bit | num \| (1 << position) | Set bit to 1 |
| Turn OFF a bit | num & ~(1 << position) | Set bit to 0 |
| Toggle a bit | num ^ (1 << position) | Change 0 to 1 or 1 to 0 |
| Extract bits | num & mask | Isolate selected bits |

---

## 11. Important Points to Remember

1. Bitwise AND is represented by &.
2. AND produces 1 only when both bits are 1.
3. Even numbers end with 0 in binary.
4. Odd numbers end with 1 in binary.
5. num & 1 checks whether an integer is even or odd.
6. Result 0 means EVEN.
7. Result 1 means ODD.
8. Bit positions start from 0, counting from the right.
9. OR (|) is used to turn ON a bit.
10. AND with NOT (~) is used to turn OFF a bit.
11. XOR (^) is used to toggle a bit.
12. Binary parity checks the total number of 1s in a sequence.

---

## 12. Practice Problems

### Basic

1. Check whether 18 is even or odd using &.
2. Check whether 31 is even or odd using &.
3. Find the result of 25 & 1.
4. Find the result of 40 & 1.

### Intermediate

5. Check whether the 2nd bit of 13 is ON or OFF.
6. Check whether the 3rd bit of 8 is ON or OFF.
7. Turn ON the 2nd bit of 8.
8. Turn OFF the 3rd bit of 13.

### Challenge

9. Toggle the 2nd bit of 10 using XOR.
10. Extract the last three bits of 45.
11. Count the number of 1s in binary number 10101101.
12. Find the even parity bit for binary number 1101011.

---

## 13. Quick Revision

```text
num & 1                  → Check EVEN / ODD

num & (1 << position)    → Check a bit

num | (1 << position)    → Turn ON a bit

num & ~(1 << position)   → Turn OFF a bit

num ^ (1 << position)    → Toggle a bit

num & mask               → Extract selected bits
```

**Topics Completed:**
- Bitwise AND
- Integer Parity Checking
- Binary Parity
- Checking Bits ON/OFF
- Turning Bits ON/OFF
- Extracting Bits

Java DSA – Bit Manipulation Fundamentals.