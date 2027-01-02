class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int count=0;
        int cursum=0;
        Map<Integer,Integer>map=new HashMap<>();
        map.put(0,1);
        int rem=0;
        for(int i=0;i<nums.length;i++){
            cursum+=nums[i];
            rem=cursum%k;
            if(rem<0)
                rem+=k;
            if(map.containsKey(rem))
                count+=map.get(rem);
            map.put(rem,map.getOrDefault(rem,0)+1);
        }
        return count;
    }
}