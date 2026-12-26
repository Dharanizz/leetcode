class Solution {
    public int[] answerQueries(int[] nums, int[] queries) {
        int[] answer=new int[queries.length];
        int sum=0;
        int[] prefix=new int[nums.length];
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            prefix[i]=sum;
        }
        int low;
        int high;
        int mid;
        for(int i=0;i<queries.length;i++){
            low=0;
            high=prefix.length-1;
            while(low<=high){
                mid=low+(high-low)/2;
                if(prefix[mid]==queries[i]){
                    answer[i]=mid+1;
                    break;
                }
                else if(prefix[mid]<queries[i]){
                    answer[i]=mid+1;
                    low=mid+1;
                }
                else
                    high=mid-1;
            }
        }
        return answer;
    }
}