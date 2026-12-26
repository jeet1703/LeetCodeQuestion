class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer,Integer> mp = new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            mp.put(bulbs.get(i),mp.getOrDefault(bulbs.get(i),0)+1);
        }
        List<Integer> ans = new ArrayList<>();
        for(Map.Entry<Integer,Integer> m : mp.entrySet()){
            if(m.getValue()%2 != 0){
                ans.add(m.getKey());
            }
        }
        ans.sort(null);
        return ans;
    }
}