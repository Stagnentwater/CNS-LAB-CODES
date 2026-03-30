# CNS Lab Project Context

## Project Aim
This repository should turn the local "Cryptography and Network Security Laboratory (A405515)" manual into a clean, week-wise lab project. The main goal is to keep each experiment easy to locate, implement, run, and revise during the semester.

## Source Context Used
- Local manual: `CNS-Lab Manual 3-2 2024-2025@VS.docx`
- Reference repo: `https://github.com/akshayasree99/cns`
- Local toolchain confirmed on this machine: `gcc 15.2.0`, `javac 17.0.16`, `java 17.0.16`

## Weekly Scope From The Manual
1. Week 1: C program to XOR each character of `"Hello World"` with `0`.
2. Week 2: C program to apply `AND`, `OR`, and `XOR` with `127`.
3. Week 3: Java encryption and decryption using Caesar Cipher, Substitution Cipher, and Hill Cipher.
4. Week 4: Java implementation of DES logic.
5. Week 5: Java implementation of Blowfish algorithm logic.
6. Week 6: Java implementation of Rijndael/AES logic.
7. Week 7: Java Cryptography Blowfish encryption using a user-created key.
8. Week 8: Java implementation of RSA key generation.
9. Week 9: Diffie-Hellman key exchange.
10. Week 10: SHA-1 message digest in Java.
11. Week 11: MD5 message digest in Java.

## What The Reference Repo Adds
- The repo provides a simple Java-first naming pattern for Weeks 3 to 11.
- Weeks 1 and 2 are not present in the repo, so those should come directly from the manual.
- `week3_c.java` and `week5.java` in the reference repo are placeholders, so Hill Cipher and Blowfish logic will likely need fresh implementations later.
- The manual asks for Week 9 in HTML and JavaScript, but the reference repo uses a Java console version.
- The manual mentions creating a Blowfish key using `keytool` in Week 7, but the reference repo uses a fixed string key for a simpler demo.

## Repository Structure Goal
- Keep one folder per week: `week1` through `week11`.
- Put the week's implementation files inside that week folder.
- Keep an `info.md` in each week folder with the experiment aim, expected files, and run steps.
- Use C for Weeks 1 and 2, and Java for Weeks 3 to 11 unless we later decide to build the browser-based Week 9 version from the manual.

## Recommended Working Conventions
- For C weeks, use filenames like `week1.c` and `week2.c`.
- For Java weeks, keep the filename and public class name aligned. Repo-style names such as `week4.java` are fine if the class is also named `week4`.
- Compile C files with `gcc`.
- Compile Java files with `javac`.
- Run Java files with `java -cp <week-folder> <ClassName>`.
- If we later switch to package-based Java files, the commands in the weekly `info.md` files must be updated.

## Immediate Deliverable For This Repo
- A clear week-by-week folder layout.
- One `info.md` per week with the lab aim and practical run commands.
- A single context document that explains the manual, the repo reference, and the conventions we will follow while building the full lab repository.

## Success Criteria
- The repository reads like a week-wise lab workbook instead of a loose collection of files.
- Each week folder can later hold code, outputs, screenshots, and notes for that experiment.
- A student can open any weekly `info.md` and immediately understand what to build and how to run it.
