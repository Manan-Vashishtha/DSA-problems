class Solution {
    public int removeDuplicates(int[] nums) {
        int l = 0;
        int r= 1;
        int dupli = 0;
            while (r<nums.length) {
                if(nums[l] == nums[r]){
                    dupli++;
                    if(dupli < 2){
                        l++;
                        nums[l] = nums[r];
                    }
                }else{
                    dupli = 0;
                    l++;
                    nums[l] = nums[r];
                }
                r++;
            }
            return l+1;
    }
}