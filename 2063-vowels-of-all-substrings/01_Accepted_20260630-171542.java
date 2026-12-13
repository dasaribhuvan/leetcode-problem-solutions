class Solution {
    public long countVowels(String word) {
        long vc=0;
        for(int i=0;i<word.length();i++) {
            if(isVowel(word.charAt(i))) {
                vc+=(long)(i+1)*(word.length()-i);
            }
        }
        return vc;

    }
    private boolean isVowel(char ch) {
        return "aeiouAEIOU".indexOf(ch) != -1;
    }
}