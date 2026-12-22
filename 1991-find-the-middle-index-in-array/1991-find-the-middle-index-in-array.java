class Solution {
    public int findMiddleIndex(int[] nums) {
        int right=0;
        for(int i:nums)
            right+=i;
        int left=0;
        for(int j=0;j<nums.length;j++){
            right-=nums[j];
            if(left==right)
                return j;
            else
                left+=nums[j];
        }
        return -1;
    }
}