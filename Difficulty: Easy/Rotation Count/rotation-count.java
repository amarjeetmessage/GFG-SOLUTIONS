class Solution {
    public int findKRotation(int arr[]) {
        // code here
        int n = arr.length;
        if(n == 1) return 0;
        for(int i = 0; i<n-1; i++){
            if(arr[i] > arr[i+1]){
                return i+1;
            }
        }
        return 0;
    }
}