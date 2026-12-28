// Last updated: 29/12/2026, 04:22:34
1class Solution {
2    public int maxArea(int[] height) {
3        int left = 0;
4        int right = height.length - 1;
5        int max = Integer.MIN_VALUE;
6
7        while (left < right){
8            int w = (right - left);
9            int h = Math.min(height[left],height[right]);
10            int current = w * h;
11            max = Math.max(max,current);
12            
13            // height[left] < height[right] ? left++ : right--;
14            if (height[left] < height[right]){
15                left++;
16            }else{
17                right--;
18            }
19        }
20        return max;
21    }
22}