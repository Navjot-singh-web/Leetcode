class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i: bulbs)
          map.put(i,map.getOrDefault(i,0)+1);
    List<Integer> res= new ArrayList<>();
    for(Map.Entry<Integer,Integer> entry : map.entrySet()){
        if(entry.getValue()%2 != 0)
           res.add(entry.getKey());
      }
      res.sort(null);
      return res;
    }
}