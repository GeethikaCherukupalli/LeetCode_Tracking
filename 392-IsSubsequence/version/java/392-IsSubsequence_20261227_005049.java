// Last updated: 27/12/2026, 00:50:49
1class Solution {
2    public boolean isSubsequence(String s, String t) {
3        int index = 0;
4        
5        if (s.length() == 0){
6            return true;
7        }else if(t.length() == 0){
8            return false;
9        }
10
11        for (int i = 0; i < t.length(); i++){
12            if (index >= s.length()){
13                break;
14            }else if (t.charAt(i) == s.charAt(index)){
15                index++;
16            }
17        }
18
19        if (index != s.length()){
20            return false;
21        }
22        return true;
23    }
24}