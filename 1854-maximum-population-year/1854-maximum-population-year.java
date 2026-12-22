class Solution {
    public int maximumPopulation(int[][] logs) {
        int[] count=new int[101];
        for(int i=0;i<logs.length;i++){
            count[logs[i][0]-1950]++;
            count[logs[i][1]-1950]--;
        }
        int p=0;
        int max=0;
        int ans=logs[0][0];
        for(int j=0;j<count.length;j++){
            p+=count[j];
            if(p>max){
                max=p;
                ans=j+1950;
            }
        }
        return ans;
    }
}