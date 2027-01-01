class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int l=0;
        int r=0;
        int sum=0;
        int minArr = nums.length+1;
        while(r<nums.length){
            sum += nums[r];
            while(sum>=target){
                minArr = Math.min(minArr, r-l+1);
                sum -= nums[l];
                l++;
            }
            r++;
        }
        if(minArr == nums.length+1){
            return 0;
        }
    return minArr;
    }
}