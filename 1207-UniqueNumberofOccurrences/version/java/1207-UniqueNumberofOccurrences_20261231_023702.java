// Last updated: 31/12/2026, 02:37:02
1class Solution {
2    public boolean uniqueOccurrences(int[] arr) {
3        Map<Integer,Integer> map = new HashMap<>();
4        int length = arr.length;
5        int freq = 0;
6        int val = arr[0];
7            
8        for (int num : arr){
9            map.put(num, map.getOrDefault(num, 0) + 1);
10        }
11
12        HashSet<Integer> set = new HashSet<>(map.values());
13
14        return set.size() == map.size();
15    }
16}