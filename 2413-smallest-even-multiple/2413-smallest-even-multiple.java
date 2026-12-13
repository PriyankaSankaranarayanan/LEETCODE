class Solution {
    public int smallestEvenMultiple(int n) {
    int min=n*2;
    int i=n*2;
    while(i>=1){
        if(i%n==0&&i%2==0){
            if(i<min){
                min=i;
            }
        }
        i--;
    } 
    return min;   
    }
}