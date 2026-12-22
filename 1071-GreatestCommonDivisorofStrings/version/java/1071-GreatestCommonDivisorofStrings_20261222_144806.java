// Last updated: 22/12/2026, 14:48:06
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
11        if (b == 0){
12            return a;
13        }
14        return gcd(b, a%b);
15    }
16}