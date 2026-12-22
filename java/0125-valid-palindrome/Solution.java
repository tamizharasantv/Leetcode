class Solution {
    public boolean isPalindrome(String s){ 
        String reverse="";
        s=s.toLowerCase();
        s=s.replaceAll("[^a-z0-9]","");
        for(int i=s.length()-1;i>=0;i--){
            reverse+=s.charAt(i);
        }
        if(s.equals(reverse)){
            return true;
        }
        else{
            return false;
        }
    }
}