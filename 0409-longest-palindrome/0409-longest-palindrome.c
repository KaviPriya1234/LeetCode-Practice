#include <stdio.h>

int longestPalindrome(char* s) {
    int freq[128] = {0};
    int length = 0;

    for(int i = 0; s[i] != '\0'; i++) {
        freq[s[i]]++;
    }

    for(int i = 0; i < 128; i++) {
        length += (freq[i] / 2) * 2;
        if(length % 2 == 0 && freq[i] % 2 == 1) {
            length += 1;
        }
    }

    return length;
}