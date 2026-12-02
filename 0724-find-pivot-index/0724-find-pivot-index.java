class Solution {
    public int pivotIndex(int[] nums) {
        int leftSum = 0;
        int totalSum = 0;
        int pivot = -1;
        for(int i = 0; i < nums.length;i++){
            totalSum += nums[i];
        }

        for(int i = 0; i < nums.length;i++){
            int rightSum = totalSum - leftSum - nums[i];

            if(rightSum == leftSum){
                pivot = i;
                break;
            }
            leftSum += nums[i];
        }
        return pivot;
    }
}