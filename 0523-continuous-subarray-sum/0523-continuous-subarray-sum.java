class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,-1);
        int cursum=0;
        for(int i=0;i<nums.length;i++){
            cursum+=nums[i];
            if(map.containsKey(cursum%k)){
                if(i-map.get(cursum%k)>1)
                    return true;
            }
            else
                map.put(cursum%k,i);
        }
        return false;
    }
}