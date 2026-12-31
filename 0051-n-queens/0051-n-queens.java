
class Solution {
    static int[] arr = new int[9];
    static List<List<String>> res;
    Solution(){
        res = new ArrayList<>();
    }
    public static void print(int n){
        List<String> str = new ArrayList<>();
        for(int i=0;i<n;i++){
            StringBuilder s = new StringBuilder();
            for(int j=0;j<arr[i];j++) s.append(".");
            s.append("Q");
            for(int j= arr[i]+1;j<n;j++) s.append(".");
            str.add(s.toString());
        }
        res.add(str);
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
                if(k== n-1) print(n);
                else NQueens(k+1,n);
            }
        }
    }
    public List<List<String>> solveNQueens(int n) {
        NQueens(0, n);
        return res;
    }
}