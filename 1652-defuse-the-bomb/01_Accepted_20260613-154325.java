class Solution {
    public int[] decrypt(int[] code, int k) {
        
        int n=code.length;
        int[] arr=new int[n];

        for (int i=0;i<n;i++) {
            int sum=0;
            if (k>0) {
            for (int step=1;step<=k;step++){
                sum+=code[(i+step)%n];
            }
            }
            if(k<0) {
               for (int st=1;st<=-k;st++){
                sum+=code[(i-st+n)%n];
            }
            }
            if (k==0) {
                sum=0;
            }
            arr[i]=sum;
            }
            return arr;
            }
}