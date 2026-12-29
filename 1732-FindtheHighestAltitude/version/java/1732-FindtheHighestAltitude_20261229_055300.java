// Last updated: 29/12/2026, 05:53:00
1class Solution {
2    public int largestAltitude(int[] gain) {
3        int length = gain.length;
4        int[] prefix = new int[length + 1];
5        prefix[0] = 0;
6        int max = 0;
7
8        for (int i = 0; i < length; i++){
9            prefix[i + 1] = prefix[i] + gain[i]; 
10            max = Math.max(max,prefix[i + 1]);
11        }
12        return max;
13    }
14}