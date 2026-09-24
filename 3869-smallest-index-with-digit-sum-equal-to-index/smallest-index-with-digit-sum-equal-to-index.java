class Solution {
    public int solve(int a){
        int ans =0;
        while(a>0){
            ans+=a%10;
            a=a/10;
        }
        return ans;
    }
    public int smallestIndex(int[] nums) {
        int n = nums.length;
        for(int i =0;i<n;i++){
            if(i == solve(nums[i])){
                return i;
            }
        }
        return -1;
    }
}