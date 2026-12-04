class Solution {
    public int maxProductDifference(int[] nums) {
     int min=nums[0]*nums[1];
     int max=nums[0]*nums[1];
     for(int i=0;i<nums.length;i++){
        for(int j=i+1;j<nums.length;j++){
            if(nums[i]*nums[j]>max){
                max=nums[i]*nums[j];
            }
            if(nums[i]*nums[j]<min){
                min=nums[i]*nums[j];
            }
        }
     }
     return max-min;   
    }
}