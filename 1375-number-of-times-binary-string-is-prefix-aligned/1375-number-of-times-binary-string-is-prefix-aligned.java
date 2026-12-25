class Solution {
    public int numTimesAllBlue(int[] flips) {
        int n = flips.length;
        int sum = 0, count =0, intSum=0; 
        for(int i=1;i<=n;i++){
            sum+= i;
            intSum+= flips[i-1];
            if(sum == intSum) count++;
        }
        return count;
    }
}