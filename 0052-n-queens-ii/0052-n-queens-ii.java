class Solution {
    static int[] arr = new int[9];
    static int res ;
    public Solution(){
        res =0;
    }
    public static boolean check(int i, int k, int n){
        for(int j=0;j<k;j++)
            if(arr[j] == i || (Math.abs(j-k)== Math.abs(arr[j] - i))) return false;
        return true;
    }
    public static void NQueens(int k, int n){
        for(int i=0;i<n;i++){
            if(check(i, k, n)){
                arr[k] = i;
                if(k== n-1) res++;
                else NQueens(k+1,n);
            }
        }
    }
    public int totalNQueens(int n) {
        NQueens(0, n);
        return res;
    }
}