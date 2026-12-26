class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> l = new LinkedList<>();
        boolean[] arr = new boolean[100];
        Arrays.fill(arr, false);
        for(int x: bulbs)
            arr[x-1] = !arr[x-1];
        for(int i=0;i<100;i++)
            if(arr[i]) l.add(i+1);
        return l;
    }
}