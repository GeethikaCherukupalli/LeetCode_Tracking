// Last updated: 29/12/2026, 01:20:17
1class Solution {
2    public boolean increasingTriplet(int[] nums) {
3        if (nums.length < 3) return false;
4        int i = Integer.MAX_VALUE, j = Integer.MAX_VALUE;
5
6        for (int in = 0; in < nums.length; in++){
7            if (nums[in] <= i){
8                i = nums[in];
9            }else if (nums[in] <= j){
10                j = nums[in];
11            }else{
12                return true;
13            }
14        }
15        return false;
16    }
17}