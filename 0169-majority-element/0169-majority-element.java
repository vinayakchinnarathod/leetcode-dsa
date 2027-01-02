class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int candidate = 0;

        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            
            if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }

        return candidate;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] nums = {7, 0, 0, 1, 7, 7, 2, 7, 7};
        System.out.println(sol.majorityElement(nums)); // Output: 7
    }
}
