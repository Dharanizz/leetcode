class Solution {
    public int subarraySum(int[] nums) {
        int runningsum=0;
        int[] prefix=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            runningsum+=nums[i];
            prefix[i]=runningsum;
        }
        int sum=0;
        int start=0;
        for(int i=0;i<nums.length;i++){
            start=Math.max(0,i-nums[i]);
            if(start==0)
                sum+=prefix[i];
            else
                sum+=prefix[i]-prefix[start-1];
        }
        return sum;
    }
}