# Week 2

## Aim
Write a C program that applies `AND`, `OR`, and `XOR` with `127` to each character of an input string.

## Suggested file
- `week2.c`

## Run steps
```powershell
gcc week2/week2.c -o week2/week2.exe
.\week2\week2.exe
```

## Sample input and output
```text
Input:
ABC

Output:
Enter text: ABC
AND: ABC
OR : [non-printable DEL characters]
XOR: >=<
```

## Notes
- The manual shows all three bitwise operations in the same program.
- Save the printed outputs separately if you want to include observations in the final record.
- The `OR` and `XOR` results can contain non-printable characters, so strange output is expected.
- On this Windows machine, `gcc` worked through MSYS2 bash during verification:
```powershell
& 'C:\msys64\usr\bin\bash.exe' -lc "cd '/c/Users/ayn25/OneDrive/Desktop/cns lab' && gcc week2/week2.c -o week2/week2.exe"
.\week2\week2.exe
```
