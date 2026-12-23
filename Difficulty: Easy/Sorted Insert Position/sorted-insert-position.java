class Solution {
    public int searchInsertK(int arr[], int k) {
        // code here
        int n = arr.length;
        if(arr[0] >= k) return 0;
        for(int i = 1; i<n; i++){
            if(arr[i] == k){
                return i;
            }else if( arr[i] > k && arr[i-1] < k){
                return i;
            }
            
        }
        return n;
    }
};

// class Solution {
//     public int searchInsertK(int arr[], int k) {
//         // code here
//         int n = arr.length;
//         int s = 0;
//         int e = n - 1;
        
//         while(s >= e) {
//             int mid = s + (e - s) / 2;
//             if(arr[mid] == k) {
//                 return mid;
//             }
//             if(arr[mid] < k) {
//                 e = mid -1;
//             }else{
//                 s = mid + 1;
//             }
//         }
//         return n;
//     }
// };