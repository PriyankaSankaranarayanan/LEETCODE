class Solution {
    public int maxProduct(int[] nums) {
    int max=0,k=0,l=0;
    for(int i=0;i<nums.length;i++){
        for(int j=i+1;j<nums.length;j++){
            if (nums[i]*nums[j]>max){
                max=nums[i]*nums[j];
                k=i;
                l=j;
            }
        }
    }
    return ((nums[k]-1)*(nums[l]-1));
    }
}