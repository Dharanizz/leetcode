class Solution {
    public long maximumTripletValue(int[] nums) {
        long max=0;
        long temp=0;
        for(int i=0;i<nums.length-2;i++){
            for(int j=i+1;j<nums.length-1;j++){
               for(int z=j+1;z<nums.length;z++){
                    temp=(long)(nums[i]-nums[j])*nums[z];
                    max=Math.max(max,temp);
               }
            }
        }
        return max;
    }
}