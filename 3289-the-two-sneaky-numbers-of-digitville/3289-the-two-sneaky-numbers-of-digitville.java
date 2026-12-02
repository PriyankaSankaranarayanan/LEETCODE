class Solution {
    public int[] getSneakyNumbers(int[] nums) {
     int [] sneak=new int[2];
     Arrays.sort(nums);
     int idx=0;
     for(int i=0;i<nums.length;i++){
        for(int j=i+1;j<nums.length;j++){
            if(nums[i]==nums[j]){
                sneak[idx]=nums[i];
                idx++;
            }
        }
     }  
     return sneak; 
    }
}