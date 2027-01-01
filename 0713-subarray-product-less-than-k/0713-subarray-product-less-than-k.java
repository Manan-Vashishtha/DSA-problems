class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int x) {
        if(x<=1){
            return 0;
        }
        int subArr = 0;
            int prod = 1;
            int j=0;
            
            for(int i=0; i<nums.length; i++){
                prod *= nums[i];

                while(prod >= x){
                    prod /= nums[j];
                    j++;
                }
                subArr += i-j+1;
            }
            
            return subArr;
    }
}