class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int[] prefix=new int[nums.size()];
        int runningsum=0;
        for(int i=0;i<nums.size();i++){
            runningsum+=nums.get(i);
            prefix[i]=runningsum;
        }
        int length=0;
        int sum=0;
        int min=Integer.MAX_VALUE;
        int count=0;
        for(int i=0;i<nums.size();i++){
            for(int j=i;j<nums.size();j++){
                length=j-i+1;
                if(length>=l && length<=r){
                    if(i==0)
                        sum=prefix[j];
                    else
                        sum=prefix[j]-prefix[i-1];
                    if(sum>0){
                        min=Math.min(sum,min);
                        count++;
                    }
                }
            }
        }
        if(count==0)
            return -1;
        return min;
    }
}