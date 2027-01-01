class Solution {
    public int lengthOfLongestSubstring(String s) {
        int start =0;
        int e=0;
        int n = s.length();
        Set<Character> seen = new HashSet<>();
        int ans = 0;
        while(e<n){
            while(seen.contains(s.charAt(e))){
                seen.remove(s.charAt(start));
                start++;
            }
            ans = Math.max(ans,e-start+1);
            seen.add(s.charAt(e));
            e++;
        }
        return ans;
    }
}