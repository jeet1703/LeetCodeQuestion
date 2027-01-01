/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
       int s = 1, e = n;
       int ans = n;
       while(s<=e){
        int mid = s+(e-s)/2;
        System.out.println("mid is " + mid );
        if(isBadVersion(mid)){
            ans=Math.min(mid,ans);
            e=mid-1;
        }else{
            s=mid+1;
        }
        
       }
       return ans;
    }
}