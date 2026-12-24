class Solution {
    public int firstStableIndex(int[] nums, int k) {
    /*    int max=0;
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
        return min;     */


        int[] maxarr=new int[nums.length];
        int[] minarr=new int[nums.length];
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        int n=nums.length;
        for(int i=0;i<nums.length;i++){
            max=Math.max(max,nums[i]);
            maxarr[i]=max;
        }
        for(int i=nums.length-1;i>=0;i--){
            min=Math.min(min,nums[i]);
            minarr[i]=min;
        }
        int diff=0;
        for(int i=0;i<nums.length;i++){
            diff=maxarr[i]-minarr[i];
            if(diff<=k)
                return i;
        }
        return -1;
    }
}