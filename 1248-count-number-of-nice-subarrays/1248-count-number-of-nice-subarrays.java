class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
        int j = 0;
        for(int num : nums){
            if(num % 2 == 0){
                nums[j] = 0;
                j++;
            }
            else{
                nums[j] = 1;
                j++;
            }
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int prefixSum = 0;
        int count = 0;
        for(int i = 0;i < nums.length;i++){
            prefixSum += nums[i];
            int required = prefixSum - k;
            if(map.containsKey(required)){
                count += map.get(required);
            }
            map.put(prefixSum,map.getOrDefault(prefixSum,0)+1);
        }

        // int SubarrayCount = 0;
        // for (int i = 0; i < nums.length; i++) {
        //     for (int j = i; j < nums.length; j++) {
        //         int count = 0;
        //         for (int x = i; x <= j; x++) {
        //             if (nums[x] % 2 != 0) {
        //                 count++;
        //             }
        //         }
        //         if (count == k) {
        //             SubarrayCount++;
        //         }
        //     }
        // }
        // return SubarrayCount;
        return count;
    }
}