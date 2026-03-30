#include <stdio.h>
#include <string.h>

int main() {
    char s[100];
    printf("Enter text: ");
    fgets(s, sizeof(s), stdin);
    s[strcspn(s, "\n")] = 0;

    printf("AND: ");
    for (int i = 0; s[i]; i++) putchar(s[i] & 127);
    printf("\nOR : ");
    for (int i = 0; s[i]; i++) putchar(s[i] | 127);
    printf("\nXOR: ");
    for (int i = 0; s[i]; i++) putchar(s[i] ^ 127);
    putchar('\n');
    return 0;
}
