// Last updated: 29/12/2026, 05:49:50
1class Solution {
2    public int largestAltitude(int[] gain) {
3        int length = gain.length;
4        int current = 0;
5        int max = 0;
6
7        for (int i = 0; i < length; i++){
8            current += gain[i];
9            max = Math.max(max,current);
10        }
11        return max;
12    }
13}