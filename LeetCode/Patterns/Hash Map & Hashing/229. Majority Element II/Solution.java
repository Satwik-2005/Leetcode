class Solution {
    public List<Integer> majorityElement(int[] nums) {
        // Optimal Solution

        int n = nums.length;
        int cnt1 = 0;
        int cnt2 = 0;
        int element1 = 0;
        int element2 = 0;

        for(int i=0;i<n;i++) {
            if(cnt1 == 0  &&  nums[i] != element2) {
                cnt1 = 1;
                element1 = nums[i];
            }
            else if(cnt2 == 0  &&  nums[i] != element1) {
                cnt2 = 1;
                element2 = nums[i];
            }
            else if(element1 == nums[i])
                cnt1++;
            else if(element2 == nums[i])
                cnt2++;
            else {
                cnt1--;
                cnt2--;
            }
        }

        cnt1 = 0;
        cnt2 = 0;

        for(int i=0;i<n;i++) {
            if(element1 == nums[i])
                cnt1++;
            if(element2 == nums[i])
                cnt2++;
        }

        int mini = (n / 3) + 1;
        List<Integer> list = new ArrayList<>();
        if(cnt1 >= mini)
            list.add(element1);
        if(cnt2 >= mini  &&  element2 != element1)
            list.add(element2);

        return list;
    }
}