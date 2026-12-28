class Solution {
    public int characterReplacement(String s, int k) {
        HashMap<Character, Integer> map = new HashMap<>();
        int r = 0;
        int l = 0;
        int maxWin = 0;
        int maxFreq = 0;
        while (r<s.length()) {
            map.put(s.charAt(r), map.getOrDefault(s.charAt(r), 0)+1);
            maxFreq = Math.max(maxFreq, map.get(s.charAt(r)));
                while ((r-l+1) - maxFreq>k) {
                        map.put(s.charAt(l), map.get(s.charAt(l))-1);
                    l++;
                }
            maxWin = Math.max(maxWin, r-l+1);
            r++;
        }
        return maxWin;
    }
}