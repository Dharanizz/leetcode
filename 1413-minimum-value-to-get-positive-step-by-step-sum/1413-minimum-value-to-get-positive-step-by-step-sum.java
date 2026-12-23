class Solution {
    public int minStartValue(int[] nums) {
        int sum=0;
        for(int i=1;i<10000;i++){
            sum=suminte(nums,i);
            if(sum==0)
                return i;
        }
        return 1;
    }
    public int suminte(int[] arr,int j){
        int sum=j;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(sum<=0)
                return -1;
        }
        return 0;
    }
}