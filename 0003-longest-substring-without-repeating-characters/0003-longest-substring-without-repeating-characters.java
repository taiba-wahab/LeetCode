class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l = 0;
        int r = 0;
        int maxLen = Integer.MIN_VALUE;
        HashSet<Character> set = new HashSet<>();
        if(s.length() == 0) return 0;
        while(r < s.length()) {
            while(set.contains(s.charAt(r))) {
                set.remove(s.charAt(l));
                l++;
            }
            maxLen = Math.max(maxLen, (r - l + 1));
            set.add(s.charAt(r));
            r++;
        }
        return maxLen;
    }
}