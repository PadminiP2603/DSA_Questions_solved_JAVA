class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        //    1. Sort the input array.
        Arrays.sort(nums);
//        2. Create an empty list called result to store triplets.
        List<List<Integer>> res = new ArrayList<>();
//        3. FOR i = 0 TO nums.length - 2:
        for (int i = 0; i < nums.length -2; i++) {
//            IF i > 0 AND nums[i] == nums[i - 1]:
//            CONTINUE
            if(i > 0 && nums[i] == nums[i - 1]){
                continue;
            }
//            Initialize left = i + 1
//            Initialize right = nums.length - 1
            int left = i +1;
            int right = nums.length - 1;
//            WHILE left < right:
            while (left < right){
//                calculate sum = nums[i] + nums[left] + nums[right]
                int sum = nums[i] + nums[left] + nums[right];
//                iF sum < 0:left++
                if(sum < 0){
                    left ++;
                }
//                ELSE IF sum > 0:right--
                else if (sum > 0) {
                    right --;
                }
                else{
//                    ELSE:Add [nums[i], nums[left], nums[right]] to result
                    res.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
//                    WHILE left < right AND nums[left] == nums[left - 1]:
                    while(left < right && nums[left]== nums[left -1]) {
                        left++;
                    }
//                    WHILE left < right AND nums[right] == nums[right + 1]:
                    while(left < right && nums[left]== nums[right +1]) {
                        right --;
                    }
                }
            }
        }
        return res;
    }
}