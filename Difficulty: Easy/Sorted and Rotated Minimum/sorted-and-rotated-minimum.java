class Solution {
    public int findMin(int[] arr) {
        // code here
        int n = arr.length;
        int output = Integer.MAX_VALUE;
        for(int i = 0; i<n; i++) {
            int a = arr[i];
            if(a < output) {
                output = a;
            }
        }
        
        return output;
    }
}
