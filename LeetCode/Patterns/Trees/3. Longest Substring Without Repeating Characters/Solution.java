class Solution {
    public int lengthOfLongestSubstring(String str) {
        int n = str.length();

        int left = 0;
        int right = 0;
        int maximumLength = 0;
        
        int[] hash = new int[256];

        Arrays.fill(hash, -1);

        while(right < n) {
            char ch = str.charAt(right);

            if(hash[ch] != -1)
                if(hash[ch] >= left)
                    left = hash[ch] + 1;

            int len = right - left + 1;
            
            maximumLength = Math.max(maximumLength, len);
            hash[ch] = right;
            right += 1;
        }

        return  maximumLength;
    }
}