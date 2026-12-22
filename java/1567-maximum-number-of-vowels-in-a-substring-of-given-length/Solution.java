class Solution {
    public int maxVowels(String s, int k) {
        int count=0;
        for(int i=0;i<k;i++){
            if(isvowel(s.charAt(i))){
                count++;
            }
        }
        int maxvowel=count;
        for(int i=k;i<s.length();i++){
            if(isvowel(s.charAt(i-k))){
                count--;
            }
            if(isvowel(s.charAt(i))){
                count++;
            }
            maxvowel=Math.max(maxvowel,count);
        }
        return maxvowel;
    }
    private boolean isvowel(char c){
        return "aeiou".indexOf(c)!=-1;
    }
}