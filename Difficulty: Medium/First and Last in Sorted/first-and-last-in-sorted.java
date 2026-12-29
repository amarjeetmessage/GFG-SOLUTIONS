class Solution {
    ArrayList<Integer> find(int arr[], int x) {
        // code here
        ArrayList<Integer> list = new ArrayList<>();
        int n = arr.length;
        
        for(int i = 0; i<n; i++){
            if(arr[i] == x){
                list.add(i);
                break;
            }
        }
        for(int j = n-1; j>= 0; j--){
            if(arr[j] == x){
                list.add(j);
                break;
            }
        }
        if(list.size() < 2){
            ArrayList<Integer> list0 = new ArrayList<>();
            list0.add(-1);
            list0.add(-1);
            return list0;
        }else{
            return list;
        }
        
    }
}
