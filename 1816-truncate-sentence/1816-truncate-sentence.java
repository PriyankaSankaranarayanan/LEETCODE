class Solution {
    public String truncateSentence(String s, int k) {
    String [] splitstring=s.split(" ");
    String result="";
    for(int i=0;i<k-1;i++){
     result+=splitstring[i]+" ";
    }
    result+=splitstring[k-1];
   return result;
    }
}