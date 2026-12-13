class Solution {
    public int maxProduct(int n) {
        String str = Integer.toString(n);
        int len = str.length();
        int[] dig= new int[len];
        for (int i=0;i<len;i++) {
            dig[i] = Character.getNumericValue(str.charAt(i));
        }
        int max = 0;
        for (int i = 0; i < len; i++) {
            for (int j = i + 1; j < len; j++) {
                int current= dig[i]*dig[j];
                if (current> max) {
                    max = current;
                }
            }
        }
        return max;
    }
}
