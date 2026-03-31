# Week 11

## Aim
Calculate the message digest of a text using the MD5 algorithm in Java.

## Suggested file
- `week11.java`

## Run steps
```powershell
javac week11/week11.java
java -cp week11 week11
```

## Sample input and output
```text
Input:
Text: Hello World

Output:
Enter text: Hello World
MD5: B10A8DB164E0754105B7A99BE72E3FE5
```

## Notes
- The structure is very similar to the SHA-1 week, but with `MessageDigest.getInstance("MD5")`.
- This repo version already uses a console input flow, so documenting one sample string and digest is enough for the record.
