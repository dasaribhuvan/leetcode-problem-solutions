class Solution {
    public int prefixCount(String[] wordsArray, String pref) {
        int count=0;
        for(String word : wordsArray) {
            if (word.startsWith(pref)) {
                count++;
            }         
        }
        return count;
    }
    public static void main (String[] args){
        String [] wordsArray={"pay","attention","practice","attend"};
        String pref="at";
        Solution sc=new Solution();
        System.out.println(sc.prefixCount(wordsArray,pref));
    }
}