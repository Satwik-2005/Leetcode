class Solution {
    public long beautifulSubarrays(int[] nums) {
        // int n = nums.length;
        // long count = 0;
        // for(int i=0;i<n;i++){
        //     long sum = 0;
        //     for(int j=i;j<n;j++){
        //         sum ^= nums[j];
        //         if(sum == 0)
        //             count++;
        //     }
        // }
        // return count;


        Map<Integer,Long> hm = new HashMap<>();
        int m = 0;
        long count = 0;
        hm.put(0 , 1L);
        for(int num : nums){
            for(int i=0;i<21;i++)
                if(((num >> i) & 1) == 1)
                    m ^= (1 << i);
            count += hm.getOrDefault(m , 0L);
            hm.put(m , hm.getOrDefault(m , 0L) + 1);
        }
        return count;
    }
}