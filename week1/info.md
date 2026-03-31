# Week 1

## Aim
Write a C program that stores `"Hello World"` in a string and XORs each character with `0`.

## Suggested file
- `week1.c`

## Run steps
```powershell
gcc week1/week1.c -o week1/week1.exe
.\week1\week1.exe
```

## Sample input and output
```text
Input:
No input required

Output:
Hello World
```

## Notes
- The expected output is the same as the original string because `x ^ 0 = x`.
- This week is a basic warm-up for bitwise operations before the larger crypto experiments.
- On this Windows machine, `gcc` worked through MSYS2 bash during verification:
```powershell
& 'C:\msys64\usr\bin\bash.exe' -lc "cd '/c/Users/ayn25/OneDrive/Desktop/cns lab' && gcc week1/week1.c -o week1/week1.exe"
.\week1\week1.exe
```
