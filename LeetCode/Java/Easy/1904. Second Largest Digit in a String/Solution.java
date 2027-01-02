class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        
        int largest = -1;
        int secondLargest = -1;

        for(char ch : s.toCharArray()) {
            if(Character.isDigit(ch)) {
                int val = ch - '0';

                if(val > largest) {
                    secondLargest = largest;
                    largest = val;
                }

                else if(val > secondLargest  &&  largest != val)
                    secondLargest = val;
            }
        }

        return secondLargest;
    }
}