class Solution {
    public boolean scoreBalance(String s) {
        int[] arr=new int[s.length()];
        int right=0;
        for(int i=0;i<s.length();i++){
            arr[i]=s.charAt(i)-96;      // or use s.charAt(i)-'a'+1;
            right+=s.charAt(i)-96;
        }
        int left=0;
        for(int i=0;i<s.length()-1;i++){
            left+=arr[i];
            right-=arr[i];
            if(left==right)
                return true;
        }
        return false;
    }
}