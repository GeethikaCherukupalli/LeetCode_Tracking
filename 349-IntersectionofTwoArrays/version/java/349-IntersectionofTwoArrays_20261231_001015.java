// Last updated: 31/12/2026, 00:10:15
1class Solution {
2    public int[] intersection(int[] nums1, int[] nums2) {
3        Set<Integer> setA = new HashSet<>();
4        for (int i : nums1){
5            setA.add(i);
6        }
7
8        Set<Integer> setB = new HashSet<>();
9        for (int j : nums2){
10            setB.add(j);
11        }
12
13        List<Integer> intersection = new ArrayList<>();
14        for (int num : setA) {
15            if (setB.contains(num)) {
16                intersection.add(num);
17            }
18        }
19        
20        int[] result = new int[intersection.size()];
21        int i = 0;
22        for (int num : intersection) {
23            result[i++] = num;
24        }
25        return result;
26
27    }
28}