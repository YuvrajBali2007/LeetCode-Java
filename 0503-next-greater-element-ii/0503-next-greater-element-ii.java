class Solution {
    public int[] nextGreaterElements(int[] nums) {

        Deque<Integer> stack = new ArrayDeque<>();
        int n = nums.length;

        int[] ans = new int[n];

        for (int i = 2 * n - 1; i >= 0; i--) {

            int index = i % n;

            while (stack.isEmpty() == false && stack.peek() <= nums[index]) {
                stack.pop();
            }

            if (i < n) {
                if (stack.isEmpty() == false) {
                    ans[index] = stack.peek();
                }
                else {
                    ans[index] = -1;
                }
            }

            stack.push(nums[index]);
        }

        return ans;
    }
}