class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int prefixSum = 0;
        int count = 0;
        for(int i = 0;i < nums.length;i++){
            prefixSum += nums[i];
            int required = prefixSum - goal;
            if(map.containsKey(required)){
                count += map.get(required);
            }
            map.put(prefixSum,map.getOrDefault(prefixSum,0)+1);
        }
        // int count = 0;
        // for(int i = 0;i < nums.length;i++){
        //     int sum = 0;
        //     for(int j = i;j < nums.length;j++){
        //         sum += nums[j];
        //         if(sum == goal){
        //             count++;
        //         }
        //     }
        // }
        return count;
    }
}