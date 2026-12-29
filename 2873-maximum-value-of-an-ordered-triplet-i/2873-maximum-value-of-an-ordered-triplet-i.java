class Solution {
    public long maximumTripletValue(int[] nums) {
            long max=nums[0];
            long diff=0;
            long ans=0;
            long temp1=0;
            long temp2=0;
            int i=1;
            while(i<nums.length){  
                temp2=diff*nums[i];
                ans=Math.max(temp2,ans);
                temp1=max-nums[i];
                diff=Math.max(temp1,diff);
                max=Math.max(max,nums[i++]);
            }
            return ans;
    }
}