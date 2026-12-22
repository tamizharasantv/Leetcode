class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer>list=new ArrayList<>();
        int scount[]=new int[26];
        int pcount[]=new int[26];
        int k=p.length();
        if(s.length()<p.length()){
            return list;
        }
        for(int right=0;right<k;right++){
            scount[s.charAt(right)-'a']++;
            pcount[p.charAt(right)-'a']++;
        }
        if(Arrays.equals(scount,pcount)){
            list.add(0);
        }
        for( int r=k;r<s.length();r++){
            int remove=s.charAt(r-k);
            int add=s.charAt(r);
            scount[remove-'a']--;
            scount[add-'a']++;
            if(Arrays.equals(scount,pcount)){
                list.add(r-k+1);
            }
        }
        return list;
    }
}