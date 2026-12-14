class Solution {
    public String intToRoman(int num) {
        int[] array = {1, 4, 5, 9, 10, 40, 50, 90, 100, 400, 500, 900, 1000};
        String[] weight = {"I", "IV", "V", "IX", "X", "XL", "L", "XC", "C", "CD", "D", "CM", "M"};

        StringBuilder result = new StringBuilder();

        for(int i=array.length - 1;i>=0;i--) {
            while(num >= array[i]) {
                result.append(weight[i]);
                num -= array[i];
            }
        }

        return result.toString();
    }
}