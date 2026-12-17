class Solution {
    public boolean isPalinSent(String s) {

        s = s.toLowerCase();
        s = s.replaceAll("[^a-z0-9]", "");

        String sb = new StringBuilder(s).reverse().toString();

        return s.equals(sb);
    }
}