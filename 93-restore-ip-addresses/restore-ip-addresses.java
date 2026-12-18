class Solution {
    List<String> ans = new ArrayList<>();
    public List<String> restoreIpAddresses(String s) {
        if (s.length() < 4 || s.length() > 12) 
            return ans;
        backtrack(0, s, 0, "");
        return ans;
    }
    public void backtrack(int start, String s, int val, String sb) {
        if (start == s.length() && val == 4) 
        {
            ans.add(sb);
            return;
        }
        if (start >= s.length() || val == 4) 
            return;
        for (int i = start + 1; i <= Math.min(start + 3, s.length()); i++) 
        {
            String part = s.substring(start, i);
            if (part.length() > 1 && part.charAt(0) == '0') 
                break;
            if (Integer.parseInt(part) <= 255) 
            {
                String curr = sb + part;
                if (val < 3)
                    curr += ".";
                backtrack(i, s, val + 1, curr);
            }
        }
    }
}
