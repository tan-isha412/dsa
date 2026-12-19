class Solution {
    public int minExtraChar(String s, String[] dictionary) {
        Set<String> dictSet = new HashSet<>(Arrays.asList(dictionary));
        int[] dp = new int[s.length() + 1];
        dp[0] = 0;
        for (int i = 0; i < s.length(); i++) 
            dp[i + 1] = contains(dictSet, s, i, dp);
        return dp[s.length()];
    }
    public int contains(Set<String> dictSet, String s, int end, int[] dp) {
        int minExtra = dp[end] + 1;
        for (int k = 0; k <= end; k++) {
            if (dictSet.contains(s.substring(k, end + 1))) {
                minExtra = Math.min(minExtra, dp[k]);
            }
        }

        return minExtra;
    }
}
