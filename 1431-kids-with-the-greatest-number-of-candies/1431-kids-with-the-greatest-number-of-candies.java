class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        ArrayList <Boolean> result=new ArrayList<>();
        int [] nums=Arrays.copyOf(candies, candies.length);
        Arrays.sort(nums);
     for(int i=0;i<candies.length;i++){
     if(candies[i]+extraCandies>=nums[candies.length-1]){
        result.add(true);
     }
     else{
        result.add(false);
     }
     }  
     return result; 
    }
}