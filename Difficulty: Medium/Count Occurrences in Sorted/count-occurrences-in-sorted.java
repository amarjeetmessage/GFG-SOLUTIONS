class Solution {
    int countFreq(int[] arr, int target) {
        // code here
        
        int n = arr.length;
        int a = -1;
        int b = -1;
        for(int i = 0; i<n; i++){
            if(arr[i] == target){
                a = i;
                break;
            }
        }
        if(a == -1) return 0;
        for(int j = n-1; j>= 0; j--){
            if(arr[j] == target){
                b = j;
                break;
            }
        }
        return b - a + 1;
        
        
    }
}
