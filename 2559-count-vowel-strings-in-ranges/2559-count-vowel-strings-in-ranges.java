class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {
        int[] arr=new int[words.length];
        int[] result=new int[queries.length];
        int sum=0;
        for(int i=0;i<words.length;i++){
            if("aeiou".indexOf(words[i].charAt(0))!=-1 && "aeiou".indexOf(words[i].charAt(words[i].length()-1))!=-1){
                sum++;
            }
            arr[i]=sum;
        }
        for(int i=0;i<queries.length;i++){
            if(queries[i][0]!=0)
                result[i]=arr[queries[i][1]]-arr[queries[i][0]-1];
            else
                result[i]=arr[queries[i][1]];
        }
        return result; 
    }
}