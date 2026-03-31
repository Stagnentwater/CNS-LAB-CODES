# Week 8

## Aim
Write a Java program to implement RSA key generation using two prime numbers.

## Suggested file
- `week8.java`

## Run steps
```powershell
javac week8/week8.java
java -cp week8 week8
```

## Sample input and output
```text
Input:
Prime p: 3
Prime q: 11

Output:
Enter prime p: 3
Enter prime q: 11
Public Key: (3, 33)
Private Key: (7, 33)
```

## Notes
- The manual and reference repo both use `BigInteger` for key calculations.
- This week focuses on generating the public and private key values, not a full RSA message workflow.
