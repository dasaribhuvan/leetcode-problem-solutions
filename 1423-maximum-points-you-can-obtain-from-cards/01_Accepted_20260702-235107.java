class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int csum=0;
        for(int i=0;i<k;i++) {
            csum+=cardPoints[i];
        }
        int max=csum;
        int l=k-1;
        int r=cardPoints.length-1;
        while(l>=0) {
            csum-=cardPoints[l];
            csum+=cardPoints[r];
            max=Math.max(max,csum);
            l--;
            r--;
        }
    return max;
    }
}