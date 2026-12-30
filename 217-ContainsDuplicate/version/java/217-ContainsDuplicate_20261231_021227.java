// Last updated: 31/12/2026, 02:12:27
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        Set<Integer> newSet = new HashSet<>();
4
5        for (int num : nums){
6            if (newSet.contains(num)){
7                return true;
8            }
9            newSet.add(num);
10        }
11        return false;
12    }
13}