class Solution {
    public int mirrorDistance(int n) {
    int rev=0;
    int m=n;
    while(m>0){
        rev=(rev*10)+(m%10);
        m=m/10;
    }  
    return Math.abs(n-rev) ; 
    }
}