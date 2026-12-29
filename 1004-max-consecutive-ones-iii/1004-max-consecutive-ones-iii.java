class Solution {
    public int longestOnes(int[] nums, int k) {
        int l = 0;
        int r = 0;
        int c = 0;
        int max1 = 0;
        while (r < nums.length) {
            if (nums[r] != 1) {
                c++;
                while (c > k) {
                    if (nums[l] == 0) {
                        c--;
                    }
                    l++;
                }
            }
            r++;
            max1 = Math.max(r - l, max1);
        }
        return max1;
    }
}