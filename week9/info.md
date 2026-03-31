# Week 9

## Aim
Implement the Diffie-Hellman key exchange mechanism.

## Suggested file
- `week9.java` for a console-based Java version

## Run steps
```powershell
javac week9/week9.java
java -cp week9 week9
```

## Sample input and output
```text
Input:
p: 23
g: 5
Alice secret: 6
Bob secret: 15

Output:
Enter p: 23
Enter g: 5
Enter Alice secret: 6
Enter Bob secret: 15
Alice public key: 8
Bob public key: 19
Shared key: 2
```

## Notes
- The manual asks for an HTML and JavaScript version with Alice as the user and Bob as the application.
- The reference repo uses a Java console implementation instead. This project can stay Java-first for consistency unless we later decide to add the browser version.
