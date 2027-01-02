class Solution {
    public long findPermutationDifference(String s, String t) {
        List<Integer>[] l = new ArrayList[26];
        for(int i=0;i<26;i++) l[i] = new ArrayList<>();
        for(int i=0;i<s.length();i++)
            l[(int) (s.charAt(i) - 'a')].add(i);
        long ans =0;
        int[] count = new int[26];
        Arrays.fill(count, 0);
        for(int i=0;i<t.length();i++){
            int k = t.charAt(i) - 'a';
            int j = l[k].get(count[k]++);
            ans+= Math.abs(i-j);
        }
        return ans;
    }
}