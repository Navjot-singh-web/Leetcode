class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new LinkedHashMap<>();
        for(String ch: arr){
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        List<Map.Entry<String,Integer>> ls = new ArrayList<>(map.entrySet());
        ls.sort((a, b) -> a.getValue().compareTo(b.getValue()));
        if(k<=ls.size() && ls.get(k-1).getValue()==1)
        return ls.get(k-1).getKey();
        return "";
    }
}