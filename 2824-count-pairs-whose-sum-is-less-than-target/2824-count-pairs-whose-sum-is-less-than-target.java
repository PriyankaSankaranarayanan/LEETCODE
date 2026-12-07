class Solution {
    public int countPairs(List<Integer> nums, int target) {
    int count=0;
    for (int i=0;i<nums.size();i++){
        int left=nums.get(i);
        for(int j=i+1;j<nums.size();j++){
            int right=nums.get(j);
            if(left+right< target) count++;
        }
    } 
    return count;  
    }
}