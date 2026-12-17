class Solution {
    public static String reverseString(String s) {
        // code here
        String sb = new StringBuilder(s).reverse().toString();
        return sb;
    }
}