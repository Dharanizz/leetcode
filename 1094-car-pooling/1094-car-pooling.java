class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        int[] diffarr=new int[1001];
        int from;
        int to;
        int sum=0;
        for(int i=0;i<trips.length;i++){
            from=trips[i][1];
            to=trips[i][2];
            diffarr[from]+=trips[i][0];
            diffarr[to]-=trips[i][0];
        }
        for(int i=0;i<diffarr.length;i++){
            sum+=diffarr[i];
            diffarr[i]=sum;
            if(diffarr[i]>capacity)
                return false;
        }
        return true;
    }
}