class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> result = new ArrayList<>();
        HashMap<Character, Integer> map = new HashMap();
        HashMap<Character, Integer> map2 = new HashMap();
        for (int i = 0; i < p.length(); i++) {
            map.put(p.charAt(i), map.getOrDefault(p.charAt(i), 0) + 1);
        }
        int j = 0;
        for (int i = 0; i < s.length(); i++) {
            map2.put(s.charAt(i), map2.getOrDefault(s.charAt(i), 0) + 1);
            if (i - j + 1 == p.length()) {
                System.out.println();
                if (map.equals(map2)) {
                    result.add(j);
                }
                if (map2.get(s.charAt(j)) == 1) {
                    map2.remove(s.charAt(j));
                } else {
                    map2.put(s.charAt(j), map2.get(s.charAt(j)) - 1);
                }
                j++;
            }

        }
        return result;
    }
}