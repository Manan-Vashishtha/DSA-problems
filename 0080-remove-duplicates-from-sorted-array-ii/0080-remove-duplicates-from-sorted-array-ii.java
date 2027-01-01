class Solution {
    public int removeDuplicates(int[] nums) {
        int j =0;
        int dupli=0;
        for(int i=1; i<nums.length; i++){
            if(nums[i] == nums[j]){
                dupli++;
                if(dupli<2){
                    j++;
                    nums[j] = nums[i];
                }
            }else{
                dupli=0;
                j++;
                nums[j] = nums[i];
            }
        }
        return j+1;
    }
}