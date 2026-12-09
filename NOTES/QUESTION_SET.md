# BITWISE OPERATORS – SET 1
## 10 Java DSA Problems

**Topic:** Bit Manipulation

**Language:** Java

---

## QUESTION 1: CHECK WHETHER A NUMBER IS ODD OR EVEN

**Concept:** AND (&), Least Significant Bit (LSB)

### Problem

Check whether a given number is odd or even using bitwise operators.

### Logic

The rightmost bit is called the Least Significant Bit.

- Even numbers have LSB = 0.
- Odd numbers have LSB = 1.

Formula:

    n & 1

Example:

    5 = 0101

    0101
  & 0001
  ------
    0001

Result = 1, so 5 is odd.

### Java Code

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

### Output

Input: 5

Output: Odd

### Complexity

Time: O(1)

Space: O(1)

---

## QUESTION 2: SWAP TWO NUMBERS WITHOUT TEMPORARY VARIABLE

**Concept:** XOR (^)

### Problem

Swap two numbers without using a temporary variable.

### Logic

Important XOR properties:

    a ^ a = 0
    a ^ 0 = a
    a ^ b ^ b = a

Initially:

    a = 5
    b = 10

Perform:

    a = a ^ b;
    b = a ^ b;
    a = a ^ b;

The values are swapped.

### Java Code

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

### Output

    a = 10
    b = 5

### Code Explanation

1. First operation combines both numbers using XOR.
2. Second operation retrieves the original value of a into b.
3. Third operation retrieves the original value of b into a.

### Complexity

Time: O(1)

Space: O(1)

---

## QUESTION 3: GET AND TOGGLE THE I-TH BIT

**Concept:** AND (&), XOR (^) and Left Shift (<<)

### Part A: GET THE I-TH BIT

**Problem:** Check whether a particular bit is ON or OFF.

Example:

    n = 13 = 1101
    i = 2

Formula:

    n & (1 << i)

Mask:

    1 << 2 = 0100

AND:

    1101
  & 0100
  ------
    0100

The result is non-zero, so the bit is ON.

### Java Code

    class Main {
        public static void main(String[] args) {

            int n = 13;
            int i = 2;

            int result = n & (1 << i);

            if (result != 0) {
                System.out.println("Bit is ON");
            } else {
                System.out.println("Bit is OFF");
            }
        }
    }

### Output

    Bit is ON

### Part B: TOGGLE THE I-TH BIT

**Problem:** Reverse the value of a particular bit.

- 0 becomes 1.
- 1 becomes 0.

Formula:

    n = n ^ (1 << i);

Example:

    n = 13 = 1101
    i = 2

    1101
  ^ 0100
  ------
    1001

Result = 9.

### Java Code

    class Main {
        public static void main(String[] args) {

            int n = 13;
            int i = 2;

            n = n ^ (1 << i);

            System.out.println(n);
        }
    }

### Output

    9

### Complexity

Time: O(1)

Space: O(1)

---

## QUESTION 4: SET AND CLEAR THE I-TH BIT

**Concept:** Bit Masking, OR (|), AND (&), NOT (~)

### What is a Bit Mask?

A mask is a binary number used to target a particular bit.

    1 << i

Example:

    1 << 2 = 0100

### Part A: SET THE I-TH BIT

**Problem:** Turn a particular bit ON.

Formula:

    n = n | (1 << i);

Example:

    n = 9 = 1001
    i = 2

    1001
  | 0100
  ------
    1101

Result = 13.

### Java Code

    class Main {
        public static void main(String[] args) {

            int n = 9;
            int i = 2;

            n = n | (1 << i);

            System.out.println(n);
        }
    }

### Output

    13

### Part B: CLEAR THE I-TH BIT

**Problem:** Turn a particular bit OFF.

Formula:

    n = n & ~(1 << i);

Example:

    n = 13 = 1101
    i = 2

    Mask = 0100
    NOT mask = 1011

    1101
  & 1011
  ------
    1001

Result = 9.

### Java Code

    class Main {
        public static void main(String[] args) {

            int n = 13;
            int i = 2;

            n = n & ~(1 << i);

            System.out.println(n);
        }
    }

### Output

    9

### Complexity

Time: O(1)

Space: O(1)

---

## QUESTION 5: CHECK WHETHER A NUMBER IS A POWER OF 2

**Concept:** AND (&), n - 1

### Problem

Check whether a given number is a power of 2.

Examples:

    1, 2, 4, 8, 16 = Powers of 2

    6, 10, 12 = Not powers of 2

### Concept

Every positive power of 2 has exactly one set bit.

Example:

    n = 8 = 1000
    n - 1 = 7 = 0111

Perform AND:

    1000
  & 0111
  ------
    0000

Result = 0.

### Formula

    (n & (n - 1)) == 0

We must also check n > 0.

### Java Code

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

### Output

Input: 8

Output: Power of 2

### Complexity

Time: O(1)

Space: O(1)

---

## QUESTION 6: CONVERT UPPERCASE AND LOWERCASE USING ASCII

**Concept:** ASCII and XOR (^)

### Problem

Convert uppercase characters into lowercase and lowercase characters into uppercase.

Examples:

    A -> a
    B -> b
    a -> A
    b -> B

### Concept

