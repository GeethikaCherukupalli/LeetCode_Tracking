// Last updated: 28/12/2026, 19:01:11
1class Solution {
2    public int[] productExceptSelf(int[] nums) {
3        int product = 1;
4        boolean hasZero = false;
5        int length = nums.length;
6        int count = 0;
7        for (int i = 0; i < length; i++){
8            if (nums[i] == 0){
9                count++;
10                continue;
11            }else{
12                product *= nums[i];
13            }
14        }
15
16        for (int i = 0; i < length; i++){
17            if (count >= 2){
18                nums[i] = 0;
19            }else if (nums[i] == 0 && count == 1){
20                nums[i] = product;
21            }else if (nums[i] != 0 && count == 1){
22                nums[i] = 0;
23            }else{
24                nums[i] = product/nums[i];
25            }            
26        }
27        return nums;
28    }
29}