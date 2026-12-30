// Last updated: 31/12/2026, 00:04:48
1class Solution {
2    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
3        Set<Integer> setA = new HashSet<>();
4        for (int num : nums1) {
5            setA.add(num);
6        }
7
8        Set<Integer> setB = new HashSet<>();
9        for (int num : nums2) {
10            setB.add(num);
11        }
12
13        Set<Integer> diffA = new HashSet<>(setA);
14        diffA.removeAll(setB);
15        Set<Integer> diffB = new HashSet<>(setB);
16        diffB.removeAll(setA);
17        
18        List<List<Integer>> list = new ArrayList<>();
19        list.add(new ArrayList<>(diffA));
20        list.add(new ArrayList<>(diffB));
21
22        return list;
23    }
24}