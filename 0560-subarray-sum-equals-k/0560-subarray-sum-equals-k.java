class Solution {
    public int subarraySum(int[] nums, int k) {
        int count=0;
        int cursum=0;
        int diff=0;
        Map<Integer,Integer>map=new HashMap<>();
        map.put(0,1);
        for(int i=0;i<nums.length;i++){
            cursum+=nums[i];
            diff=cursum-k;
            if(map.containsKey(diff))
                count+=map.get(diff);
            if(!map.containsKey(cursum))
                map.put(cursum,1);
            else
                map.put(cursum,map.get(cursum)+1);
          //  map.put(cursum,map.getOrDefault(cursum,0)+1);
        }
        return count;
    }
}