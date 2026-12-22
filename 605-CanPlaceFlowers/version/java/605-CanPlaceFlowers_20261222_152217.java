// Last updated: 22/12/2026, 15:22:17
1class Solution {
2    public boolean canPlaceFlowers(int[] flowerbed, int n) {
3        int count = 0;
4
5        for (int i = 0; i < flowerbed.length; i++){
6            if (flowerbed[i] == 0){
7                boolean left = (i == 0) || (flowerbed[i - 1] == 0);
8                boolean right = (i == flowerbed.length - 1) || (flowerbed[i+1] == 0);
9
10                if (left && right){
11                    flowerbed[i] = 1;
12                    count++;
13                    if (count >= n){
14                        return true;
15                    }
16                }
17            }
18        }
19        return count >= n;        
20    }
21}