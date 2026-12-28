class Solution {
    public int numberOfPoints(List<List<Integer>> nums) {
        int max=0;
        int count=0;
        int[][] arr=new int[nums.size()][2];
        for(int i=0;i<nums.size();i++){
            arr[i][0]=nums.get(i).get(0);
            arr[i][1]=nums.get(i).get(1);
        }
        for(int[] i:arr)
            max=Math.max(max,i[1]);
        int[] prefix=new int[max+1];
        for(int[] i:arr){
            prefix[i[0]-1]++;
            prefix[i[1]]--;
        }
        for(int i=0;i<=max;i++){
            if(i!=0) 
                prefix[i]+=prefix[i-1];
            if(prefix[i]!=0)
                count++;
        }
        return count;
    }
}