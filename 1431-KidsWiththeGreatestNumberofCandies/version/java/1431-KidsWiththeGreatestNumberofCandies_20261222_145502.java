// Last updated: 22/12/2026, 14:55:02
1class Solution {
2    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
3        ArrayList<Boolean> great = new ArrayList<>();
4        int max = 0;
5        for (int i = 0; i < candies.length; i++){
6            max = Math.max(max,candies[i]);
7        }
8
9        for (int i = 0; i < candies.length; i++){
10            if (candies[i] + extraCandies >= max){
11                great.add(true);
12            }else{
13                great.add(false);
14            }
15        }
16        return great;
17    }
18}