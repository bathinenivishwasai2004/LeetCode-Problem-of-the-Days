class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);

        int prefixSum = 0;
        int count = 0;
        for(int i = 0;i < nums.length;i++){
            prefixSum += nums[i];
            int required = prefixSum % k;
            if(required < 0){
                required += k;
            }
            if(map.containsKey(required)){
                count += map.get(required);
            }

            map.put(required,map.getOrDefault(required,0)+1);
        }
        return count;
    }
}