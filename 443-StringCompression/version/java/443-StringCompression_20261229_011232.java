// Last updated: 29/12/2026, 01:12:32
1class Solution {
2    public int compress(char[] chars) {
3        int length = chars.length;
4        int index = 0;
5    
6        for (int i = 0; i < length;){
7            char letter = chars[i];
8            int count = 0;
9
10            while (i < length && chars[i] == letter){
11                count++;
12                i++;
13            }
14
15            if (count == 1){
16                chars[index++] = letter;
17            }else{
18                chars[index++] = letter;
19                char[] str = Integer.toString(count).toCharArray();
20                for (char digit : str){
21                    chars[index++] = digit;
22                }
23            }
24            // i--;
25        }
26        chars = Arrays.copyOf(chars, index);
27        return index;
28    }
29}