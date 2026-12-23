class Solution {
    public int totalFruit(int[] num) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int j = 0;
        int currT = 0;
        int maxT = 0;
        for (int i = 0; i < num.length; i++) {
            map.put(num[i], map.getOrDefault(num[i], 0) + 1);
            while (map.size() > 2) {
                if (map.get(num[j]) == 1) {
                    map.remove(num[j]);
                } else {
                    map.put(num[j], map.get(num[j]) - 1);
                }
                j++;
            }
            currT = i - j + 1;
            maxT = Math.max(maxT, currT);
        }
        return maxT;
    }
}