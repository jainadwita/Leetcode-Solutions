class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(); // used as a stack

        for (char c : s.toCharArray()) {
            int n = sb.length();
            if (n > 0) {
                int diff = (c - sb.charAt(n - 1) + 26) % 26;
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(n - 1); // remove the pair
                    continue;
                }
            }
            sb.append(c);
        }

        return sb.toString();
    }
}