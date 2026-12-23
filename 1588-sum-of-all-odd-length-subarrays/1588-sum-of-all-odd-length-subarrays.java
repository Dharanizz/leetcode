class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int[] sum=new int[arr.length];
        int count=0;
        for(int i=0;i<arr.length;i++){
            count+=arr[i];
            sum[i]=count;
        }
        int length=0;
        int ans=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                length=j-i+1;
                if(length%2!=0){
                    if(i!=0)
                        ans+=(sum[j]-sum[i-1]);  
                    else
                        ans+=sum[j];                      
                }
            }
        }
        return ans;
    }
}