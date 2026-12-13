class Solution {
    public String frequencySort(String s) {
        Map<Character,Integer> map=new HashMap<>();
        for(char ch: s.toCharArray()) {
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        List<Map.Entry<Character,Integer>> list=new ArrayList<>(map.entrySet());
        list.sort((a,b) -> b.getValue().compareTo(a.getValue()));
        StringBuilder str=new StringBuilder();
        for(Map.Entry<Character,Integer> entry : list) {
            str.append(String.valueOf(entry.getKey()).repeat(entry.getValue()));
        }
        return str.toString();

    }
}