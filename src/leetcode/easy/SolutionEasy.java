package leetcode.easy;

import java.util.HashMap;

public class SolutionEasy {

    // brute force solution
    public int[] twoSumBruteForce(int[] nums, int target) {
        // [2,7,11,15] -> 9
        int[] result = new int[2];
        for(int i=0; i < nums.length -1; i++){
            for(int j= i + 1; j < nums.length; j++){
                if(nums[i] + nums[j] == target){
                    result[0] = i;
                    result[1] = j;
                }
            }
        }
        return result;
    }

    // hashmap solution
    public int[] twoSumHashMap(int[] nums, int target) {

        // [2, 7, 11, 15] - target 17
        HashMap<Integer, Integer> a = new HashMap<>();

        // nums.length = 4
        for (int i = 0; i < nums.length; i++){

            int currentNumber = nums[i];
            int complaiment = target - currentNumber;

            if (a.containsKey(complaiment)){
                return new int[] {a.get(complaiment), i};
            }

            a.put(currentNumber,i);
        }
        return new int[0];
    }
}
