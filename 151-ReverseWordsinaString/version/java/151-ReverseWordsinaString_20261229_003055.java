// Last updated: 29/12/2026, 00:30:55
1class Solution {
2    public String reverseWords(String s) {
3        int i = s.length() - 1;
4        StringBuilder sb = new StringBuilder("");
5
6        while(i >= 0) {
7            while(i >= 0 && s.charAt(i) == ' ') {
8                i--;
9            }
10
11            if(i < 0) break;
12
13            int j = i;
14            while(j >= 0 && s.charAt(j) != ' ') {
15                j--;
16            }
17
18            for(int k = j + 1; k <= i; k++) {
19                sb.append(s.charAt(k));
20            }
21            sb.append(" ");
22            i = j;
23        }
24
25        if(sb.length() > 0) {
26            sb.deleteCharAt(sb.length()-1);
27        }
28
29        return sb.toString();
30    }
31}