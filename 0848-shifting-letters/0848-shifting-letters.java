class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        char[] res = s.toCharArray();
        long sum =0;
        for(int i= s.length() -1;i>=0;i--){
            sum+= shifts[i];
            res[i] =(char) ('a' + ( (res[i]-'a' + sum)%26 ));
        }
        return new String(res);
    }
}