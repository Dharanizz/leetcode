class Solution {
    public int countPartitions(int[] nums) {
            int right=0;
            for(int i:nums){
                right+=i;
            }
            int left=0;
            int diff=0;
            int count=0;
            for(int i=0;i<nums.length-1;i++){
                left+=nums[i];
                right-=nums[i];
                diff=Math.abs(left-right);
                if(diff%2==0)
                    count++;
            }
            return count;
    }
}