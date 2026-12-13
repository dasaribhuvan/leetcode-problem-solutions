class Solution {
    public int[] arrayRankTransform(int[] arr) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int index=1;
         int[] res=new int[arr.length];
         for(int i=0;i<arr.length;i++) {
            res[i]=arr[i];
         }
        Arrays.sort(arr);
        for(int num : arr) {
            if (map.containsKey(num)) {
                continue;
            } else {
                map.put(num,index);
                index+=1;
            }
        }
        for(int i=0;i<res.length;i++) {
            if (map.containsKey(res[i])) {
                arr[i]=map.get(res[i]);
            }
        }
        return arr;
    }
}