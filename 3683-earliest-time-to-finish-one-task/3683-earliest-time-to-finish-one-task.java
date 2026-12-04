class Solution {
    public int earliestTime(int[][] tasks) {
     int idx=0;
     int[]task=new int [tasks.length]; 
     for(int i=0;i<tasks.length;i++){
        task[idx]=0;
        for(int j=0;j<tasks[i].length;j++){
        task[idx]+=tasks[i][j];
        }
        idx++;
     }  
     Arrays.sort(task);
     return task[0]; 
    }
}