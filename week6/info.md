# Week 6

## Aim
Write a Java program to implement the Rijndael algorithm logic using AES.

## Suggested file
- `week6.java`

## Run steps
```powershell
javac week6/week6.java
java -cp week6 week6
```

## Sample input and output
```text
Input:
No input required

Output:
Encrypted: WEPjn2yQXkExe8mp+nGgCzZDbYgNEP6EzoF5O687zxk=
Decrypted: Hello, Rijndael AES!
```

## Notes
- The manual uses the name `RijndaelAES`, but the reference repo uses `week6`.
- AES support is available through the standard Java Cryptography APIs used in the manual and the repo.
- This repo version uses a fixed plaintext string and a randomly generated AES key, so the encrypted value changes each run.
