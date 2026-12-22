// Last updated: 22/12/2026, 14:46:28
1class Solution {
2    public String gcdOfStrings(String str1, String str2) {
3        if (!(str1 + str2).equals(str2 + str1)) {
4            return "";
5        }
6
7        int gcd_len = gcd(str1.length(),str2.length());
8        return str1.substring(0,gcd_len);
9    }
10    public static int gcd(int a, int b){
11        while (b != 0){
12            int temp = a % b;
13            a = b;
14            b = temp;
15        }
16        return a;
17    }
18}