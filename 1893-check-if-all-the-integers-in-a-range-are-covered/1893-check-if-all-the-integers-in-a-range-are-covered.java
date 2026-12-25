class Solution {
    public boolean isCovered(int[][] ranges, int left, int right) {
        int count=0;
        int[] arr=new int[52];
        int[] prefix=new int[52];
        int sum=0;
        for(int i=0;i<ranges.length;i++){
            arr[ranges[i][0]]++;
            arr[ranges[i][1]+1]--;
        }
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            prefix[i]=sum;
        }
        for(int i=left;i<=right;i++){
            if(prefix[i]==0)
                return false;
        }
        return true;
    }
}