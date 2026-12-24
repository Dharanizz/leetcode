class Solution {
    public int firstStableIndex(int[] nums, int k) {
        int max=0;
        int min=0;
        int diff=0;
        for(int i=0;i<nums.length;i++){
            max=findmax(nums,i);
            min=findmin(nums,i);
            diff=max-min;
            if(diff<=k)
                return i;
        }
        return -1;
    }
    public int findmax(int[] nums,int end){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<=end;i++)
            max=Math.max(nums[i],max);
        return max;
    }
    public int findmin(int[] nums,int start){
        int min=Integer.MAX_VALUE;
        for(int i=start;i<nums.length;i++)
            min=Math.min(nums[i],min);
        return min;
    }
}