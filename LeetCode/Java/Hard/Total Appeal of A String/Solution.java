class Solution {
    public long appealSum(String s) {

        int last[] = new int[26];

        for(int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        long curr = 0;
        long ans = 0;

        for(int i = 0; i < s.length(); i++) {

            int ch = s.charAt(i) - 'a';

            curr += i - last[ch];

            last[ch] = i;

            ans += curr;
        }

        return ans;
    }
}