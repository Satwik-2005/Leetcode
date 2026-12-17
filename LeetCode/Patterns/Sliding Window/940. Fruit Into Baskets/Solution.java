class Solution {
    public int totalFruit(int[] nums) {
        int n = nums.length;
        
        int left = 0;
        int right = 0;
        int maximumLength = 0;

        Map<Integer, Integer> map = new HashMap<>();

        while(right < n) {
            map.put(nums[right], map.getOrDefault(nums[right], 0) + 1);

            if(map.size() > 2) {
                if(map.size() > 2) {
                    map.put(nums[left], map.getOrDefault(nums[left], 0 ) - 1);

                    if(map.get(nums[left]) == 0)
                        map.remove(nums[left]);

                    left += 1;
                }
            }

            if(map.size() <= 2)
                maximumLength = Math.max(maximumLength, right - left + 1);

            right += 1;
        }

        return maximumLength;
    }
}