ASCII values:

| Character | ASCII |
|---|---|
| A | 65 |
| B | 66 |
| a | 97 |
| b | 98 |

The difference between uppercase and lowercase English letters is 32.

We can toggle the case using XOR with 32.

### Formula

    ch = (char)(ch ^ 32);

### Java Code

    import java.util.Scanner;

    class Main {
        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            char ch = sc.next().charAt(0);

            if (ch >= 'A' && ch <= 'Z') {
                ch = (char)(ch ^ 32);
            }
            else if (ch >= 'a' && ch <= 'z') {
                ch = (char)(ch ^ 32);
            }

            System.out.println(ch);
        }
    }

### Output

Input: A

Output: a

Input: b

Output: B

### Complexity

Time: O(1)

Space: O(1)

---

## QUESTION 7: COUNT TOTAL SET BITS (HAMMING WEIGHT)

**Concept:** AND (&), n - 1

### Problem

Count the total number of 1s in the binary representation of a number.

### What is Hamming Weight?

Hamming Weight is the total number of set bits (1s) in a binary number.

Example:

    n = 13

    Binary = 1101

There are three 1s.

Hamming Weight = 3.

### Concept

Use:

    n = n & (n - 1);

This operation removes the rightmost set bit.

Example:

Initial:

    1101

First iteration:

    1101
  & 1100
  ------
    1100

Second iteration:

    1100
  & 1011
  ------
    1000

Third iteration:

    1000
  & 0111
  ------
    0000

Three iterations were performed.

Answer = 3.

This technique is called Brian Kernighan's Algorithm.

### Java Code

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

### Output

Input: 13

Output: 3

### Complexity

Time: O(k), where k is the number of set bits.

Space: O(1).

For a Java int, at most 32 iterations are needed.

---

## QUESTION 8: FIND THE SINGLE UNIQUE ELEMENT IN AN ARRAY

**Concept:** XOR (^)

### Problem

An array contains numbers where every number appears twice except one number.

Find the number that appears only once.

Example:

    arr = [2, 3, 5, 3, 2]

Answer = 5.

### Concept

XOR properties:

    a ^ a = 0
    a ^ 0 = a

Repeated numbers cancel each other.

### Logic

    2 ^ 3 ^ 5 ^ 3 ^ 2

Rearrange:

    (2 ^ 2) ^ (3 ^ 3) ^ 5

    0 ^ 0 ^ 5

    5

### Java Code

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

### Output

    5

### Complexity

Time: O(n).

Space: O(1).

Note: Every other element must appear exactly twice, with exactly one unique element.

---

## QUESTION 9: BIT FLIP TO CONVERT A INTO B (HAMMING DISTANCE)

**Concept:** XOR (^) and Set Bit Counting

### Problem

Find the minimum number of bit flips required to convert one number into another.

Example:

    A = 10 = 1010
    B = 12 = 1100

The binary representations differ at two positions.

Answer = 2.

### What is Hamming Distance?

Hamming Distance is the number of positions at which two binary numbers have different bits.

### Concept

XOR identifies positions where two bits are different.

    A = 1010
    B = 1100

    A ^ B = 0110

There are two set bits.

Therefore, two flips are required.

### Logic

Step 1:

    int xor = a ^ b;

Step 2:

Count set bits using:

    xor = xor & (xor - 1);

Repeat until xor becomes zero.

### Java Code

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

### Output

    2

### Complexity

Time: O(k), where k is the number of differing bits.

Space: O(1).

---

## QUESTION 10: FIND THE MISSING NUMBER FROM 0 TO N

**Concept:** XOR (^)

### Problem

An array contains distinct numbers from 0 to n, with exactly one number missing.

Find the missing number.

Example:

    arr = [0, 1, 3, 4]

Complete sequence:

    0, 1, 2, 3, 4

Missing number = 2.

### Concept

XOR properties:

    a ^ a = 0
    a ^ 0 = a

XOR all numbers from 0 to n and all elements in the array.

Repeated numbers cancel each other.

Only the missing number remains.

### Logic

Complete range:

    0 ^ 1 ^ 2 ^ 3 ^ 4

Array:

    0 ^ 1 ^ 3 ^ 4

Combining both:

    (0 ^ 1 ^ 2 ^ 3 ^ 4)
    ^
    (0 ^ 1 ^ 3 ^ 4)

All repeated numbers cancel.

Result = 2.

### Java Code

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

### Output

    2

### Complexity

Time: O(n).

Space: O(1).

---

# FINAL REVISION TABLE

| No. | Problem | Main Concept |
|---|---|---|
| 1 | Odd or Even | AND |
| 2 | Swap Numbers | XOR |
| 3 | Get and Toggle Bit | AND, XOR, Left Shift |
| 4 | Set and Clear Bit | OR, AND, NOT |
| 5 | Power of 2 | AND, n - 1 |
| 6 | ASCII Case Conversion | XOR |
| 7 | Hamming Weight | Brian Kernighan's Algorithm |
| 8 | Unique Element | XOR |
| 9 | Hamming Distance | XOR + Set Bit Counting |
| 10 | Missing Number | XOR |

---

END OF SET 1 – BITWISE QUESTIONS

Language: Java
Topic: DSA / Bit Manipulation