class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {
        int[] prefix=new int[words.length+1];
       for(int i=0;i<words.length;i++) {
            String word= words[i];
            char fir=word.charAt(0);
            char las=word.charAt(word.length()-1);
            boolean valid=isValid(fir) && isValid(las);
            if(valid) {
                prefix[i+1]=prefix[i]+1;
            }else{
                prefix[i+1]=prefix[i];
            }
       }
       int[] ans=new int[queries.length];
       for(int i=0;i<queries.length;i++) {
        int l=queries[i][0];
        int r=queries[i][1];
        ans[i]=prefix[r+1] - prefix[l];
       }
       return ans; 
    }
    private boolean isValid(char ch) {
        return ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u';
    }
}