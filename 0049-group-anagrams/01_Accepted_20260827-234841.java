class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
       Map<String,List<String>> map=new HashMap<>();
       for(String s:strs) {
        char[] arr=s.toCharArray();
        Arrays.sort(arr);
        String sc=new String(arr);
        if(!map.containsKey(sc)) {
            map.put(sc,new ArrayList<>());
        }
        map.get(sc).add(s);
       }
       return new ArrayList<>(map.values());
    }
}