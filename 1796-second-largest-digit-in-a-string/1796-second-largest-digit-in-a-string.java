class Solution {
    public int secondHighest(String s) {
        int first =-1, second =-1;
        for(char ch : s.toCharArray())
            if(Character.isDigit(ch)){
                int x = ch - '0';
                if(x>first) {
                    second = first;
                    first = x;
                }
                if(second<x && first != x) second =x;
                
            }
        // if(set.size() <2)return -1;
        // set.remove(set.last());
        return second;
        
        
    }
}