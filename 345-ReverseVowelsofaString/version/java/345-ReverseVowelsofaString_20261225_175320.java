// Last updated: 25/12/2026, 17:53:20
1class Solution {
2    public String reverseVowels(String s) {
3        int length = s.length();
4        char[] chars = s.toCharArray();
5
6        if (s.isEmpty() || length < 2){
7            return s;
8        }
9
10        int start = 0;
11        int end = length - 1;
12        while (start <= end) {
13            if (isVowel(chars[start]) != true){
14                start++;
15            }else if (isVowel(chars[end]) != true){
16                end--;
17            }else if (isVowel(chars[start]) == true && isVowel(chars[end]) == true){
18                char temp = chars[start];
19                chars[start] = chars[end];
20                chars[end] = temp;
21                start++;
22                end--;
23            }
24        }
25        s = new String(chars);
26        return s;
27    }
28    static boolean isVowel(char c){
29        if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
30            return true;
31        }else if (c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U'){
32            return true;
33        }
34        return false;
35    }
36}