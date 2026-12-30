class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> mp = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            mp.put(arr[i],mp.getOrDefault(arr[i],0)+1);
        }
        List<String> ans = new ArrayList<>();
        for(String s: arr){
            if(mp.get(s) == 1){
                k--;
                if(k==0)return s;
            }
        }
        return "";
    }
}