class Solution {
    public int countValidSelections(int[] nums) {
            int left=0;
            int right=0;
            int sum=0;
            int ans=0;
            int mid;
            int[] prefix=new int[nums.length];
            for(int i=0;i<nums.length;i++){
                sum+=nums[i];
                prefix[i]=sum;
            }
            for(int i=0;i<nums.length;i++){
                if(nums[i]==0){
                    left=prefix[i];
                    right=prefix[nums.length-1]-prefix[i];
                    if(Math.abs(left-right)==0)
                        ans+=2;
                    else if(Math.abs(left-right)==1)
                        ans+=1;
                }
            }
            
            return ans;
    }
}