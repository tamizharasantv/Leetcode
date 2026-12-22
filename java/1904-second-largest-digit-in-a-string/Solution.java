class Solution {
    public int secondHighest(String s) {
        int largest=Integer.MIN_VALUE;
        int seclargest=Integer.MIN_VALUE;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
                int digit=c-'0';
                if(digit>largest){
                   seclargest=largest;
                   largest=digit;
                }
                else if(digit<largest && digit>seclargest){
                    seclargest=digit;
                }
            }
        }
        if(seclargest==Integer.MIN_VALUE){
            return -1;
        }
        return seclargest;
    }
}