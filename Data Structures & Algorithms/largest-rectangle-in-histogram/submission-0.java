class Solution {
    public int largestRectangleArea(int[] heights) {
        Stack<int[]> stack = new Stack<>(); // each entry is {start index, height}
        int maxArea = 0;

        for (int i = 0; i < heights.length; i++) {
            int start = i;

            while (!stack.isEmpty() && stack.peek()[1] > heights[i]) {
                int[] top = stack.pop();
                maxArea = Math.max(maxArea, top[1] * (i - top[0]));
                start = top[0];
            }

            stack.push(new int[] { start, heights[i] });
        }

        for (int[] bar : stack) {
            maxArea = Math.max(maxArea, bar[1] * (heights.length - bar[0]));
        }

        return maxArea;
    }
}