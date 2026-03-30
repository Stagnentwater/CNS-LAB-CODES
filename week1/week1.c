#include <stdio.h>

int main() {
    char s[] = "Hello World";
    for (int i = 0; s[i]; i++) putchar(s[i] ^ 0);
    putchar('\n');
    return 0;
}
