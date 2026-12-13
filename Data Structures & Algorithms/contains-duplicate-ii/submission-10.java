
class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {

        boolean found = false;

        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums.length; j++) {

                if (i != j && nums[i] == nums[j]) {
                    if (Math.abs(i - j) <= k) {
                        found = true;
                    }
                }
            }
        }

        return found;
    }
}
