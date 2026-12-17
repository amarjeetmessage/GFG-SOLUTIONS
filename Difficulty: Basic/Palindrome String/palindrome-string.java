class Solution {
    boolean isPalindrome(String s) {
        // code here
        int n = s.length();
        
        String sb = new StringBuilder(s).reverse().toString();
        
        if(s.equals(sb)) return true;
        else return false;
    }
}