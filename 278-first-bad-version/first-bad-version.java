/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        // int bad_version=Integer.MAX_VALUE;
        int si=1;
        int ei=n;
        while(si<ei){
            int mid=si+(ei-si)/2;
            if(isBadVersion(mid)){
                ei=mid;
            }
            else{
                si=mid+1;
            }
        }
        // for(int i=1;i<=n;i++){
        //     if(isBadVersion(i)==true){
        //         bad_version=Math.min(bad_version,i);
        //     }
        // }
        return si;
    }
}