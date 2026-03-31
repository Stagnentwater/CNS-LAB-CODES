# Week 3

## Aim
Implement Java encryption and decryption programs for three classical ciphers: Caesar Cipher, Substitution Cipher, and Hill Cipher.

## Suggested files
- `week3_a.java` for Caesar Cipher
- `week3_b.java` for Substitution Cipher
- `week3_c.java` for Hill Cipher

## Run steps
```powershell
javac week3/week3_a.java
java -cp week3 week3_a

javac week3/week3_b.java
java -cp week3 week3_b

javac week3/week3_c.java
java -cp week3 week3_c
```

## Sample input and output
### Caesar Cipher (`week3_a.java`)
```text
Input:
Text: Hello World
Key: 3

Output:
Enter text: Hello World
Enter key: 3
Encrypted: Khoor Zruog
Decrypted: Hello World
```

### Substitution Cipher (`week3_b.java`)
```text
Input:
Text: Hello World

Output:
Enter text: Hello World
Encrypted: svool dliow
Decrypted: hello world
```

### Hill Cipher (`week3_c.java`)
```text
Input:
Text: ACT

Output:
Enter 3-letter text: ACT
Encrypted: POH
Decrypted: ACT
```

## Notes
- The reference repo already has `week3_a.java` and `week3_b.java`.
- The reference repo leaves `week3_c.java` empty, so Hill Cipher still needs a proper implementation if we follow that repo.
- If you choose descriptive class names instead of `week3_a`, `week3_b`, and `week3_c`, update the filenames and `java` commands to match.
