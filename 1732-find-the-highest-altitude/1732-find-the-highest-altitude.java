class Solution {
    public int largestAltitude(int[] gain) {
     int[] highest=new int [gain.length+1];
     highest[0]=0;
     int idx=1, height=0;
     for(int i=0;i<gain.length;i++){
      highest[idx]=gain[i]+height;
      height=highest[idx];
      idx++;
     }  
     Arrays.sort(highest);
     return highest[highest.length-1]; 
    }
}