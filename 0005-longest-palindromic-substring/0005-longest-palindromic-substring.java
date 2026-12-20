class Solution {
    public String longestPalindrome(String s) {
            String pali="";
            for(int i=0;i<s.length();i++){
                String odd=checking(i,i,s);
                String even=checking(i,i+1,s);
                if(odd.length()>pali.length())
                    pali=odd;
                if(even.length()>pali.length())
                    pali=even;
            }
            return pali;
       }
       public String checking(int l,int r,String s){
            while(l>=0 && r<s.length()){
                if(s.charAt(l)==s.charAt(r)){
                    l--;
                    r++;
                }
                else
                    break;
            }
            return s.substring(l+1,r);
       }
    }