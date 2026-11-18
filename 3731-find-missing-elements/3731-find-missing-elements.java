class Solution {
    public List<Integer> findMissingElements(int[] nums) {
    List<Integer> nums2=new ArrayList<>();
    Arrays.sort(nums);
    int small=nums[0];
    int large=nums[nums.length-1];
    for(int i=0;i<nums.length;i++){
        if(small>large){ break;}
        while(small<nums[i]){
        nums2.add(small);
        small++;
        }
        small++;
    }  
    return nums2;  
    }
}