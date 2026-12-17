class Solution {
    public int maxVowels(String s, int k) {
        int l = 0;
        int r = 0;
        int maxCount = -1;
        int count = 0;
        Set<Character> vowels = Set.of('a', 'e', 'i', 'o', 'u');
        while(r < s.length()) {
            if(vowels.contains(s.charAt(r))) count++;
            r++;
            if(r - l == k) {
                maxCount = Math.max(maxCount, count);
                if(vowels.contains(s.charAt(l))) count--;
                l++;
            }
        }
        return maxCount;
    }
}