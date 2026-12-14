class Solution {
    public String longestCommonPrefix(String[] strs) {
        String firstString = strs[0];
        int commonPrefixLength = firstString.length();

        for (int stringIndex = 1; stringIndex < strs.length; stringIndex++) {
            int comparisonLength = Math.min(
                firstString.length(), strs[stringIndex].length()
            );

            int charIndex = 0;
            int matchingLength = 0;

            while (charIndex < comparisonLength) {
                if (firstString.charAt(charIndex) == strs[stringIndex].charAt(charIndex)) {
                    matchingLength++;
                    charIndex++;
                } else {
                    break;
                }
            }

            commonPrefixLength = Math.min(commonPrefixLength, matchingLength);
        }

        String commonPrefix = firstString.substring(0, commonPrefixLength);
        return commonPrefix;
    }
}