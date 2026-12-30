// Last updated: 31/12/2026, 02:12:11
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        HashMap<Integer,Integer> map = new HashMap<>();
4        for (int i = 0; i < nums.length; i++) {
5            if (map.containsKey(nums[i])) {
6                return true;
7            }
8            map.put(nums[i],1);
9        }
10        return false;
11    }
12}