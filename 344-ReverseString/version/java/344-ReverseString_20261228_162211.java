// Last updated: 28/12/2026, 16:22:11
1class Solution {
2    public void reverseString(char[] s) {
3        for (int i = 0; i < s.length / 2; i++) {
4            char temp = s[i];
5            s[i] = s[s.length - 1 - i];
6            s[s.length - 1 - i] = temp;
7        }
8    }
9}