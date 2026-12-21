class Solution {
    public int maxScore(String s) {
        int left=0;
        int right=0;
        int zeroes=0;
        int ans=Integer.MIN_VALUE;
        int[] nums=new int[s.length()];
        for(int i=0;i<nums.length;i++){
            nums[i]=s.charAt(i)-'0';
            right+=nums[i];
        }
        for(int j=0;j<nums.length-1;j++){
            left+=nums[j];
            if(nums[j]==0)
                zeroes++;
            ans=Math.max(ans,zeroes+(right-left));
        }
        return ans;
    }
}