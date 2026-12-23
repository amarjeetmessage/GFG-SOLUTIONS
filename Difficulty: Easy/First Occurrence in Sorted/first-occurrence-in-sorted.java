class Solution {
    public int firstSearch(int[] arr, int k) {
        // Code Here
        int s = 0;
        int e = arr.length -1;
        
        while(s <= e) {
            int mid = s + (e - s) / 2;
            
            if(arr[mid] == k ){
                if(mid == 0 || arr[mid] != arr[mid-1]){
                    return mid;
                }
                e = mid -1;
            }
    
            
            else if(arr[mid] <= k) {
                s = mid + 1;
            }
            else{
                e = mid - 1;
            }
        }
        return -1;
    }
}