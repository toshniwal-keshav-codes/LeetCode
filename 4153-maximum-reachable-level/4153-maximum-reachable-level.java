class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int time =0;
        while(x<70 && time+fastRate <=t ){
            x++;
            time+=fastRate;
        }
        while(x <100 && time+slowRate<= t){
            x++;
            time+=slowRate;
        }
        return x;
    }
}