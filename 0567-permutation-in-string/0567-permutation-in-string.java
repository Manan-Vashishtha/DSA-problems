class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();
        for (int i = 0; i < s1.length(); i++) {
            map1.put(s1.charAt(i), map1.getOrDefault(s1.charAt(i), 0) + 1);
            map2.put(s2.charAt(i), map2.getOrDefault(s2.charAt(i), 0) + 1);

        }
        if (map1.equals(map2)) {
            return true;
        }
        int k = s1.length();
        int l = 0;
        for (int i = k; i < s2.length(); i++) {
            if (map2.get(s2.charAt(l)) == 1) {
                    map2.remove(s2.charAt(l));
                } else {
                    map2.put(s2.charAt(l), map2.get(s2.charAt(l)) - 1);
                }
                l++;
            map2.put(s2.charAt(i), map2.getOrDefault(s2.charAt(i), 0) + 1);
            if (map1.equals(map2)) {
                return true;  
            } 
        }
        return false;
    }
}