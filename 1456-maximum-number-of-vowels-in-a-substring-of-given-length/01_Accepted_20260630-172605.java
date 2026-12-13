class Solution {
    public int maxVowels(String s, int k) {
        int vowel=0;
        int l=0;
        int max=0;
        for(int r=0;r<s.length();r++) {
            if(isVowel(s.charAt(r))) {
                vowel++;
            }
            while(r-l+1==k) {
                max=Math.max(max,vowel);
                if(isVowel(s.charAt(l))) {
                    vowel--;
                }
                l++;
            }
            
        }
        
        return max;
    }
    private boolean isVowel(char ch) {
        return "aeiouAEIOU".indexOf(ch) != -1;
    }
}