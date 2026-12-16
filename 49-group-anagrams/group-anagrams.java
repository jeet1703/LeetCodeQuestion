class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> mp = new HashMap<>();
        List<List<String>> ans = new ArrayList<>();
        int n = strs.length;
        for(int i =0;i<n;i++){
            char[] s = strs[i].toCharArray();
            Arrays.sort(s);
            String key = new String(s);
            if(mp.containsKey(key)){
                List<String> temp = mp.get(key);
                temp.add(strs[i]);
                mp.put(key,temp);
            }else{
                List<String> temp = new ArrayList<>();
                temp.add(strs[i]);
                mp.put(key,temp);
            }
        }   
        mp.forEach((key,value) -> ans.add(value));
        return ans;

    }
}