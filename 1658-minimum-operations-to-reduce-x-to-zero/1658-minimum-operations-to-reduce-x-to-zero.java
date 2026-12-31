class Solution {
    public int minOperations(int[] nums, int x) {
        HashMap<Integer, Integer> map = new HashMap<>();
            int sum = 0;
            map.put(0, -1);
            for (int i = 0; i < nums.length; i++) {
                sum += nums[i];
                map.put(sum, i);
            }
            if(sum<x){
                return -1;
            }
            int target = sum-x;
            int maxSubArr = Integer.MIN_VALUE;
            sum = 0;
            for (int i = 0; i < nums.length; i++) {
                sum += nums[i];
                if(map.containsKey(sum-target)){
                    maxSubArr = Math.max(i-map.get(sum-target), maxSubArr);
                }
            }
            if(maxSubArr==Integer.MIN_VALUE){
                return -1;
            }
            return nums.length - maxSubArr;
    }
}