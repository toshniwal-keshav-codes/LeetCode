class Solution {
    public int numTimesAllBlue(int[] flips) {
        int n = flips.length;
        int sum = 0, count =0, lar=0; 
        for(int i=1;i<=n;i++){
            lar = Math.max(flips[i-1],lar );
            if(lar == i) count++;
        }
        return count;
    }
}