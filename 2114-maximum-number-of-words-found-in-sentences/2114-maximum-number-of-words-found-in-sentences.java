class Solution {
    public int mostWordsFound(String[] sentences) {
     int max=0;
     for(String sentence:sentences){
        String[] word=sentence.split(" ");
        if(word.length>max){
            max=word.length;
        }
     } 
     return max;  
    }
}