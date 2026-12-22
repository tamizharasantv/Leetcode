class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()>s2.length()){
            return false;
        }
        int s1count[]=new int[26];
        int windowcount[]=new int[26];
        int k=s1.length();
        for(int i=0;i<k;i++){
            s1count[s1.charAt(i)-'a']++;
            windowcount[s2.charAt(i)-'a']++;
        }
        if(Arrays.equals(s1count,windowcount)){
            return true;
        }
        for(int j=k;j<s2.length();j++){
            char remove=s2.charAt(j-k);
            char add=s2.charAt(j);
            windowcount[remove-'a']--;
            windowcount[add-'a']++;
            if(Arrays.equals(s1count,windowcount)){
                return true;
            }
        }
        return false;
    }
}