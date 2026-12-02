class Solution {
    public int[] transformArray(int[] nums) {
     int [] parity=new int[nums.length];
     int idx=0;
     for(int i=0;i<nums.length;i++){
        if(nums[i]%2==0){
            parity[idx]=0;
        }
        else if(nums[i]%2==1){
            parity[idx]=1;
        }
        idx++;
     }   
     Arrays.sort(parity);
     return parity;
    }
}