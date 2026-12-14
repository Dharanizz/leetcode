class Solution {
    public int removeDuplicates(int[] nums) {
        //two pointers technique
        int left = 0,right=0;
        if(nums.length>1)
            right = left+1;
        else 
            return nums[left]; 
        int temp=0;
        while(right < nums.length){
                if(nums[left] == nums[right] || nums[left] > nums[right])
                    right++;
                else if(nums[left] != nums[right] && nums[left] < nums[right]){
                   temp = nums[left+1];
                   nums[left+1]=nums[right];
                   nums[right]=temp;
                   left++;
                   right=left+1;
                }
        }
        return left+1;
    }
}