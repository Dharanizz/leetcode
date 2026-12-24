class Solution {
    public int pivotInteger(int n) {
        int right=(n*(n+1)/2);
        int left=0;
        for(int i=1;i<=n;i++){
            right-=i;
            if(left==right){
                return i;
            }
            left+=i;
        }
        return -1;
    }
}