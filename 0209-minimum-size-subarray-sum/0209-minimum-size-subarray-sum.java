class Solution {
    public int minSubArrayLen(int target, int[] nums) {
            int sum=nums[0];
            int ans=Integer.MAX_VALUE;
            int left=0,right=0;
            while(left<nums.length && right<nums.length){
                if(sum>=target){
                    ans=Math.min(ans,(right-left+1));
                    sum-=nums[left];
                    left++;
                }
                else if(sum<target){
                    right++;
                    if(right<nums.length)
                        sum+=nums[right];
                    else 
                        break;
                } 
            }
            if(ans==Integer.MAX_VALUE)
                return 0;
            return ans;
    }
}